package com.sanwariya999;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;

// Removed direct network calls; will wire to real endpoints when available


import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.DataResponse;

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
                android.util.Log.w("LoginStatus", "âš ï¸ No member ID found, skipping status update");
                return;
            }

            ApiConfig api = AppConfig.getRetrofit().create(ApiConfig.class);
            api.setLoginStatus(memberId, status).enqueue(new retrofit2.Callback<com.sanwariya999.Models.UpdateStatusResponse>() {
                @Override 
                public void onResponse(retrofit2.Call<com.sanwariya999.Models.UpdateStatusResponse> call, retrofit2.Response<com.sanwariya999.Models.UpdateStatusResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        if (response.body().isSuccess()) {
                            android.util.Log.d("LoginStatus", "âœ… User status updated to " + status + " successfully: " + response.body().getMessage());
                        } else {
                            android.util.Log.w("LoginStatus", "âš ï¸ User status update failed to " + status + ": " + response.body().getMessage());
                        }
                    } else {
                        android.util.Log.e("LoginStatus", "âŒ HTTP error updating user status to " + status + ": " + (response.isSuccessful() ? "Response body null" : response.code()));
                    }
                }
                @Override 
                public void onFailure(retrofit2.Call<com.sanwariya999.Models.UpdateStatusResponse> call, Throwable t) {
                    android.util.Log.e("LoginStatus", "âŒ Network error updating user status to " + status + ": " + t.getMessage());
                }
            });
        } catch (Exception e) {
            android.util.Log.e("LoginStatus", "âŒ Exception updating user status to " + status + ": " + e.getMessage());
        }
    }

    // Activity lifecycle hooks
    @Override public void onActivityCreated(@NonNull Activity activity, Bundle savedInstanceState) {}
    @Override public void onActivityStarted(@NonNull Activity activity) {}
    @Override public void onActivityResumed(@NonNull Activity activity) {}
    @Override public void onActivityPaused(@NonNull Activity activity) {}
    @Override public void onActivityStopped(@NonNull Activity activity) {}
    @Override public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {}
    
    @Override 
    public void onActivityDestroyed(@NonNull Activity activity) {
        // If the main activity (HomePageActivity) is being destroyed, mark user as offline
        // This handles cases where app is force-closed or killed by system
        if (activity instanceof com.sanwariya999.Activity.HomePageActivity) {
            android.util.Log.d("LoginStatus", "Main activity destroyed, marking user as offline");
            sendStatus("Offline");
        }
    }
}



