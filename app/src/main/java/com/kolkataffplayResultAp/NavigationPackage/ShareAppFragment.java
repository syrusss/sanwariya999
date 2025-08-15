package com.kolkataffplayResultAp.NavigationPackage;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.R;

public class ShareAppFragment extends Fragment {

    View view;
    String AppUrl;
    String AppContent;
    String shareMessag;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view =  inflater.inflate(R.layout.fragment_share_app, container, false);
        AppUrl = HomePageActivity.appUrl;
        AppContent = HomePageActivity.appContent;
        shareApp();


        return view;
    }

    private void shareApp()
    {
        try {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT,"DisawarKing");
            shareMessag = AppContent + "\n"  +  AppUrl;
            shareIntent.putExtra(Intent.EXTRA_TEXT,shareMessag);
            startActivity(Intent.createChooser(shareIntent,"Choose One"));
        }
        catch (Exception e){
            Toast.makeText(getActivity(), "App Can't Share", Toast.LENGTH_SHORT).show();
        }

    }
}
