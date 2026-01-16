package com.sanwariya999.Chat;

import android.Manifest;
import android.animation.AnimatorSet;
import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ActivityCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.sanwariya999.AdapterClasses.MessagingAdapter;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.Message;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.Utils.BitmapUtils;
import com.sanwariya999.R;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChatActivity extends AppCompatActivity {


    RecyclerView recyclerChat;

    ImageView containerimage;

    ImageView img_attachment;

    EditText et_message;

    ImageView img_send;

    RelativeLayout rllt_text_box;

    RelativeLayout content_chat;
    private String selectedPath;
    private static final int SELECT_VIDEO = 3;
    Bitmap myBitmap;
    private static final String IMAGE_DIRECTORY = "/DCIM";
    private int GALLERY = 1;
    private ArrayList<String> permissionsToRequest;
    private ArrayList<String> permissionsRejected = new ArrayList<>();
    private ArrayList<String> permissions = new ArrayList<>();
    private static final int PERMISSION_REQUEST_CODE = 1;
    private final static int ALL_PERMISSIONS_RESULT = 107;
    private int mInterval = 5000;
    private int roomId = 0;
    private int userId = 0;
    private String roomName="Admin";
    private String username;
    private MessagingAdapter adapter;
    private List<Message> messages=new ArrayList<>();
    DataViewModel mainViewModel;
    String customerid;
    File f;
    View.OnClickListener onClickListener;
    CoordinatorLayout layout_main;
    /**
     * BroadCast Receiver message receiver when register it called when broadcast sent for the intent
     * and execute code in the onReceive Method
     */
    private BroadcastReceiver messageReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            // get message sent from broadcast
            Message message = intent.getParcelableExtra("msg");

            // check if message is null
            if (message != null) {
                // add message to messages list
                messages.add(message);
                // notify adapter that new message inserted to list in the last position (list size-1)
                adapter.notifyItemInserted(messages.size() - 1);
                // scroll to bottom of recycler show last message
                recyclerChat.scrollToPosition(messages.size() - 1);
            }

        }
    };
    private AnimatorSet currentAnimator;
    private long shortAnimationDuration=100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        finds();
        onClickListener=this::onClick;
        adapter = new MessagingAdapter(messages, ChatActivity.this,this::onClick);
        // set adapter for recycler
        recyclerChat.setAdapter(adapter);
        // get room ID and room name
