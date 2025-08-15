package com.kolkataffplayResultAp.Activity;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.kolkataffplayResultAp.AdapterClasses.DelhiMainChartListAdapter;
import com.kolkataffplayResultAp.AdapterClasses.StarLineChartAdapter;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.AdminDetaisModel;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.DelhiChartMainDayListModel;
import com.kolkataffplayResultAp.Models.StarLineChartModel;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class StarLineChartActivity extends AppCompatActivity  implements View.OnClickListener {
    RecyclerView recyclerView;
    LinearLayoutManager llm;
    List<StarLineChartModel> list;
    StarLineChartAdapter adapter;
    String status;
    ProgressBar progressBar;
    RelativeLayout wallet;
    public static TextView wallet_balanceToolbar;
    TextView toolbarTitle,txt_nodata;
    List<DelhiChartMainDayListModel> chartdaylistmodel=new ArrayList<>();
    DelhiMainChartListAdapter delhiMainChartListAdapter;
    LinearLayoutManager layoutManager;
    DataViewModel mainViewModel;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_star_line_chart);
        init();
        mutablelivedata();
    }

    public void mutablelivedata() {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.getAdminDetailsall().observe(this, new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels1) {
                if (adminDetaisModels1 != null) {
                    if (adminDetaisModels1.size() > 0)
                    {
                        ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename()+" Chart");
                        if(StarLineMarketActivity.str_markettype.equalsIgnoreCase("starline_market"))
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename()+" Chart");
                        else if(StarLineMarketActivity.str_markettype.equalsIgnoreCase("starline_market_one"))
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename2()+" Chart");
                        else if(StarLineMarketActivity.str_markettype.equalsIgnoreCase("starline_market_two"))
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename3()+" Chart");

                    }
                }
            }
        });
    }

    private void init() {
        progressBar = new ProgressBar(this);
        recyclerView = findViewById(R.id.listTimeCartStarLine);
        txt_nodata = findViewById(R.id.txt_nodata);
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);
        wallet=toolbar.findViewById(R.id.wallet);
        wallet.setVisibility(View.GONE);
        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbarTitle.setText("Kolkata ff Chart");
        layoutManager = new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false);
        recyclerView.setLayoutManager(layoutManager);
        delhiMainChartListAdapter = new DelhiMainChartListAdapter(this,chartdaylistmodel,this::onClick);
        recyclerView.setAdapter(delhiMainChartListAdapter);
        getChartStarLine();
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
    private void getChartStarLine() {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getStarLineChart(StarLineMarketActivity.str_markettype);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful())
                {
                    progressBar.hideDiaolg();
                    chartdaylistmodel = response.body().getDelhichartlistmodel();
                    if(chartdaylistmodel.size()>0)
                    {
                        delhiMainChartListAdapter.setData(chartdaylistmodel);
//                            btn_default.setVisibility(View.GONE);
                    }
                    else
                    {
//                        btn_default.setVisibility(View.VISIBLE);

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

    }
}
