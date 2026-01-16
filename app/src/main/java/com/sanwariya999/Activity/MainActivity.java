package com.sanwariya999.Activity;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;

import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.google.firebase.dynamiclinks.PendingDynamicLinkData;
import com.sanwariya999.R;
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

        // Modern trendy animation sequence
        startModernSplashAnimation();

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

        // Load logo for splash_img ImageView with animation
        ImageView splashImg = findViewById(R.id.splash_img);
        if (splashImg != null) {
            ActivityManager am = (ActivityManager) getSystemService(Activity.ACTIVITY_SERVICE);
            boolean lowRam = Build.VERSION.SDK_INT >= 19 && am != null && am.isLowRamDevice();
            RequestManager rm = Glide.with(this);
            RequestBuilder<Drawable> rb = rm.load(R.drawable.finalizelogo);
            if (lowRam) {
                rb = rb.fitCenter().override(512, 512);
            }
            rb.into(splashImg);
        }
        
        // Set version text dynamically (same as sidebar)
        try {
            TextView splashVersion = findViewById(R.id.splashVersion);
            if (splashVersion != null) {
                String versionName = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
                int versionCode = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
                splashVersion.setText("Version " + versionName + " (" + versionCode + ")");
            }
        } catch (Exception ignored) { }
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
    
    private void startModernSplashAnimation() {
        ImageView splashImg = findViewById(R.id.splash_img);
        TextView splashVersion = findViewById(R.id.splashVersion);
        
        if (splashImg == null) return;
        
        // Step 1: Logo zoom in with overshoot effect (0-1100ms)
        Animation logoAnimation = AnimationUtils.loadAnimation(this, R.anim.splash_logo_zoom_in);
        splashImg.setAlpha(1.0f);
        splashImg.startAnimation(logoAnimation);
        
        // Step 2: Start gentle glow pulsing animation after initial animation (1100ms+)
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Animation glowAnimation = AnimationUtils.loadAnimation(MainActivity.this, R.anim.splash_logo_glow);
                splashImg.startAnimation(glowAnimation);
            }
        }, 1100);
        
        // Step 3: Fade in version text after logo appears (800ms delay)
        if (splashVersion != null) {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    Animation fadeIn = AnimationUtils.loadAnimation(MainActivity.this, android.R.anim.fade_in);
                    fadeIn.setDuration(600);
                    splashVersion.setAlpha(1.0f);
                    splashVersion.startAnimation(fadeIn);
                }
            }, 800);
        }
    }
}








