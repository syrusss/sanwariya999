package com.kolkataffplayResultAp.Activity;


import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.ProfileDetailsModal;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;

import com.kolkataffplayResultAp.RoomDatabase.ProfileDetailListTable;
import com.kolkataffplayResultAp.RoomDatabase.RoomViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import rubikstudio.library.LuckyWheelView;
import rubikstudio.library.model.LuckyItem;
import com.kolkataffplayResultAp.R;

public class SpinnerGameActivity extends AppCompatActivity implements View.OnClickListener
{

    AppCompatButton btnPlayNow;
    RelativeLayout layoutGame;
    ImageView imgSpinne;
    private static final Random RANDOM = new Random();
    private int degree = 0, degreeOld = 0;
    private static final float HALF_SECTOR = 360f / 37f / 2f;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    public static TextView wallet_balanceToolbar;
    TextView toolbarTitle,starlinemarket;
    LuckyWheelView luckyWheelView;
    List<LuckyItem> data = new ArrayList<>();
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spinner_game);
        init();
        mutablelivedata();
        luckyWheelView = (LuckyWheelView) findViewById(R.id.luckyWheel);
        luckyWheelView.setTouchEnabled(false);
        setData();
        getChartStarLine();

    }

    private void init()
    {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("Roulette Game");
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        progressBar = new ProgressBar(this);
        btnPlayNow = findViewById(R.id.btnPlayNow);

//        layoutGame= findViewById(R.id.layoutGame);
        btnPlayNow.setOnClickListener(this);

        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
    }


    public void setData()
    {

        LuckyItem luckyItem0 = new LuckyItem();
        luckyItem0.topText = "0";

        luckyItem0.color = "#24A529";
        data.add(luckyItem0);

        LuckyItem luckyItem1 = new LuckyItem();
        luckyItem1.topText = "1";

        luckyItem1.color =  "#F44336";
        data.add(luckyItem1);

        LuckyItem luckyItem2 = new LuckyItem();
        luckyItem2.topText = "2";

        luckyItem2.color = "#24A529";
        data.add(luckyItem2);

        LuckyItem luckyItem3 = new LuckyItem();
        luckyItem3.topText = "3";
        luckyItem3.color =  "#F44336";
        data.add(luckyItem3);


        LuckyItem luckyItem4 = new LuckyItem();
        luckyItem4.topText = "4";
        luckyItem4.color = "#24A529";
        data.add(luckyItem4);


        LuckyItem luckyItem5 = new LuckyItem();
        luckyItem5.topText = "5";
        luckyItem5.color = "#F44336";
        data.add(luckyItem5);

        LuckyItem luckyItem6 = new LuckyItem();
        luckyItem6.topText = "6";
        luckyItem6.color = "#24A529";
        data.add(luckyItem6);


        LuckyItem luckyItem7 = new LuckyItem();
        luckyItem7.topText = "7";
        luckyItem7.color = "#F44336";
        data.add(luckyItem7);

        LuckyItem luckyItem8 = new LuckyItem();
        luckyItem8.topText = "8";
        luckyItem8.color ="#24A529";
        data.add(luckyItem8);


        LuckyItem luckyItem9 = new LuckyItem();
        luckyItem9.topText = "9";
        luckyItem9.color =  "#F44336";
        data.add(luckyItem9);


        luckyWheelView.setData(data);
        luckyWheelView.setRound(5);
    }

    public void mutablelivedata() {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.profileDetails().observe(this, new Observer<List<ProfileDetailsModal>>() {
            @Override
            public void onChanged(List<ProfileDetailsModal> profileDetailsModals) {
                if (profileDetailsModals != null) {
                    if (profileDetailsModals.size() > 0) {
                        ProfileDetailListTable profileDetailListTable = new ProfileDetailListTable(profileDetailsModals);
                        noteViewModel.InsertProfileDetailList(profileDetailListTable);
                    }
                }
            }
        });
        mainViewModel.getwalletbalance().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                if(s!=null)
                {

                    wallet_balanceToolbar.setText("\u20B9"+s);
                }
            }
        });
    }


    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnPlayNow)
        {
//            setSpinner();
            Intent intent  = new Intent(this,ReplaceActivity.class);
            intent.putExtra("typeId","8");
            startActivity(intent);
        }
    }

    private void getChartStarLine()
    {
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.GetRoulettBet();
        call.enqueue(new Callback<DataResponse>()
        {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful())
                {
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success"))
                    {
                        int index=  Integer.parseInt(response.body().getRoulettwinningbat());

                        luckyWheelView.startLuckyWheelWithTargetIndex(index);
                    }
                    else {
//                        luckyWheelView.startLuckyWheelWithTargetIndex(10);

                    }
                }

            }
            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getApplicationContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
            }
        });
    }




    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
