package com.sanwariya999.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.sanwariya999.AdapterClasses.StarLineMarketAdapter;
import com.sanwariya999.AdapterClasses.StarLineRateAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.Models.StarLineMarketModel;
import com.sanwariya999.Models.StarLineRateModel;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.Mvvm.FetchDataRepository;
import com.sanwariya999.R;
import com.sanwariya999.RoomDatabase.ProfileDetailListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class StarLineMarketActivity extends AppCompatActivity implements View.OnClickListener {

    StarLineRateAdapter adapterRate;
    List<StarLineRateModel> listRate = new ArrayList<>();
    LinearLayoutManager llmm;
    RecyclerView recyclerViewRate;


    StarLineMarketAdapter adapter;
    List<StarLineMarketModel> list = new ArrayList<>();
    LinearLayoutManager llm;
    RecyclerView recyclerView;
    int position;
    ProgressBar progressBar;
    String status;
    String bettingTimeStarLine, statusStarLine;
    View.OnClickListener onClickListener;
    String marketName="StarLineGame";
    TextView historyStarLineBid,starLineWinningNumberHistory,starLineRate;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    public static TextView wallet_balanceToolbar;
    TextView toolbarTitle,starlinemarket;
    ImageView chartStarline;
    public static String str_markettype;
    Toolbar toolbar;
    TextView txt_gamerate;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_star_line_market);
        init();
        mutablelivedata();
        getRateListStarLine();
        roomdatabase();
    }

    private void init() {
         toolbar = (Toolbar) findViewById(R.id.toolbarStarline);
        chartStarline = toolbar.findViewById(R.id.chartStarline);
        chartStarline.setOnClickListener(this);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);
//        toolbarTitle.setText(getString(R.string.title_star_line_game));
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        onClickListener=this::onClick;
        progressBar = new ProgressBar(this);
        recyclerView = findViewById(R.id.starLineMarketRecyclerView);
        txt_gamerate = findViewById(R.id.txt_gamerate);
        recyclerViewRate = findViewById(R.id.starRateRecycler);
        if (recyclerViewRate == null) {
            recyclerViewRate = (RecyclerView) findViewById(R.id.starRateRecycler);
        }
        if (recyclerView == null) {
            recyclerView = (RecyclerView) findViewById(R.id.starLineMarketRecyclerView);
        }
        str_markettype= getIntent().getStringExtra("MarketType");
        
        // Set immediate toolbar title and game-rate label based on MarketType
        if ("starline_market_one".equalsIgnoreCase(str_markettype)) {
            toolbarTitle.setText(getString(R.string.title_play_jackpot));
            txt_gamerate.setText(getString(R.string.label_kolkata_game_rates));
        } else if ("starline_market_two".equalsIgnoreCase(str_markettype)) {
            toolbarTitle.setText("Starline Game");
            txt_gamerate.setText(getString(R.string.label_starline_game_rates));
        } else {
            toolbarTitle.setText("Starline Game");
            txt_gamerate.setText(getString(R.string.label_starline_game_rates));
        }
        
        starlinemarket= findViewById(R.id.starlinemarket);
        historyStarLineBid = findViewById(R.id.historyStarLineBid);
        starLineWinningNumberHistory = findViewById(R.id.starLineWinningNumberHistory);
        starLineRate = findViewById(R.id.starLineRate);
        historyStarLineBid.setOnClickListener(this);
        starLineWinningNumberHistory.setOnClickListener(this);
        starLineRate.setOnClickListener(this);
        starlinemarket.setOnClickListener(this::onClick);
