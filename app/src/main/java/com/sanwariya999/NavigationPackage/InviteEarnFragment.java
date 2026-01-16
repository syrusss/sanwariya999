package com.sanwariya999.NavigationPackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.Models.ReferDetailModel;
import com.sanwariya999.R;

import java.util.List;

public class InviteEarnFragment extends Fragment {

    View view;
    private String memberId = "";
    private String baseUrl = "";
    private DataViewModel mainViewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_invite_earn, container, false);
        
        // Get member ID and fetch referral details from API
        getMemberIdAndFetchReferralDetails();
        
        return view;
    }
    
    private void getMemberIdAndFetchReferralDetails() {
        try {
            // Get member ID from SharedPreferences
            SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", Context.MODE_PRIVATE);
            memberId = sharedPreferences.getString("CustomerId", "");
            
            if (memberId.isEmpty()) {
                Log.e("InviteEarnFragment", "Member ID not found in SharedPreferences");
                Toast.makeText(getActivity(), "Please login first to share referral link", Toast.LENGTH_SHORT).show();
                return;
            }
            
            // Initialize ViewModel and fetch referral details
            mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
            mainViewModel.getReferEarnDetail().observe(getViewLifecycleOwner(), new Observer<List<ReferDetailModel>>() {
                @Override
                public void onChanged(List<ReferDetailModel> referDetailModels) {
                    if (referDetailModels != null && referDetailModels.size() > 0) {
                        ReferDetailModel referDetail = referDetailModels.get(0);
                        baseUrl = referDetail.getAppurl();
                        
                        if (baseUrl != null && !baseUrl.isEmpty()) {
                            shareInviteUrl();
                        } else {
                            // Fallback to constant URL if API doesn't provide URL
                            baseUrl = com.sanwariya999.Utils.AppConstants.LANDING_PAGE_FALLBACK_URL;
                            shareInviteUrl();
                        }
                    } else {
                        // Fallback to constant URL if no data from API
                        baseUrl = com.sanwariya999.Utils.AppConstants.LANDING_PAGE_FALLBACK_URL;
                        shareInviteUrl();
                    }
                }
            });
            
        } catch (Exception e) {
            Log.e("InviteEarnFragment", "Error getting member ID: " + e.getMessage());
            Toast.makeText(getActivity(), "Error creating referral link", Toast.LENGTH_SHORT).show();
        }
    }
    
    private void shareInviteUrl() {
        try {
            // Create dynamic referral URL with member ID
            String inviteUrl = baseUrl + "?ref=" + memberId;
            String shareMessage = "Join me on this amazing platform! Use my referral link: " + inviteUrl;
            
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Invite to Join - Referral Link");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            startActivity(Intent.createChooser(shareIntent, "Share Referral Link"));
            
            Log.d("InviteEarnFragment", "Sharing referral URL: " + inviteUrl);
            
        } catch (Exception e) {
            Log.e("InviteEarnFragment", "Error sharing invite URL: " + e.getMessage());
            Toast.makeText(getActivity(), "Error sharing referral link", Toast.LENGTH_SHORT).show();
        }
    }
}

