package com.sanwariya999.Activity;

import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.sanwariya999.AdapterClasses.TransectionHistoryAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.TransectionHistoryModel;
import com.sanwariya999.R;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class GaliDeshawarWinningHistoryActivity extends AppCompatActivity  implements View.OnClickListener {
    RelativeLayout wallet;
    Toolbar toolbar;
    TextView dateFrom, dateTo;
    TextView txt;
    View view;
    int year, month, dayOfMonth;
    AppCompatButton showBidHistoryBtn;
    String memberId;

    RecyclerView recyclerView;
    LinearLayoutManager llm;
    List<TransectionHistoryModel> list = new ArrayList<>();
    TransectionHistoryModel model;
    String dateToString="";
    String dateFromString="";
    String status;
    TransectionHistoryAdapter adapter;
    ProgressBar progressBar;
    String getCurrentDate;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gali_deshawar_winning_history);
        init();
    }


    public void finds() {
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(getString(R.string.gali_winning));
        wallet = toolbar.findViewById(R.id.wallet);
        wallet.setVisibility(View.GONE);

    }


    private void init()
    {
        finds();
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        progressBar = new ProgressBar(this);
        dateFrom = findViewById(R.id.dateFrom);
        dateTo = findViewById(R.id.dateTo);
        showBidHistoryBtn = findViewById(R.id.showBidHistoryBtn);
        recyclerView = findViewById(R.id.bidHistoryRecycler);
        txt = findViewById(R.id.txt);
        showBidHistoryBtn.setOnClickListener(this);
        dateFrom.setOnClickListener(this);
        dateTo.setOnClickListener(this);

        SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
        getCurrentDate = sdf.format(new Date());
        dateTo.setText(getCurrentDate);
        dateFrom.setText(getCurrentDate);
    }

    private String formatSelectedDate(int year, int monthZeroBased, int dayOfMonth) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(year, monthZeroBased, dayOfMonth);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return sdf.format(calendar.getTime());
    }

    private void getListWinningHistory()
    {
        dateToString = dateTo.getText().toString().trim();
        dateFromString = dateFrom.getText().toString().trim();
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getDelhiWinningHistory(memberId,dateFromString,dateToString);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()){
                    progressBar.hideDiaolg();
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")){
                        list = response.body().getTransectionHistoryList();
                        llm = new LinearLayoutManager(getApplicationContext());
                        recyclerView.setLayoutManager(llm);
                        adapter = new TransectionHistoryAdapter(getApplicationContext(),list);
                        recyclerView.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                        txt.setVisibility(View.GONE);
                    }
                    else {
                        txt.setText("No Any Transactions");
                        txt.setVisibility(View.VISIBLE);
//                        Toast.makeText(getContext(), "List Can't fetch", Toast.LENGTH_SHORT).show();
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
    public void onClick(View v)
    {
        if (v.getId() == R.id.dateFrom) {
            final Calendar calendar = Calendar.getInstance();
            year = calendar.get(Calendar.YEAR);
            month = calendar.get(Calendar.MONTH);
            dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
            DatePickerDialog datePickerDialog = new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                    dateFrom.setText(formatSelectedDate(year, month, dayOfMonth));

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
                            dateTo.setText(formatSelectedDate(year, month, dayOfMonth));
                        }
                    }, year, month, dayOfMonth);
            datePickerDialog.show();
        }
        else if(v.getId() == R.id.showBidHistoryBtn)
        {
            getListWinningHistory();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

}


