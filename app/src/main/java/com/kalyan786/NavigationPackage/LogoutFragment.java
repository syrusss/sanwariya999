package com.kalyan786.NavigationPackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.kalyan786.Activity.HomePageActivity;
import com.kalyan786.Activity.LoginActivity;
import com.kalyan786.Classes.ProgressBar;
import com.kalyan786.Connection.ApiConfig;
import com.kalyan786.Connection.AppConfig;
import com.kalyan786.R;
import com.kalyan786.Models.DataResponse;
public class LogoutFragment extends Fragment {

    String memberId;
    ProgressBar progressBar;
    Context context;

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

            AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
            builder.setMessage("Are you sure you want logout in this application");
            builder.setTitle("Logout");
            builder.setIcon(R.drawable.logout);

            builder.setCancelable(false);
            int myColor = Color.parseColor("#DAA520");

            builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    // Send Offline before clearing session
                    try {
                        ApiConfig api = AppConfig.getRetrofit().create(ApiConfig.class);
                        api.setLoginStatus(memberId, "Offline").enqueue(new retrofit2.Callback<DataResponse>() {
                            @Override 
                            public void onResponse(retrofit2.Call<DataResponse> call, retrofit2.Response<DataResponse> response) {
                                if (response.isSuccessful() && response.body() != null) {
                                    if (response.body().isSuccess()) {
                                        android.util.Log.d("LoginStatus", "✅ User marked as Offline successfully during logout: " + response.body().getApiMessage());
                                    } else {
                                        android.util.Log.w("LoginStatus", "⚠️ User status update failed during logout: " + response.body().getApiMessage());
                                    }
                                } else {
                                    android.util.Log.e("LoginStatus", "❌ HTTP error marking user as Offline during logout: " + (response.isSuccessful() ? "Response body null" : response.code()));
                                }
                            }
                            @Override 
                            public void onFailure(retrofit2.Call<DataResponse> call, Throwable t) {
                                android.util.Log.e("LoginStatus", "❌ Network error marking user as Offline during logout: " + t.getMessage());
                            }
                        });
                    } catch (Exception e) {
                        android.util.Log.e("LoginStatus", "❌ Exception marking user as Offline during logout: " + e.getMessage());
                    }
                    SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.clear();
                    editor.apply();
                    startActivity(new Intent(getActivity(), LoginActivity.class));
                    getActivity(). finishAffinity();
                }
            });
            builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    startActivity(new Intent(getActivity(), HomePageActivity.class));
//                    dialog.cancel();
                }
            });

            AlertDialog dialog = builder.create();
            dialog.show();

    }
}

