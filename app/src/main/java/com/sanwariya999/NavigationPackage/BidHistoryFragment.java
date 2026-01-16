package com.sanwariya999.NavigationPackage;

import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.sanwariya999.Activity.HomePageActivity;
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

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;
public class BidHistoryFragment extends Fragment implements View.OnClickListener {


    TextView dateFrom, dateTo;
    TextView txt;
    View view;
    int year, month, dayOfMonth;
    MaterialButton showBidHistoryBtn;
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
    LinearLayout layout;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_bid_history, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        init();
        
        // Enable screenshot restriction
        enableScreenshotRestriction();

        return view;
    }

    private void init() {
        HomePageActivity.isHomeFragment = false;
        progressBar = new ProgressBar(getActivity());
        dateFrom = view.findViewById(R.id.dateFrom);
        dateTo = view.findViewById(R.id.dateTo);
        showBidHistoryBtn = view.findViewById(R.id.showBidHistoryBtn);
        recyclerView = view.findViewById(R.id.bidHistoryRecycler);
        txt = view.findViewById(R.id.txt);
        showBidHistoryBtn.setOnClickListener(this);
        dateFrom.setOnClickListener(this);
        dateTo.setOnClickListener(this);
        layout = view.findViewById(R.id.layout);
        layout.setOnClickListener(this);
        SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
        getCurrentDate = sdf.format(new Date());
        dateTo.setText(getCurrentDate);
        dateFrom.setText(getCurrentDate);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.dateFrom) {
            final Calendar calendar = Calendar.getInstance();
            year = calendar.get(Calendar.YEAR);
            month = calendar.get(Calendar.MONTH);
            dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
            DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(), new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                    dateFrom.setText(year + "-" + (month + 1) + "-" + dayOfMonth);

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
            DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(),
                    new DatePickerDialog.OnDateSetListener() {
                        @Override
                        public void onDateSet(DatePicker view, int year, int month, int dayOfMonth)
                        {
                            dateTo.setText(year + "-" + (month + 1) + "-" + dayOfMonth);
                        }
                    }, year, month, dayOfMonth);
            datePickerDialog.show();
        }
        else if(v.getId() == R.id.showBidHistoryBtn)
        {
            getListBidHistory();
        }
        else if(v.getId() == R.id.layout)
        {

        }
    }

    private void getListBidHistory()
    {
        dateToString = dateTo.getText().toString().trim();
        dateFromString = dateFrom.getText().toString().trim();
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getTransectionHistory(memberId,dateFromString,dateToString);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()){
                    progressBar.hideDiaolg();
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")){
                        list = response.body().getTransectionHistoryList();
                        llm = new LinearLayoutManager(getContext());
                        recyclerView.setLayoutManager(llm);
                        adapter = new TransectionHistoryAdapter(getContext(),list);
                        recyclerView.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                        try {
                            txt.setVisibility(View.GONE);
                        }
                        catch (Exception e)
                        {

                        }

                    }
                    else {
                        txt.setText(getString(R.string.msg_no_any_transactions));
                        txt.setVisibility(View.VISIBLE);
//                        Toast.makeText(getContext(), "List Can't fetch", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
            }
        });
    }
    
    /**
     * Enable screenshot restriction for bid history security
     */
    private void enableScreenshotRestriction() {
        if (getActivity() != null) {
            getActivity().getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_SECURE,
                WindowManager.LayoutParams.FLAG_SECURE
            );
        }
    }
    
    /**
     * Disable screenshot restriction when fragment is destroyed
     */
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        disableScreenshotRestriction();
    }
    
    /**
     * Disable screenshot restriction
     */
    private void disableScreenshotRestriction() {
        if (getActivity() != null) {
            getActivity().getWindow().clearFlags(
                WindowManager.LayoutParams.FLAG_SECURE
            );
        }
    }

}

