package com.sanwariya999.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import com.sanwariya999.AdapterClasses.StarLineWinningHistoryAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.Models.StarLineMarketModel;
import com.sanwariya999.Mvvm.DataViewModel;

import com.sanwariya999.RoomDatabase.ProfileDetailListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import com.sanwariya999.R;
public class StarLineWinningHistoryActivity extends AppCompatActivity {
    StarLineWinningHistoryAdapter adapter;
    List<StarLineMarketModel> list = new ArrayList<>();
    LinearLayoutManager llm;
    RecyclerView recyclerView;
    ProgressBar progressBar;
    String status;
    public static TextView wallet_balanceToolbar;
    TextView toolbarTitle;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    String str_markettype;
    Toolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_star_line_winning_history);
        init();
        mutablelivedata();

    }
    private void init()
    {
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        str_markettype= getIntent().getStringExtra("MarketType");
        
        // Set immediate toolbar title based on MarketType
        if ("starline_market_one".equalsIgnoreCase(str_markettype)) {
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Play Jackpot Today's Results");
        } else if ("starline_market_two".equalsIgnoreCase(str_markettype)) {
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Starline Game Today's Results");
        } else {
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Today's Results");
        }


        recyclerView = findViewById(R.id.starLineWinningHistory);
        progressBar = new ProgressBar(this);
        getGameList();
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
    private void getGameList() {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getStarLineMarket(StarLineMarketActivity.str_markettype);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    progressBar.hideDiaolg();
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success"))
                    {
                        list = response.body().getStarLineMarketList();
                        llm = new LinearLayoutManager(getApplicationContext());
                        recyclerView.setLayoutManager(llm);
                        adapter = new StarLineWinningHistoryAdapter(getApplicationContext(), list);
                        recyclerView.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                    }

                    else {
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
        mainViewModel.getAdminDetailsall().observe(this, new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels1) {
                if (adminDetaisModels1 != null) {
                    if (adminDetaisModels1.size() > 0)
                    {
                        if(str_markettype!=null){
                            if(str_markettype.equalsIgnoreCase("starline_market")){
                                ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename()+" Today's Results");
                            }else if(str_markettype.equalsIgnoreCase("starline_market_one")){
                                ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename2()+" Today's Results");
                            }else if(str_markettype.equalsIgnoreCase("starline_market_two")){
                                ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename3()+" Today's Results");
                            }else{
                                ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Today's Results");
                            }
                        }else{
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Today's Results");
                        }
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

