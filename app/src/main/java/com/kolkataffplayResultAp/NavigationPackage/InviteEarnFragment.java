package com.kolkataffplayResultAp.NavigationPackage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.kolkataffplayResultAp.R;

public class InviteEarnFragment extends Fragment {

    View view;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_invite_earn, container, false);
        
        // Directly share the specified URL
        shareInviteUrl();
        
        return view;
    }
    
    private void shareInviteUrl() {
        try {
            String inviteUrl = "https://matkajunction.online/LandingPage/Index.html";
            String shareMessage = "Join me on this amazing platform! " + inviteUrl;
            
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Invite to Join");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            startActivity(Intent.createChooser(shareIntent, "Share with Friends"));
        } catch (Exception e) {
            Log.e("InviteEarnFragment", "Error sharing invite URL: " + e.getMessage());
        }
    }
    
    // Old functionality removed - now using direct URL sharing
}
