package com.kolkataffplayResultAp.NavigationPackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.google.firebase.dynamiclinks.ShortDynamicLink;
import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.Activity.MainActivity;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Models.ReferDetailModel;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;


import java.util.List;

import static android.content.Context.MODE_PRIVATE;

public class InviteEarnFragment extends Fragment {


    View view;
    String memberId;

    String memberIdRefer;
    String offerCode;
    String offerAmount;
    SharedPreferences sharedPreferences;
    ProgressBar progressBar;
    boolean isOffer=false;
    String appUrl;
    DataViewModel mainViewModel;
    String appurl;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_invite_earn, container, false);
        appUrl = HomePageActivity.appUrl;
        sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        offerCode = MainActivity.offerCode;
        offerAmount = MainActivity.offerAmount;
        init();
        return view;
    }
    private void init()
    {
        getPreferenceData();
        progressBar = new ProgressBar(getActivity());
        mutablelivedata();


    }
    public void createlink(String sharelinktext)
    {
        progressBar.showDialog();
        Task<ShortDynamicLink> shortLinkTask = FirebaseDynamicLinks.getInstance().createDynamicLink()
                .setLongLink(Uri.parse(sharelinktext))
                .buildShortDynamicLink()
                .addOnCompleteListener(getActivity(), new OnCompleteListener<ShortDynamicLink>() {
                    @Override
                    public void onComplete(@NonNull Task<ShortDynamicLink> task) {
                        progressBar.hideDiaolg();
                        if (task.isSuccessful()) {
                            Uri shortLink = task.getResult().getShortLink();
                            Uri flowchartLink = task.getResult().getPreviewLink();
                            Log.e("main ", "short link " + shortLink.toString());
                            Intent intent = new Intent();
                            intent.setAction(Intent.ACTION_SEND);
                            intent.putExtra(Intent.EXTRA_TEXT, shortLink.toString());
                            intent.setType("text/plain");
                            startActivity(intent);


                        } else {
                            progressBar.hideDiaolg();
                            Log.e("main", " error " + task.getException());

                        }
                    }});
    }
    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(getActivity()).get(DataViewModel.class);
        mainViewModel.getReferEarnDetail().observe(getActivity(), new Observer<List<ReferDetailModel>>() {
            @Override
            public void onChanged(List<ReferDetailModel> referDetailModels)
            {
                if(referDetailModels!=null)
                {
                    if(referDetailModels.size()>0)
                    {
                      appUrl=  referDetailModels.get(0).getAppurl();
                      createlink(appUrl);
                    }
                }
            }
        });
    }

    public void getPreferenceData()
    {
        sharedPreferences = getActivity().getSharedPreferences("ReferAppData", MODE_PRIVATE);
        memberId = sharedPreferences.getString("referid", "");

    }
}
