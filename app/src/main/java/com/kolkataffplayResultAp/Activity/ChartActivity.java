package com.kolkataffplayResultAp.Activity;


import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.ChartDayListModel;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.R;


import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChartActivity extends AppCompatActivity implements View.OnClickListener {

    RecyclerView list_chart;
    List<List<ChartDayListModel>> chartdaylistmodel=new ArrayList<>();
    WeekChartListAdapter weekChartListAdapter;
    public static TextView wallet_balanceToolbar;
    TextView toolbarTitle;
    TextView btn_default;
    String marketid;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chart);
        init();
    }
    public void init()
    {
        finds();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false);
        list_chart.setLayoutManager(linearLayoutManager);
        weekChartListAdapter = new WeekChartListAdapter(this,chartdaylistmodel,this::onClick);
        list_chart.setAdapter(weekChartListAdapter);
        marketid= getIntent().getStringExtra("MarketId");
        marketListModel();
    }
    public void finds()
    {
        progressBar = new ProgressBar(this);
        list_chart=findViewById(R.id.list_chart);
        btn_default=findViewById(R.id.btn_default);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);

        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbarTitle.setText(getString(R.string.title_chart));
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
    private void marketListModel() {
        progressBar.showDialog();

        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getMarketChartList(marketid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                progressBar.hideDiaolg();
                if (response.isSuccessful()) {
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        chartdaylistmodel = response.body().getChartdaylistmodel();
                        if(chartdaylistmodel.size()>0) {
                            weekChartListAdapter.setData(chartdaylistmodel);
                            btn_default.setVisibility(View.GONE);
                        }
                        else
                        {
                            btn_default.setVisibility(View.VISIBLE);

                        }

                    } else {
                        btn_default.setVisibility(View.VISIBLE);
//                        Toast.makeText(getApplicationContext(), "No Any Market", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                progressBar.hideDiaolg();
                btn_default.setVisibility(View.VISIBLE);
                Log.i("Error",t.toString());
//                Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public void onClick(View v) {
        // Handle click events here if needed
    }
}
