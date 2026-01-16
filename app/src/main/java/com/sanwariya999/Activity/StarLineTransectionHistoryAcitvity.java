package com.sanwariya999.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import com.sanwariya999.AdapterClasses.StarLineTransectionHistoryAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.Models.StarLineTrasactionHistoryModel;
import com.sanwariya999.Mvvm.DataViewModel;

import com.sanwariya999.RoomDatabase.ProfileDetailListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import com.sanwariya999.R;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class StarLineTransectionHistoryAcitvity extends AppCompatActivity implements View.OnClickListener {
    List<StarLineTrasactionHistoryModel> list = new ArrayList<>();
    RecyclerView recyclerView;
    StarLineTransectionHistoryAdapter adapter;
    LinearLayoutManager llm;
    String memberId;
    public static TextView wallet_balanceToolbar;
    TextView toolbarTitle;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    ProgressBar progressBar;
    TextView noListText;
    String str_markettype;
    Toolbar toolbar;
    TextView dateFrom, dateTo;
    TextView txt;
    View view;
    int year, month, dayOfMonth;
    AppCompatButton showBidHistoryBtn;
    String getCurrentDate;
    String dateToString="";
    String dateFromString="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_star_line_transection_history_acitvity);
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        
        // Enable screenshot restriction
        enableScreenshotRestriction();
        
        init();
        mutablelivedata();



    }

    private void init() {
        progressBar = new ProgressBar(this);
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        noListText = findViewById(R.id.noListText);
        str_markettype= getIntent().getStringExtra("MarketType");

        dateFrom = findViewById(R.id.dateFrom);
        dateTo = findViewById(R.id.dateTo);
        showBidHistoryBtn = findViewById(R.id.showBidHistoryBtn);

        txt = findViewById(R.id.txt);
        showBidHistoryBtn.setOnClickListener(this);
        dateFrom.setOnClickListener(this);
        dateTo.setOnClickListener(this);

        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        
        // Set immediate toolbar title based on MarketType
        if ("starline_market_one".equalsIgnoreCase(str_markettype)) {
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Play Jackpot Bid History");
        } else if ("starline_market_two".equalsIgnoreCase(str_markettype)) {
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Starline Game Bid History");
        } else {
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Starline Game Bid History");
        }
        recyclerView = findViewById(R.id.starLineTransectionHistoryRecyclerView);
        SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
        getCurrentDate = sdf.format(new Date());
        dateTo.setText(getCurrentDate);
        dateFrom.setText(getCurrentDate);
//        getHistoryStarLine();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
    private void getHistoryStarLine() {
        dateToString = dateTo.getText().toString().trim();
        dateFromString = dateFrom.getText().toString().trim();
        progressBar.showDialog();

        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getStarLineHistory(memberId,StarLineMarketActivity.str_markettype,dateFromString,dateToString);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    progressBar.hideDiaolg();
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        list = response.body().getStarLineMarketModels();
                        if (list.size() !=0) {
                            llm = new LinearLayoutManager(getApplicationContext());
                            recyclerView.setLayoutManager(llm);
                            adapter = new StarLineTransectionHistoryAdapter(list, getApplicationContext());
                            recyclerView.setAdapter(adapter);
                            adapter.notifyDataSetChanged();
                            noListText.setVisibility(View.GONE);
                        }else {
                            noListText.setVisibility(View.VISIBLE);
                        }
                    } else {
                        Toast.makeText(StarLineTransectionHistoryAcitvity.this, "No Any Transaction", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(StarLineTransectionHistoryAcitvity.this, "Network Connection Failure", Toast.LENGTH_SHORT).show();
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
        mainViewModel.getwalletbalance().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                if(s!=null)
                {

                    wallet_balanceToolbar.setText("\u20B9"+s);
                }
            }
        });
        mainViewModel.getAdminDetailsall().observe(this, new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels1) {
                if (adminDetaisModels1 != null) {
                    if (adminDetaisModels1.size() > 0)
                    {
                        if(str_markettype.equalsIgnoreCase("starline_market"))
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename()+" Bid History");
                        else if(str_markettype.equalsIgnoreCase("starline_market_one"))
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename2()+" Bid History");
                        else if(str_markettype.equalsIgnoreCase("starline_market_two"))
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename3()+" Bid History");

                    }
                }
            }
        });
    }
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.dateFrom) {
            final Calendar calendar = Calendar.getInstance();
            year = calendar.get(Calendar.YEAR);
            month = calendar.get(Calendar.MONTH);
            dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
            DatePickerDialog datePickerDialog = new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                    // Add 1 to month since Calendar.MONTH is 0-based
                    int actualMonth = month + 1;
                    int actualDay = dayOfMonth;
                    
                    // Format month and day with leading zeros if needed
                    String monthStr = (actualMonth < 10) ? "0" + actualMonth : String.valueOf(actualMonth);
                    String dayStr = (actualDay < 10) ? "0" + actualDay : String.valueOf(actualDay);

                    dateFrom.setText(year + "-" + monthStr + "-" + dayStr);
                }
            }, year, month, dayOfMonth);

            datePickerDialog.show();
        }
        else if (v.getId() == R.id.dateTo)
        {
            // Get Current Date
            final Calendar c = Calendar.getInstance();
            year = c.get(Calendar.YEAR);
            month = c.get(Calendar.MONTH);
            dayOfMonth = c.get(Calendar.DAY_OF_MONTH);
            DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                    new DatePickerDialog.OnDateSetListener() {
                        @Override
                        public void onDateSet(DatePicker view, int year, int month, int dayOfMonth)
                        {
                            // Add 1 to month since Calendar.MONTH is 0-based
                            int actualMonth = month + 1;
                            int actualDay = dayOfMonth;
                            
                            // Format month and day with leading zeros if needed
                            String monthStr = (actualMonth < 10) ? "0" + actualMonth : String.valueOf(actualMonth);
                            String dayStr = (actualDay < 10) ? "0" + actualDay : String.valueOf(actualDay);

                            dateTo.setText(year + "-" + monthStr + "-" + dayStr);
                        }
                    }, year, month, dayOfMonth);
            datePickerDialog.show();
        }
        else if(v.getId() == R.id.showBidHistoryBtn)
        {
            getHistoryStarLine();
        }

    }

    /**
     * Enable screenshot restriction for bid history security
     */
    private void enableScreenshotRestriction() {
        getWindow().setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        );
    }

    /**
     * Disable screenshot restriction when activity is destroyed
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();
        disableScreenshotRestriction();
    }

    /**
     * Disable screenshot restriction
     */
    private void disableScreenshotRestriction() {
        getWindow().clearFlags(
            WindowManager.LayoutParams.FLAG_SECURE
        );
    }

}

