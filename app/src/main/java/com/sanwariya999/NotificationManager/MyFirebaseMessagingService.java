package com.sanwariya999.NotificationManager;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.Chat.ChatActivity;
import com.sanwariya999.Models.Message;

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
                int pushedId = 0;
                try {
                    if (object.has("id")) pushedId = Integer.parseInt(object.optString("id","0"));
                    else if (object.has("notificationid")) pushedId = Integer.parseInt(object.optString("notificationid","0"));
                } catch (Exception ignored) {}
                incrementUnreadCount(pushedId);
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
            incrementUnreadCount(0);
        }
    }

    private void incrementUnreadCount(int pushedId) {
        try {
            SharedPreferences prefs = getSharedPreferences("Notifications", MODE_PRIVATE);
            int current = prefs.getInt("unread_count", 0);
            int lastSeen = prefs.getInt("last_seen_id", 0);
            if (pushedId > 0 && pushedId <= lastSeen) {
                // Already seen or equal, do not increment
            } else {
                prefs.edit().putInt("unread_count", current + 1).apply();
            }
            // Notify UI to update badge immediately
            Intent intent = new Intent("com.sanwariya999.NEW_NOTIFICATION");
            LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
        } catch (Exception ignored) {}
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
        Log.d(TAG, "sendRegistrationTokenToServer: " + token);
        
        // Get member ID from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        String memberId = sharedPreferences.getString("CustomerId", "");
        
        if (memberId.isEmpty()) {
            Log.e(TAG, "Member ID not found in SharedPreferences");
            return;
        }
        
        // Send token to server using same API as HomePageActivity
        try {
            com.sanwariya999.Connection.ApiConfig apiConfig = com.sanwariya999.Connection.AppConfig.getRetrofit().create(com.sanwariya999.Connection.ApiConfig.class);
            retrofit2.Call<com.sanwariya999.Models.DataResponse> call = apiConfig.sendNotificationDetails(memberId, token);
            call.enqueue(new retrofit2.Callback<com.sanwariya999.Models.DataResponse>() {
                @Override
                public void onResponse(retrofit2.Call<com.sanwariya999.Models.DataResponse> call, retrofit2.Response<com.sanwariya999.Models.DataResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        String status = response.body().getStatus();
                        String msg = response.body().getMessage();
                        Log.d(TAG, "Token sent to server - Status: " + status + ", Message: " + msg);
                        if (status.equalsIgnoreCase("success")) {
                            Log.d(TAG, "Token successfully saved to server via onNewToken");
                        } else {
                            Log.e(TAG, "Token save failed: " + msg);
                        }
                    } else {
                        Log.e(TAG, "Token send failed - HTTP " + response.code());
                    }
                }
                
                @Override
                public void onFailure(retrofit2.Call<com.sanwariya999.Models.DataResponse> call, Throwable t) {
                    Log.e(TAG, "Token send network failure", t);
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "Exception in sendRegistrationToServer", e);
        }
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

