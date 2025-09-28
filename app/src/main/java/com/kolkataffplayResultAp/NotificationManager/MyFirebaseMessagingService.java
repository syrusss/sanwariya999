package com.kolkataffplayResultAp.NotificationManager;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.Chat.ChatActivity;
import com.kolkataffplayResultAp.Models.Message;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;
import java.util.Map;

public class MyFirebaseMessagingService extends FirebaseMessagingService {


    private static final String TAG = "MyFirebaseMsgService";

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        Log.d(TAG, "From: " + remoteMessage.getFrom());
        Log.d(TAG, "Message data payload: " + remoteMessage.getData());
        
        // Check if message contains a data payload
        if (remoteMessage.getData().size() > 0) {
            Log.d(TAG, "Message data payload: " + remoteMessage.getData());
            try {
                Map<String, String> params = remoteMessage.getData();
                JSONObject object = new JSONObject(params);
                sendPushNotification(object);
            }
            catch (Exception e)
            {
                Log.e(TAG, "Exception in onMessageReceived: " + e.getMessage());
                e.printStackTrace();
            }
        }

        // Check if message contains a notification payload
        if (remoteMessage.getNotification() != null) {
            Log.d(TAG, "Message Notification Body: " + remoteMessage.getNotification().getBody());
            // Handle notification payload here if needed
        }
    }


    @Override
    public void onNewToken(String token) {
        Log.d(TAG, "Refreshed token: " + token);
        // Send token to server
        sendRegistrationToServer(token);
    }

    @Override
    public void onDeletedMessages() {
        Log.e(TAG, "Data Payload: " + "Rahul");
    }

    private void sendRegistrationToServer(String token) {
        // TODO: Implement this method to send token to your app server.
        Log.d(TAG, "sendRegistrationTokenToServer: " + token);
    }

    private void sendPushNotification(JSONObject data) {
        Log.e(TAG, "Notification JSON " + data.toString());
        try {
            String title = data.getString("title");
            String message = data.getString("content");
            String imageUrl = data.getString("profile_picture");
            String NotificationType = data.getString("NotificationType");
            if (NotificationType.equalsIgnoreCase("AddFund"))
            {
//
                Intent intent = new Intent(getApplicationContext(), HomePageActivity.class);
                sendNotification(title, message, imageUrl, intent);

            }
            else if (NotificationType.equalsIgnoreCase("MarketWinningAmount"))
            {

                Intent intent = new Intent(getApplicationContext(), HomePageActivity.class);
                sendNotification(title, message, imageUrl, intent);
            }
            else if (NotificationType.equalsIgnoreCase("StarlineWinningAmount"))
            {

                Intent intent = new Intent(getApplicationContext(), HomePageActivity.class);
                sendNotification(title, message, imageUrl, intent);
            }
            else if (NotificationType.equalsIgnoreCase("Message"))
            {

                String messageContent = data.getString("content");
                String roomId = data.getString("room_id");
                String userId = data.getString("user_id");
                String username = data.getString("username");
                String messageType = data.getString("type");
                String timestamp = data.getString("timestamp");

                // Create new message and assign value to it
                Message message1 = new Message();
                message1.setContent(messageContent);
                message1.setRoomId(roomId);
                message1.setUserId(userId);
                message1.setUsername(username);
                message1.setType(messageType);
                message1.setTimestamp(timestamp);

                if (isAppIsInBackground(this)) {
                    Intent intent = new Intent(getApplicationContext(), ChatActivity.class);
                    sendNotification(title, message, imageUrl, intent);

                } else {
                    // app is forground and user see it now send broadcast to update chat
                    // you can send broadcast to do anything if you want !
                    Intent intent = new Intent("UpdateChateActivity");
                    intent.putExtra("msg", message1);
                    sendBroadcast(intent);

                }
            }

            else
            {
                Intent intent = new Intent(getApplicationContext(), HomePageActivity.class);
                sendNotification(title, message, imageUrl, intent);
            }

        } catch (JSONException e) {
            Log.e(TAG, "Json Exception: " + e.getMessage());
        } catch (Exception e) {
            Log.e(TAG, "Exception: " + e.getMessage());
        }
    }

    public void sendNotification(String title, String message, String imageUrl, Intent intent) {
        MyNotificationManager mNotificationManager = new MyNotificationManager(getApplicationContext());
        mNotificationManager.sendNotification(title, message, imageUrl, intent);
    }

    private boolean isAppIsInBackground(Context context) {
        boolean isInBackground = true;
        ActivityManager am = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT_WATCH) {
            List<ActivityManager.RunningAppProcessInfo> runningProcesses = am.getRunningAppProcesses();
            for (ActivityManager.RunningAppProcessInfo processInfo : runningProcesses) {
                if (processInfo.importance == ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND) {
                    for (String activeProcess : processInfo.pkgList) {
                        if (activeProcess.equals(context.getPackageName())) {
                            isInBackground = false;
                        }
                    }
                }
            }
        } else {
            List<ActivityManager.RunningTaskInfo> taskInfo = am.getRunningTasks(1);
            ComponentName componentInfo = taskInfo.get(0).topActivity;
            if (componentInfo.getPackageName().equals(context.getPackageName())) {
                isInBackground = false;
            }
        }

        return isInBackground;
    }
}
