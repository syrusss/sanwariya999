package com.kolkataffplayResultAp.Activity;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.google.firebase.dynamiclinks.PendingDynamicLinkData;
import com.kolkataffplayResultAp.R;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;

public class MainActivity extends Activity
{
    Handler handler;
    private final int SPLASH_DISPLAY_LENGTH = 4000;
    public static MainActivity context;
    String referid;
    public static String offerCode;
    public static String offerAmount;
    ImageView splash_img;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = getWindow();
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                    WindowManager.LayoutParams.FLAG_FULLSCREEN);
        }
        init2();

        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        String memberId = sharedPreferences.getString("CustomerId", "");

        Typeface typeface = ResourcesCompat.getFont(this, R.font.blacklist);

        YoYo.with(Techniques.SlideInDown)
                .duration(2000) // Time it for logo takes to bounce up and down
                .playOn(findViewById(R.id.splash_img));

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (!memberId.isEmpty())
                {
                    startActivity(new Intent(MainActivity.this, PinLoginActivity.class));
                    finish();
                }
                else
                {
                    Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                    MainActivity.this.startActivity(intent);
                    MainActivity.this.finish();
                }
            }
        }, SPLASH_DISPLAY_LENGTH);
    }
    @Override
    public void onStop(){
        super.onStop();
        finish();
    }
    public void init2()
    {
        context=this;
        Log.i("refer1","Start");
        FirebaseDynamicLinks.getInstance()
                .getDynamicLink(getIntent())
                .addOnSuccessListener(this, new OnSuccessListener<PendingDynamicLinkData>() {
                    @Override
                    public void onSuccess(PendingDynamicLinkData pendingDynamicLinkData)
                    {
                        Uri deepLink = null;
                        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails",MODE_PRIVATE);
                        referid=  sharedPreferences.getString("referid","");

                        if(referid.equalsIgnoreCase("DNF") || referid==null || referid.equalsIgnoreCase(""))
                        {
                            if (pendingDynamicLinkData != null)
                            {
                                deepLink = pendingDynamicLinkData.getLink();
                                String referlink = deepLink.toString();
                                Log.i("pendingDynamicLinkData",referlink);
                                try
                                {
                                    String memberid = referlink.substring(referlink.lastIndexOf("*") + 1);

                                    SharedPreferences sharedPreferences1 = context.getSharedPreferences("CustomerDetails", 0);
                                    SharedPreferences.Editor editor = sharedPreferences1.edit();
                                    editor.putString("referid", memberid);
                                    editor.putBoolean("isReferal",true);
                                    editor.apply();
                                    Log.i("pendingDynamicLinkData",memberid);
                                }
                                catch (Exception e) {
                                }
                            }
                            else
                            {
                            }
                        }
                    }
                })
                .addOnFailureListener(this, new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        SharedPreferences sharedPreferences1 = context.getSharedPreferences("ReferAppData", 0);
                        SharedPreferences.Editor editor = sharedPreferences1.edit();
                        editor.putString("referid", "");
                        editor.putBoolean("isReferal",false);
                        editor.apply();
                    }
                });
    }
}






