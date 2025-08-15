package com.kolkataffplayResultAp.Utility;

import android.app.Application;
import android.util.Log;

public class MyApplication extends  Application {
    @Override
    public void onCreate() {
        super.onCreate();
        Thread.setDefaultUncaughtExceptionHandler(
                new Thread.UncaughtExceptionHandler() {
                    @Override
                    public void uncaughtException(Thread thread, Throwable e) {
                        Log.d("AppCrash", "Error just lunched ");
                    }
                });
    }}
