package com.sanwariya999.NavigationPackage;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.Activity.LoginActivity;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.R;
import com.sanwariya999.Models.DataResponse;

public class LogoutFragment extends Fragment {

    String memberId;
    ProgressBar progressBar;
    Context context;
    Dialog logoutDialog;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_logout, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", Context.MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        progressBar = new ProgressBar(getActivity());
        init();
        return view;
    }



    public void init()
    {
        // Create custom dialog
        logoutDialog = new Dialog(getActivity());
        logoutDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        logoutDialog.setContentView(R.layout.dialog_logout_modern);
        logoutDialog.setCancelable(false);
        
        // Make dialog background transparent for rounded corners
        if (logoutDialog.getWindow() != null) {
            logoutDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        // Get views from custom layout
        TextView btnYes = logoutDialog.findViewById(R.id.btn_yes);
        TextView btnNo = logoutDialog.findViewById(R.id.btn_no);

        // Yes button - Logout
        btnYes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logoutDialog.dismiss();
                // Send Offline before clearing session
                try {
                    ApiConfig api = AppConfig.getRetrofit().create(ApiConfig.class);
                    api.setLoginStatus(memberId, "Offline").enqueue(new retrofit2.Callback<com.sanwariya999.Models.UpdateStatusResponse>() {
                        @Override 
                        public void onResponse(retrofit2.Call<com.sanwariya999.Models.UpdateStatusResponse> call, retrofit2.Response<com.sanwariya999.Models.UpdateStatusResponse> response) {
                            if (response.isSuccessful() && response.body() != null) {
                                if (response.body().isSuccess()) {
                                    android.util.Log.d("LoginStatus", "âœ… User marked as Offline successfully during logout: " + response.body().getMessage());
                                } else {
                                    android.util.Log.w("LoginStatus", "âš ï¸ User status update failed during logout: " + response.body().getMessage());
                                }
                            } else {
                                android.util.Log.e("LoginStatus", "âŒ HTTP error marking user as Offline during logout: " + (response.isSuccessful() ? "Response body null" : response.code()));
                            }
                        }
                        @Override 
                        public void onFailure(retrofit2.Call<com.sanwariya999.Models.UpdateStatusResponse> call, Throwable t) {
                            android.util.Log.e("LoginStatus", "âŒ Network error marking user as Offline during logout: " + t.getMessage());
                        }
                    });
                } catch (Exception e) {
                    android.util.Log.e("LoginStatus", "âŒ Exception marking user as Offline during logout: " + e.getMessage());
                }
                SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear();
                editor.apply();
                startActivity(new Intent(getActivity(), LoginActivity.class));
                getActivity().finishAffinity();
            }
        });

        // No button - Cancel
        btnNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logoutDialog.dismiss();
                startActivity(new Intent(getActivity(), HomePageActivity.class));
            }
        });

        // Show dialog
        logoutDialog.show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (logoutDialog != null && logoutDialog.isShowing()) {
            logoutDialog.dismiss();
        }
    }
}

