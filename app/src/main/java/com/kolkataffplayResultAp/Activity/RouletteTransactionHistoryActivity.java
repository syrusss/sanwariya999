package com.kolkataffplayResultAp.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.kolkataffplayResultAp.AdapterClasses.RouletteTransactionHistoryAdapter;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.ProfileDetailsModal;
import com.kolkataffplayResultAp.Models.RouletteTransactionHistoryModel;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;

import com.kolkataffplayResultAp.RoomDatabase.ProfileDetailListTable;
import com.kolkataffplayResultAp.RoomDatabase.RoomViewModel;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import com.kolkataffplayResultAp.R;
public class RouletteTransactionHistoryActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    List<RouletteTransactionHistoryModel> list = new ArrayList<>();
    LinearLayoutManager llm;
    RouletteTransactionHistoryAdapter adapter;
    String memberId;
    public static TextView wallet_balanceToolbar;
    TextView toolbarTitle;

    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
     TextView noListTextRulette;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_roulette_transaction_history);
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails",MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId","");
        init();
        mutablelivedata();

    }
    private void init(){
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        noListTextRulette = findViewById(R.id.noListTextRulette);

        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(getString(R.string.wheel_his));


        recyclerView = findViewById(R.id.roulette_transection_history_recyclerView);
        getHistoryRouletteGame();
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
    private void getHistoryRouletteGame(){
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getRouletteHistory(memberId);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()){
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success"))
                    {
                        list = response.body().getRouletteTransactionHistoryModels();
                        if (list.size()!=0) {
                            llm = new LinearLayoutManager(getApplicationContext());
                            recyclerView.setLayoutManager(llm);
                            adapter = new RouletteTransactionHistoryAdapter(list, getApplicationContext());
                            recyclerView.setAdapter(adapter);
                            adapter.notifyDataSetChanged();
                            noListTextRulette.setVisibility(View.GONE);
                        }
                        else {
                            noListTextRulette.setVisibility(View.VISIBLE);
                        }
                    }
                    else {
                        Toast.makeText(RouletteTransactionHistoryActivity.this, "No Any Transaction", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(RouletteTransactionHistoryActivity.this, "Network Connection Failure", Toast.LENGTH_SHORT).show();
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
    }


}
