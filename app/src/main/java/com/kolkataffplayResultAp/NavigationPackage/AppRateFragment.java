package com.kolkataffplayResultAp.NavigationPackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.R;
public class AppRateFragment extends Fragment {


    View view;
    String appRatingUrl ="";
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view =  inflater.inflate(R.layout.fragment_app_rate, container, false);
        appRatingUrl = HomePageActivity.appUrl;
        appRating();
        return view;
    }

    private void appRating()
    {
        try
        {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(appRatingUrl)));
        }
        catch (ActivityNotFoundException e){
            Toast.makeText(getActivity(), "You did'n have any app can open this link", Toast.LENGTH_SHORT).show();
        }
    }
}