//        getGameList();

        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

    }
    private void getRateListStarLine() {
        // Don't show progress bar here - let getGameList handle it
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getStarLineRate(str_markettype);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        listRate = response.body().getStarLineRateModels();
                        if (recyclerViewRate != null) {
                            llmm = new LinearLayoutManager(getApplicationContext());
                            recyclerViewRate.setLayoutManager(llmm);
                            adapterRate = new StarLineRateAdapter(getApplicationContext(), listRate);
                            recyclerViewRate.setAdapter(adapterRate);
                            adapterRate.notifyDataSetChanged();
                        }
                    }

                    else {
                        Toast.makeText(getApplicationContext(), "List Can't Fetch", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getApplicationContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void getGameList() {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getStarLineMarket(str_markettype);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                progressBar.hideDiaolg();
                if (response.isSuccessful())
                {
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        list = response.body().getStarLineMarketList();
                        if (recyclerView != null) {
                            llm = new LinearLayoutManager(getApplicationContext());
                            recyclerView.setLayoutManager(llm);
                            adapter = new StarLineMarketAdapter(getApplicationContext(), list, onClickListener);
                            recyclerView.setAdapter(adapter);
                            adapter.notifyDataSetChanged();
                        }
                    } else {
                        Toast.makeText(getApplicationContext(), "List Can't Fetch", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getApplicationContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
            }
        });
    }

    @Override
    public void onClick(View v) {
        int vid = v.getId();
        if (vid == R.id.startLineTopLayout || vid == R.id.playstarline || vid == R.id.starLinestop) {
            Object tag = v.getTag();
            if (!(tag instanceof Integer)) return;
            position = (Integer) tag;
            bettingTimeStarLine = String.valueOf(list.get(position).getMarket_time());
            statusStarLine = String.valueOf(list.get(position).getActive_status());
            String marketId = String.valueOf(list.get(position).getMarket_id());
            if (list.get(position).getActive_status().equalsIgnoreCase("Active")) {
                Intent intent = new Intent(this, StarLineCategoryActivity.class);
                intent.putExtra("bettingTimeStarLine", bettingTimeStarLine);
                intent.putExtra("MarketId", marketId);
                intent.putExtra("MarketType",str_markettype);
                intent.putExtra("statusStarLine", statusStarLine);
                startActivity(intent);
                //TODO go next Activity
            }
            else if (list.get(position).getActive_status().equalsIgnoreCase("Close")) {
                Toast.makeText(getApplicationContext(), "Betting Open Coming Soon Please Wait", Toast.LENGTH_LONG).show();
                //Todo set message close game
            }
        }
        else if(v.getId() == R.id.historyStarLineBid){
            Intent intent = new Intent(StarLineMarketActivity.this,StarLineTransectionHistoryAcitvity.class);
            intent.putExtra("MarketType",str_markettype);
            startActivity(intent);
        }
        else if(v.getId() == R.id.starLineWinningNumberHistory){
            Intent intent = new Intent(StarLineMarketActivity.this,StarLineWinningHistoryActivity.class);
            intent.putExtra("MarketType",str_markettype);
            startActivity(intent);
        }
        else if (v.getId() == R.id.starLineRate){
            Intent intent = new Intent(StarLineMarketActivity.this,StarLineRateActivity.class);
            intent.putExtra("MarketType",str_markettype);
            startActivity(intent);
        }
        else if (v.getId() == R.id.chartStarline){
            Intent intent = new Intent(StarLineMarketActivity.this,StarLineChartActivity.class);
            intent.putExtra("MarketType",str_markettype);
            startActivity(intent);
        }
        else if (v.getId() == R.id.starlinemarket) {
            Intent intent = new Intent(StarLineMarketActivity.this, StarLineChartActivity.class);
            intent.putExtra("MarketType",str_markettype);
            startActivity(intent);
        }




    }

    @Override
    protected void onPause() {
        try { if (progressBar != null) progressBar.hideDiaolg(); } catch (Exception ignored) { }
        super.onPause();
    }

    @Override
    protected void onStop() {
        try { if (progressBar != null) progressBar.hideDiaolg(); } catch (Exception ignored) { }
        super.onStop();
    }


    public void mutablelivedata() {
        try {
            FetchDataRepository.starlinemarketlist.setValue(null);
        }catch (Exception e)
        {

        }
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.profileDetails().observe(this, new Observer<List<ProfileDetailsModal>>()
        {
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
        mainViewModel.getstarlinemarketlist(str_markettype).observe(this, new Observer<List<StarLineMarketModel>>() {
            @Override
            public void onChanged(List<StarLineMarketModel> starLineMarketModels) {
                // Hide progress bar when data is received (regardless of success/failure)
                try {
                    if (progressBar != null) {
                        progressBar.hideDiaolg();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
                if(starLineMarketModels!=null)
                {
                    if(starLineMarketModels.size()>0)
                    {
                        list=starLineMarketModels;
                        if (recyclerView != null) {
                            llm = new LinearLayoutManager(getApplicationContext());
                            recyclerView.setLayoutManager(llm);
                            adapter = new StarLineMarketAdapter(getApplicationContext(), list, onClickListener);
                            recyclerView.setAdapter(adapter);
                            adapter.notifyDataSetChanged();
                        }
                    }
                }
            }
        });
        mainViewModel.getAdminDetailsall().observe(this, new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels1) {
                if (adminDetaisModels1 != null)
                {
                    if (adminDetaisModels1.size() > 0)
                    {
                        if(str_markettype.equalsIgnoreCase("starline_market"))
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename()+"");
                        else if(str_markettype.equalsIgnoreCase("starline_market_one"))
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(getString(R.string.title_play_jackpot));
                        else if(str_markettype.equalsIgnoreCase("starline_market_two"))
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename3()+"");


                        // Set game-rate title based on market type
                        if ("starline_market_one".equalsIgnoreCase(str_markettype)) {
                        // Play Jackpot flow
                            txt_gamerate.setText(getString(R.string.label_kolkata_game_rates));
                        } else {
                            txt_gamerate.setText(getString(R.string.label_starline_game_rates));
                        }


                    }
                }
            }
        });
    }

    public void roomdatabase() {
        noteViewModel.getprofiledetailslist().observe(this, new Observer<List<ProfileDetailListTable>>() {
            @Override
            public void onChanged(List<ProfileDetailListTable> profileDetailListTables) {
                if (profileDetailListTables != null) {
                    if (profileDetailListTables.size() > 0) {
                        HomePageActivity.wallet_amt = profileDetailListTables.get(0).getProfileDetailsModals().get(0).getMember_wallet_balance();
//                        wallet_balanceToolbar.setText(HomePageActivity.wallet_amt);
                    }
                }
            }
        });
    }


    @Override
    public void onBackPressed() {
        // Check if we came from Game Rate screen
        boolean fromGameRate = getIntent().getBooleanExtra("fromGameRate", false);
        if (fromGameRate) {
            // Navigate back to HomePageActivity and show Game Rate fragment
            Intent intent = new Intent(this, HomePageActivity.class);
            intent.putExtra("navigateToGameRate", true);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}