//        roomId = getIntent().getExtras().getInt("room_id");
//        roomName = getIntent().getExtras().getString("room_name");
        // set room name as toolbar title
        if (getSupportActionBar() != null) getSupportActionBar().setTitle(roomName);
        // display back button in toolbar
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // get user id and username from session
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        customerid = sharedPreferences.getString("CustomerId", "");

        // set layoutmanager for chat recycler
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerChat.setLayoutManager(layoutManager);
        recyclerChat.setHasFixedSize(true);

        // get messages
        mutablelivedata();

    }


    public void finds()
    {

        recyclerChat=findViewById(R.id.recycler_chat);
        containerimage=findViewById(R.id.containerimage);
        img_attachment=findViewById(R.id.img_attachment);
        et_message=findViewById(R.id.et_message);
        img_send=findViewById(R.id.img_send);
        rllt_text_box=findViewById(R.id.rllt_text_box);
        content_chat=findViewById(R.id.content_chat);
        layout_main=findViewById(R.id.layout_main);

        img_send.setOnClickListener(this::onClick);

        img_attachment.setOnClickListener(this::onClick);
        layout_main.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                containerimage.setVisibility(View.GONE);
                return false;
            }
        });

    }


    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.getMessages(this).observe(this, new Observer<List<Message>>() {
            @Override
            public void onChanged(List<Message> messages1) {
                messages = messages1;
                // create new adapter with these message
                adapter = new MessagingAdapter(messages, ChatActivity.this,onClickListener);
                // set adapter for recycler
                recyclerChat.setAdapter(adapter);
                // scroll to bottom of screen
                recyclerChat.scrollToPosition(messages.size() - 1);
            }
        });
    }

    private void requestPermission() {

        if (ActivityCompat.shouldShowRequestPermissionRationale(ChatActivity.this, android.Manifest.permission.READ_EXTERNAL_STORAGE)) {
            Toast.makeText(ChatActivity.this, "Write External Storage permission allows us to do store images. Please allow this permission in App Settings.", Toast.LENGTH_LONG).show();
        } else {
            ActivityCompat.requestPermissions(ChatActivity.this, new String[]{android.Manifest.permission.READ_EXTERNAL_STORAGE}, PERMISSION_REQUEST_CODE);
        }
    }
    public Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int width = image.getWidth();
        int height = image.getHeight();

        float bitmapRatio = (float) width / (float) height;
        if (bitmapRatio > 0) {
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }
    private ArrayList<String> findUnAskedPermissions(ArrayList<String> wanted) {
        ArrayList<String> result = new ArrayList<String>();

        for (String perm : wanted) {
            if (!hasPermission(perm)) {
                result.add(perm);
            }
        }

        return result;
    }

    private boolean hasPermission(String permission) {
        if (canMakeSmores()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                return (ChatActivity.this.checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED);

            }
        }
        return true;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == this.RESULT_CANCELED) {
            return;
        }
        if (requestCode == GALLERY) {
            if (data != null) {
                Uri contentURI = data.getData();
                try {
                     // Decode a sampled bitmap to avoid OOM / huge bitmaps
                     myBitmap = BitmapUtils.decodeSampledFromUri(this, contentURI, 1080, 1080);
//                   myBitmap = getResizedBitmap(bitmap, 500);
                    String path = saveImage(myBitmap);
                    Message message = new Message();
                    Uploadewaybill();
                    // set type to 1 (text message)
                    message.setType("2");
                    // set room id int
                    message.setRoomId(String.valueOf(roomId));
                    // set user id int
                    message.setUserId(String.valueOf(userId));
                    // set user name
                    message.setUsername(username);
                    // set message content
                    message.setContent(path);
                    // add message to messages list
                    messages.add(message);
                    adapter.notifyItemInserted(messages.size()  - 1);
                    // scroll to last item in recycler
                    recyclerChat.scrollToPosition(messages.size() - 1);
                    // set message box empty
                    et_message.setText("");
                    // sent message to server
//                    sendmessage(msg);

//                    uploadBitmap(myBitmap);
                    //showDialog(myBitmap);
                    //  Toast.makeText(getActivity(), "Image Saved!", Toast.LENGTH_SHORT).show();
                    //   imageview.setImageBitmap(bitmap);

                } catch (IOException e) {
                    e.printStackTrace();
                    /// Toast.makeText(SectionActivity.this, "Failed!", Toast.LENGTH_SHORT).show();
                }
            }

        } else if (requestCode == 2) {
            Bitmap thumbnail = (Bitmap) data.getExtras().get("data");
            myBitmap = getResizedBitmap(thumbnail, 200);

            //imageview.setImageBitmap(thumbnail);
            saveImage(thumbnail);
//            uploadBitmap(myBitmap);
            //showDialog(myBitmap);
            //Toast.makeText(SectionActivity.this, "Image Saved!", Toast.LENGTH_SHORT).show();
        }

        if (resultCode == RESULT_OK) {
            if (requestCode == SELECT_VIDEO) {
                System.out.println("SELECT_VIDEO");
                Uri selectedImageUri = data.getData();
                selectedPath = getPath(selectedImageUri);

//                uploadVideo();
                //textView.setText(selectedPath);
            }
        }





    }
    public String getPath(Uri uri) {
        Cursor cursor = getContentResolver().query(uri, null, null, null, null);
        cursor.moveToFirst();
        String document_id = cursor.getString(0);
        document_id = document_id.substring(document_id.lastIndexOf(":") + 1);
        cursor.close();

        cursor = getContentResolver().query(
                android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI,
                null, MediaStore.Images.Media._ID + " = ? ", new String[]{document_id}, null);
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex(MediaStore.Video.Media.DATA);
        String path = "";
        if (columnIndex >= 0) {
            path = cursor.getString(columnIndex);
        }
        cursor.close();

        return path;
    }

    private void CheckCameraPermission1()
    {
        Dexter.withActivity(this)
                .withPermissions(
                  Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                .withListener(new MultiplePermissionsListener() {
                    @RequiresApi(api = Build.VERSION_CODES.M)
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report)
                    {
                        if (report.areAllPermissionsGranted()) {
                            choosePhotoFromGallary();
                        }

                        // check for permanent denial of any permission
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            // permission is denied permenantly, navigate user to app settings
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<com.karumi.dexter.listener.PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }


                })
                .onSameThread()
                .check();
    }


    public String saveImage(Bitmap myBitmap)
    {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        myBitmap.compress(Bitmap.CompressFormat.JPEG, 90, bytes);
        File wallpaperDirectory = new File(
                Environment.getExternalStorageDirectory() + IMAGE_DIRECTORY);
        // have the object build the directory structure, if needed.
        if (!wallpaperDirectory.exists()) {
            wallpaperDirectory.mkdirs();
        }

        try {
            f = new File(wallpaperDirectory, Calendar.getInstance()
                    .getTimeInMillis() + ".jpg");
            f.createNewFile();
            FileOutputStream fo = new FileOutputStream(f);
            fo.write(bytes.toByteArray());
            MediaScannerConnection.scanFile(this,
                    new String[]{f.getPath()},
                    new String[]{"image/jpeg"}, null);
            fo.close();
            Log.d("TAG", "File Saved::--->" + f.getAbsolutePath());

            return f.getAbsolutePath();
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        return "";
    }

    private boolean canMakeSmores() {
        return (Build.VERSION.SDK_INT > Build.VERSION_CODES.LOLLIPOP_MR1);
    }

    @TargetApi(Build.VERSION_CODES.M)
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == ALL_PERMISSIONS_RESULT) {
            for (String perms : permissionsToRequest) {
                if (hasPermission(perms)) {
                    // Toast.makeText(getActivity(),"has perm 1",Toast.LENGTH_LONG).show();
                } else {
                    // Toast.makeText(getActivity(),"has perm 0",Toast.LENGTH_LONG).show();
                    permissionsRejected.add(perms);
                }
            }

            if (permissionsRejected.size() > 0) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    if (shouldShowRequestPermissionRationale(permissionsRejected.get(0))) {
                        showMessageOKCancel("These permissions are mandatory for the application. Please allow access.",
                                new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                                            //Log.d("API123", "permisionrejected " + permissionsRejected.size());
                                            requestPermissions(permissionsRejected.toArray(new String[permissionsRejected.size()]), ALL_PERMISSIONS_RESULT);
                                        }
                                    }
                                });
                        return;
                    }
                }
            }
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Log.e("value", "Permission Granted, Now you can use local drive .");
            } else {
                Log.e("value", "Permission Denied, You cannot use local drive .");
            }
        }
    }

    private void showMessageOKCancel(String message, DialogInterface.OnClickListener okListener) {
        new AlertDialog.Builder(ChatActivity.this)
                .setMessage(message)
                .setPositiveButton("OK", okListener)
                .setNegativeButton("Cancel", null)
                .create()
                .show();
    }


    private void takePhotoFromCamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        startActivityForResult(intent, 2);
    }

    private void showPictureDialog()
    {
        AlertDialog.Builder pictureDialog = new AlertDialog.Builder(ChatActivity.this);
        pictureDialog.setTitle("Select Action");
        String[] pictureDialogItems = {
                "Select photo from gallery",
                "Take picture from camera",
                "Select video from gallery"
        };
        pictureDialog.setItems(pictureDialogItems,
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == 0) {
                            choosePhotoFromGallary();
                        } else if (which == 1) {
                            takePhotoFromCamera();
                        } else if (which == 2) {
                            if (Build.VERSION.SDK_INT >= 23) {
                                CheckCameraPermission();
                                chooseVideo();
                            } else {
                                // Code for Below 23 API Oriented Device
                                // Do next code
                            }
                        }
                    }
                });
        pictureDialog.show();
    }

    private void CheckCameraPermission()
    {
        Dexter.withActivity(this)
                .withPermissions(
                        Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                .withListener(new MultiplePermissionsListener() {
                    @RequiresApi(api = Build.VERSION_CODES.M)
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report)
                    {
                        if (report.areAllPermissionsGranted()) {
                            chooseVideo();
                        }

                        // check for permanent denial of any permission
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            // permission is denied permenantly, navigate user to app settings
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<com.karumi.dexter.listener.PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }


                })
                .onSameThread()
                .check();
    }

    public void choosePhotoFromGallary()
    {
        Intent galleryIntent = new Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI);

        startActivityForResult(galleryIntent, GALLERY);
    }

    private void chooseVideo() {
        Intent intent = new Intent();
        intent.setType("video/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select a Video "), SELECT_VIDEO);
    }

    public byte[] getFileDataFromDrawable(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }


    public void onClick(View view) {
        if (view.getId() == R.id.img_attachment) {
            CheckCameraPermission1();
        } else if (view.getId() == R.id.layout_dialog) {
            int pos=(Integer) view.getTag(R.integer.type);
            ImageView view1=(ImageView) view.getTag(R.integer.type2);
            enlargeProfilePicture( view1,   pos);
        } else if (view.getId() == R.id.img_send) {
            // if msg editText is empty return don't do any thing
//                if (et_message.getText().toString().isEmpty()) return;

            // get msg from edit text
            String msg = et_message.getText().toString();
            if(!msg.isEmpty()) {
                // create new message
                Message message = new Message();
                // set type to 1 (text message)
                message.setType("1");
                // set room id int
                message.setRoomId(String.valueOf(roomId));
                // set user id int
                message.setUserId(String.valueOf(userId));
                // set user name
                message.setUsername(username);
                // set message content
                message.setContent(msg);
                // add message to messages list
                messages.add(message);


                // notify adapter that there is new message in this position
                adapter.notifyItemInserted(messages.size() - 1);
                // scroll to last item in recycler
                recyclerChat.scrollToPosition(messages.size() - 1);
                // set message box empty
                et_message.setText("");
                // sent message to server
                sendmessage(msg);
            }
        }
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) finish();
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // register receiver to handle "" UPDATE CHAT ACTIVITY "" Filter
        registerReceiver(messageReceiver, new IntentFilter("UpdateChateActivity"));
    }

    @Override
    protected void onStop()
    {
        super.onStop();
        unregisterReceiver(messageReceiver);
    }

    public  void sendmessage(String message)
    {
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.sendMessage(customerid,message);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()){
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("Failure"))
                    {
                       Toast.makeText(getApplicationContext(),"Error While trying to send message",Toast.LENGTH_LONG).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getApplicationContext(), "Network Connection Error", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void enlargeProfilePicture(ImageView view, int  position) {
        // view is the ImageView holding the image inside one Li

        // Load enlarged image with Glide and cap the size to avoid huge bitmaps
        String content = messages.get(position).getContent();
        try {
            com.bumptech.glide.Glide.with(this)
                    .load(content)
                    .fitCenter()
                    .override(1440, 1440)
                    .into(containerimage);
        } catch (Exception ignored) {
            containerimage.setImageDrawable(view.getDrawable());
        }
        Animation scale = new ScaleAnimation(0f, 1f, 0f, 1f);
        scale.setDuration(1000);
        scale.setInterpolator(new LinearInterpolator());

        final Rect startBounds = new Rect();
        final Rect finalBounds = new Rect();
        final Point globalOffset = new Point();

        view.getGlobalVisibleRect(startBounds);
        content_chat.getGlobalVisibleRect(finalBounds, globalOffset);
        finalBounds.offset(-globalOffset.x, -globalOffset.y);

        Animation translate
                = new TranslateAnimation(Animation.ABSOLUTE, startBounds.left + view.getWidth()/2,
                Animation.ABSOLUTE, finalBounds.left,
                Animation.ABSOLUTE, startBounds.top - view.getHeight()/2,
                Animation.ABSOLUTE, finalBounds.top);
        translate.setInterpolator(new LinearInterpolator());
        translate.setDuration(1000);
        // Animation set to join both scaling and moving
        AnimationSet animSet = new AnimationSet(true);
        animSet.setFillEnabled(true);
        animSet.addAnimation(scale);
        animSet.addAnimation(translate);
        // Launching animation set
        animSet.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                containerimage.setVisibility(View.VISIBLE);
            }

            @Override
            public void onAnimationEnd(Animation animation) {
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });
        containerimage.startAnimation(animSet);
    }
    public void Uploadewaybill()
    {

        MultipartBody.Part file = null;
        RequestBody requestBody1 = null,requestBodymemberid = null,requestBodyleadid = null,requestBodyempid = null;
        try {
            if (f != null)
            {
                requestBody1 = RequestBody.create(MediaType.parse("*/*"), f);
                file = MultipartBody.Part.createFormData("file", f.getName(), requestBody1);
            }

            requestBodymemberid = RequestBody.create(MediaType.parse("multipart/form-data"), customerid);

        } catch (Exception e) {
            e.printStackTrace();
        }
        int file_size = Integer.parseInt(String.valueOf(f.length()/1024));
        ApiConfig getResponse = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = getResponse.UploadMessageImage(file, requestBodymemberid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse( Call<DataResponse> call, Response<DataResponse> response) {
                DataResponse serverResponse = response.body();
                if (serverResponse != null) {
                    if (response.isSuccessful()) {
                        String Response = response.body().getStatus();
                        if (Response.equalsIgnoreCase("success"))
                        {
//                            img_ewaybill.setImageBitmap(bitmap);
                        }
                        else
                        {
                            Toast.makeText(getApplicationContext(),"Something Went Wrong",Toast.LENGTH_LONG).show();
                        }

                    }
                }
//                dialog.dismiss();
            }

            @Override
            public void onFailure( Call<DataResponse> call,  Throwable t) {
                Log.i("error",t.toString());
                Toast.makeText(getApplicationContext(),"",Toast.LENGTH_LONG).show();
//                dialog.dismiss();
            }
        });

    }

    @Override
    public void onBackPressed() {

        if(containerimage.getVisibility()==View.VISIBLE)
        {
            containerimage.setVisibility(View.GONE);
        }
        else
        {
            super.onBackPressed();
        }

    }
}

