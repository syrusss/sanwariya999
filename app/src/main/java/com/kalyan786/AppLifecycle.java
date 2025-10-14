package com.kalyan786;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;

// Removed direct network calls; will wire to real endpoints when available


import com.kalyan786.Connection.ApiConfig;
import com.kalyan786.Connection.AppConfig;
import com.kalyan786.Models.DataResponse;

public class AppLifecycle extends Application implements DefaultLifecycleObserver, Application.ActivityLifecycleCallbacks {

    @Override
    public void onCreate() {
        super.onCreate();
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
        registerActivityLifecycleCallbacks(this);
    }

    @Override
    public void onStart(@NonNull LifecycleOwner owner) {
        // App moved to foreground
        sendStatus("Online");
    }

    @Override
    public void onStop(@NonNull LifecycleOwner owner) {
        // App moved to background
        sendStatus("Offline");
    }

    private void sendStatus(String status) {
        try {
            SharedPreferences sp = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
            String memberId = sp.getString("CustomerId", null);
            if (memberId == null || memberId.isEmpty()) {
                android.util.Log.w("LoginStatus", "⚠️ No member ID found, skipping status update");
                return;
            }

            ApiConfig api = AppConfig.getRetrofit().create(ApiConfig.class);
            api.setLoginStatus(memberId, status).enqueue(new retrofit2.Callback<DataResponse>() {
                @Override 
                public void onResponse(retrofit2.Call<DataResponse> call, retrofit2.Response<DataResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        if (response.body().isSuccess()) {
                            android.util.Log.d("LoginStatus", "✅ User status updated to " + status + " successfully: " + response.body().getApiMessage());
                        } else {
                            android.util.Log.w("LoginStatus", "⚠️ User status update failed to " + status + ": " + response.body().getApiMessage());
                        }
                    } else {
                        android.util.Log.e("LoginStatus", "❌ HTTP error updating user status to " + status + ": " + (response.isSuccessful() ? "Response body null" : response.code()));
                    }
                }
                @Override 
                public void onFailure(retrofit2.Call<DataResponse> call, Throwable t) {
                    android.util.Log.e("LoginStatus", "❌ Network error updating user status to " + status + ": " + t.getMessage());
                }
            });
        } catch (Exception e) {
            android.util.Log.e("LoginStatus", "❌ Exception updating user status to " + status + ": " + e.getMessage());
        }
    }

    // No-op Activity lifecycle hooks (kept for completeness)
    @Override public void onActivityCreated(@NonNull Activity activity, Bundle savedInstanceState) {}
    @Override public void onActivityStarted(@NonNull Activity activity) {}
    @Override public void onActivityResumed(@NonNull Activity activity) {}
    @Override public void onActivityPaused(@NonNull Activity activity) {}
    @Override public void onActivityStopped(@NonNull Activity activity) {}
    @Override public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {}
    @Override public void onActivityDestroyed(@NonNull Activity activity) {}
}



