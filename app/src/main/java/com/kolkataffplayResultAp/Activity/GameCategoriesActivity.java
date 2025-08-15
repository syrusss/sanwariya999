package com.kolkataffplayResultAp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.kolkataffplayResultAp.AdapterClasses.MyAdapter;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.ProfileDetailsModal;
import com.kolkataffplayResultAp.Models.TabGameList;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;

import com.kolkataffplayResultAp.RoomDatabase.ProfileDetailListTable;
import com.kolkataffplayResultAp.RoomDatabase.RoomViewModel;
import com.kolkataffplayResultAp.Utility.GameNumberList;
import com.kolkataffplayResultAp.R;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GameCategoriesActivity extends AppCompatActivity implements View.OnClickListener, Serializable {
    Toolbar toolbar;
    RelativeLayout wallet;
    ImageView imgSingleDigit;
    String marketId = "", marketName = "", marketStatus = "";
    List<TabGameList> list = new ArrayList<>();
    TabLayout tabLayout;
    ViewPager viewPager;
    public TextView wallet_balanceToolbar;
    public TextView toolbarTitle;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    public  static  List<String> countingList = new ArrayList<>();
    ProgressBar progressBar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_categories);
        Intent intent = getIntent();
        progressBar = new ProgressBar(this);
        marketName = intent.getStringExtra("marketName");
        marketId = intent.getStringExtra("marketId");
        marketStatus = intent.getStringExtra("marketStatus");
        getListTab();
        init();
        mutablelivedata();

        singleDigite();
    }


    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }


    @Override
    public void onClick(View v)
    {

    }

    private void init()
    {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);
        toolbarTitle.setText(marketName);
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        toolbarTitle.setText(marketName);
        setSupportActionBar(toolbar);
        wallet= toolbar.findViewById(R.id.wallet);
        wallet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(GameCategoriesActivity.this,WalletPageActivity.class));
            }
        });
        tabLayout = (TabLayout) findViewById(R.id.tabLayout);
        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);
        viewPager = (ViewPager) findViewById(R.id.viewPager);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        countingList.clear();
        for (int i=0;i<100;i++){
            if (i<10){
                countingList.add("0"+String.valueOf(i));
                continue;
            }
            countingList.add(String.valueOf(i));

        }

    }


    public void getListTab() {

        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getTabGameList(marketId, marketName);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                progressBar.hideDiaolg();
                if (response.isSuccessful()) {
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        list = response.body().getTabGameLists();

                        if (list != null) {
                            final MyAdapter adapter = new MyAdapter(getApplicationContext(), getSupportFragmentManager(), list.size(),list,marketId,marketName,marketStatus);
                            viewPager.setAdapter(adapter);
                            tabLayout.setupWithViewPager(viewPager);
                        }
                    } else {
                        Toast.makeText(GameCategoriesActivity.this, "no any tab", Toast.LENGTH_SHORT).show();
                    }
                }
            }
            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                progressBar.hideDiaolg();
                Toast.makeText(GameCategoriesActivity.this, "Network Connection Failure", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void singleDigite(){
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getGameNumber();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()){
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")){
                        GameNumberList.setGameNumberList(response.body().getNumberList());
                    }else{
                        Toast.makeText(getApplicationContext(), "List Can Not Fetch", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getApplicationContext(), "Network Conneciton Failure", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void setArguments(Bundle args) {
    }

    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.profileDetails().observe(this, new Observer<List<ProfileDetailsModal>>() {
            @Override
            public void onChanged(List<ProfileDetailsModal> profileDetailsModals) {
                if (profileDetailsModals != null)
                {
                    if (profileDetailsModals.size() > 0)
                    {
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


}
