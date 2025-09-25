package com.kolkataffplayResultAp.Activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;


import com.kolkataffplayResultAp.AdapterClasses.MarketListAdapter;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.MarketListModel;
import com.kolkataffplayResultAp.Models.TabGameList;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PlayGaliDeshawarActivity extends AppCompatActivity implements View.OnClickListener {

    RecyclerView recycleViewGaliDwshawar;
    public static String status;
    public static List<MarketListModel> marketList = new ArrayList<>();
    public static String marketId, marketName, marketStatus;
    MarketListAdapter adapter;
    public static LinearLayoutManager llm;
    private String memberId,memberStatus;
     View.OnClickListener onClickListener;
    public static ProgressBar progressBar;
    RelativeLayout wallet;
    int position;
    public static  List<TabGameList> list = new ArrayList<>();
    TextView historyGaliDeshawar,galiDeshawarWinningHistory,txt_delhirate;
    Intent intent;
    SwipeRefreshLayout swipeRefreshLayout;
    DataViewModel mainViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_play_gali_deshawar);
        init();



    }
    public void init()
    {
        onClickListener=this::onClick;
        finds();
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        memberStatus = sharedPreferences.getString("CustomerStatus", "");
        mutablelivedata();
        swaipRefreshMethod();
    }
    public void finds()
    {
        progressBar = new ProgressBar(this);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(getString(R.string.gali));
        wallet=toolbar.findViewById(R.id.wallet);
        wallet.setVisibility(View.GONE);

        recycleViewGaliDwshawar=findViewById(R.id.recycleViewGaliDwshawar);
        historyGaliDeshawar=findViewById(R.id.historyGaliDeshawar);
        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout);
        txt_delhirate=findViewById(R.id.txt_delhirate);
        historyGaliDeshawar.setOnClickListener(this);
        galiDeshawarWinningHistory=findViewById(R.id.galiDeshawarWinningHistory);
        galiDeshawarWinningHistory.setOnClickListener(this);
    }
    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.getdelhimarket().observe(this, new Observer<List<MarketListModel>>() {
            @Override
            public void onChanged(List<MarketListModel> marketListModels) {
                if(marketListModels!=null)
                {
                    if(marketListModels.size()>0)
                    {
                        marketList = marketListModels;
                        marketId = marketList.get(0).getMarketId();
                        if (marketList.size() > 0)
                        {
                            llm = new LinearLayoutManager(getApplicationContext());

                            recycleViewGaliDwshawar.setLayoutManager(llm);
                            adapter = new MarketListAdapter(getApplicationContext(), marketList,onClickListener,memberStatus);
                            recycleViewGaliDwshawar.setAdapter(adapter);
                            adapter.notifyDataSetChanged();

                        }
                    }
                }
            }
        });
        mainViewModel.getdelhirate().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                txt_delhirate.setText(s.toString());
            }
        });

    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    public void marketListModel()
    {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getDelhiMarket();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        marketList = response.body().getMarketList();
                        marketId = marketList.get(0).getMarketId();
                        if (marketList.size() > 0)
                        {
                            llm = new LinearLayoutManager(getApplicationContext());
                            txt_delhirate.setText(response.body().getDelhiRate());
                            recycleViewGaliDwshawar.setLayoutManager(llm);
                            adapter = new MarketListAdapter(getApplicationContext(), marketList,onClickListener,memberStatus);
                            recycleViewGaliDwshawar.setAdapter(adapter);
                            adapter.notifyDataSetChanged();

                        }
                    } else {
                        Toast.makeText(getApplicationContext(), "No Any Market", Toast.LENGTH_SHORT).show();
                    }
                }
                progressBar.hideDiaolg();
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
//                Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
            }
        });
    }








    private void swaipRefreshMethod() {
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                swipeRefreshLayout.setRefreshing(false);
                marketListModel();
            }
        });
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.historyGaliDeshawar) {
            Intent intent = new Intent(getApplicationContext(),GaliDeshawarBidHistoryActivity.class);
            startActivity(intent);
        } else if (v.getId() == R.id.galiDeshawarWinningHistory) {
            startActivity(new Intent(getApplicationContext(),GaliDeshawarWinningHistoryActivity.class));
        } else if (v.getId() == R.id.img_graph) {
            position = (Integer) v.getTag();
            marketId = String.valueOf(marketList.get(position).getMarketId());
            String activeStatus = String.valueOf(marketList.get(position).getMarketActiveStatus());
            if (activeStatus.equalsIgnoreCase("active")) {
                Intent intent1 = new Intent(getApplicationContext(), ChartActivity.class);
                intent1.putExtra("MarketId", marketId);
                startActivity(intent1);
            } else {
                View view = (View) v.getTag(R.integer.game_list_recycler_position);
                if (view != null) {
                    view.startAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.shake));
                }
                Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(500);
                Toast.makeText(getApplicationContext(), "Market is Closed", Toast.LENGTH_SHORT).show();
            }
        } else if (v.getId() == R.id.game_list_linear_layout) {
            position = (Integer) v.getTag();
            marketId = String.valueOf(marketList.get(position).getMarketId());
            marketName = String.valueOf(marketList.get(position).getMarketName());
            marketStatus = String.valueOf(marketList.get(position).getMarketActiveStatus());
            if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("active")) {
                intent = new Intent(getApplicationContext(), GameCategoriesActivity.class);
                intent.putExtra("marketStatus", marketStatus);
                intent.putExtra("marketId", marketId);
                intent.putExtra("marketName", marketName);
                startActivity(intent);
            }
            else if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("Close"))
            {
                View view = (View) v.getTag(R.integer.game_list_recycler_position);
                view.startAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.shake));
                Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(500);
                Toast.makeText(getApplicationContext(), "Market is Closed", Toast.LENGTH_SHORT).show();
            }
            else if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("Betting"))
            {
                View view = (View) v.getTag(R.integer.game_list_recycler_position);
                view.startAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.shake));
                Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(500);
            }
        }
    }


}
