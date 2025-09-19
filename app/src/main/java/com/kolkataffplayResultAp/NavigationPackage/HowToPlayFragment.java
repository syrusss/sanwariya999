package com.kolkataffplayResultAp.NavigationPackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;


import com.kolkataffplayResultAp.Models.ReferDetailModel;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;

import java.util.List;


public class HowToPlayFragment extends Fragment {

    DataViewModel mainViewModel;
    View view;
    TextView youtube_link,txt_Desc;
    String youlink="",descp="";
    RelativeLayout layout;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view= inflater.inflate(R.layout.fragment_how_to_play, container, false);
        youtube_link=view.findViewById(R.id.youtube_link);
        txt_Desc=view.findViewById(R.id.txt_Desc);
        layout=view.findViewById(R.id.layout);
        View aboutTile = view.findViewById(R.id.aboutTile);

        layout.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                try {

                }
                catch (Exception e)
                {

                }

            }
        });

        // Open landing page when About tile is tapped
        if (aboutTile != null) {
            aboutTile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://matkajunction.online/LandingPage/Index.html"));
                        startActivity(intent);
                    } catch (Exception ignored) { }
                }
            });
        }

        youtube_link.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                try {
                    Intent in=new Intent(Intent.ACTION_VIEW, Uri.parse(youlink));
                    startActivity(in);
                }
                catch (Exception e)
                {

                }

            }
        });
        mutablelivedata();
        return view;
    }

    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.getReferEarnDetail().observe(getActivity(), new Observer<List<ReferDetailModel>>() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onChanged(List<ReferDetailModel> referDetailModels) {
              if(referDetailModels!=null)
              {
                  if(referDetailModels.size()>0)
                  {
                      youlink=referDetailModels.get(0).getYoutubelink();
                      descp=referDetailModels.get(0).getPlaydescription();
                      youtube_link.setText(youlink);
                      try {
                          com.kolkataffplayResultAp.Utils.TranslationManager.getInstance(getContext())
                                  .translateToAppLanguage(descp, new com.kolkataffplayResultAp.Utils.TranslationManager.TranslationCallback() {
                                      @Override
                                      public void onTranslated(String translatedText) {
                                          try {
                                              txt_Desc.setText(Html.fromHtml(translatedText));
                                          } catch (Exception ignored) {}
                                      }
                                  });
                      }
                      catch ( Exception e)
                      {

                      }


                  }
              }
            }
        });
    }
}
