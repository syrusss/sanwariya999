package com.kolkataffplayResultAp.Activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.ProfileDetailsModal;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;

import com.kolkataffplayResultAp.RoomDatabase.ProfileDetailListTable;
import com.kolkataffplayResultAp.RoomDatabase.RoomViewModel;
import com.kolkataffplayResultAp.Utility.GameNumberList;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import com.kolkataffplayResultAp.R;
public class BettingRouletteActivity extends AppCompatActivity implements View.OnClickListener{

    TextView timerRoulette,roulletNumberTextView;
    TextView rouletteBatBtn;
    EditText roulettePointEdt;
    String number;
    String bat_open_time,bat_close_time;
    Dialog dialog;
    ArrayAdapter<String> adapter;
    Context context;
    String memberId;

    CardView successRouletteBat;
    Button done;
    LinearLayout parentRouletteLayout;

    String numberString,pointString,gameid;
    String status;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    public  TextView wallet_balanceToolbar;
    TextView toolbarTitle;

    ProgressBar progressBar;

    String gameName="Roulette Game";
    long duration=0;
    CountDownTimer countDownTimer;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_betting_roulette);
        Intent intent = getIntent();
        bat_open_time = intent.getStringExtra("batOpenTime");
        bat_close_time = intent.getStringExtra("batCloseTime");
        duration= Long.parseLong(intent.getStringExtra("duration"));
        gameid = intent.getStringExtra("gamdid");
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails",MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId","");
        init();
        mutablelivedata();
        singleDigite();
    }

    private void init(){
        progressBar = new ProgressBar(this);
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        timerRoulette = findViewById(R.id.timerRoulette);
        roulletNumberTextView = findViewById(R.id.roulletNumber);
        rouletteBatBtn = findViewById(R.id.rouletteBatBtn);
        roulettePointEdt = findViewById(R.id.roulettePointEdt);
        parentRouletteLayout = findViewById(R.id.parentRouletteLayout);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setNavigationIcon(R.drawable.ic_baseline_arrow_back_24);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);
        toolbarTitle.setText(gameName);

        successRouletteBat = findViewById(R.id.successRouletteBat);
        done = findViewById(R.id.succesBtnRoulette);

        rouletteBatBtn.setOnClickListener(this);
        done.setOnClickListener(this);

        //get all the string  of the betting  roullet in betting

        context =this;
        if (countDownTimer == null)
        {
            countDownTimer = new CountDownTimer(TimeUnit.HOURS.MINUTES.toMillis(duration), 1000)
            {
                @Override
                public void onTick(long millisUntilFinished)
                {
                    String sDuration = String.format(Locale.ENGLISH,"%02d : %02d : %02d",
                            TimeUnit.MILLISECONDS.toHours(millisUntilFinished)/60,
                            TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished) % TimeUnit.HOURS.toMinutes(1),
                            TimeUnit.HOURS.MINUTES.MILLISECONDS.toSeconds(millisUntilFinished) -
                                    TimeUnit.HOURS.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished)) ) ;
                    timerRoulette.setText(sDuration);
                }

                @Override
                public void onFinish() {
                    timerRoulette.setText("");
                }

            }.start();
        }
    }

    @Override
    public void onClick(View v)
    {
        if (v.getId() == R.id.rouletteBatBtn)
        {
            rauletteValidation();
        }
        else if(v.getId() == R.id.succesBtnRoulette)
        {
            successRouletteBat.setVisibility(View.GONE);
            finish();
        }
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




    private void setValueToSpinner() {
        final List<String> tempList = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            if (GameNumberList.getGameNumberList().get(i).getNumber().isEmpty()) {
                break;
            }
            tempList.add(GameNumberList.getGameNumberList().get(i).getNumber());
        }
        roulletNumberTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog = new Dialog(context
                );
                dialog.setContentView(R.layout.searcable_spinner_row);
                dialog.getWindow().setLayout(1000, 1300);
                dialog.show();
                EditText editText = dialog.findViewById(R.id.editSearch);
                ListView listView = dialog.findViewById(R.id.searchList);
                adapter = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, tempList);
                listView.setAdapter(adapter);
                editText.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                        adapter.getFilter().filter(s);
                    }

                    @Override
                    public void afterTextChanged(Editable s) {

                    }
                });
                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                        number = adapter.getItem(position);
                        roulletNumberTextView.setText(number);
                        dialog.dismiss();
                    }
                });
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
                        setValueToSpinner();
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

    private void setBatRoulette()
    {
        numberString = roulletNumberTextView.getText().toString().trim();
        pointString = roulettePointEdt.getText().toString().trim();
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.setBatRoulette(memberId,numberString,pointString,bat_open_time,bat_close_time,gameid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response)
            {
                if (response.isSuccessful()){
                    progressBar.hideDiaolg();
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success"))
                    {
                        successRouletteBat.setVisibility(View.VISIBLE);
                        parentRouletteLayout.setVisibility(View.GONE);
                        mutablelivedata();
                        Toast.makeText(BettingRouletteActivity.this, "Bet successfully ", Toast.LENGTH_SHORT).show();
                    }
                    else if (status.equalsIgnoreCase("LowWalletBalence")){
                        Toast.makeText(BettingRouletteActivity.this, "Insufficient Fund In Wallet", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        Toast.makeText(BettingRouletteActivity.this, "Network error", Toast.LENGTH_SHORT).show();
                    }
                }
            }
            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(BettingRouletteActivity.this, "Network Connectino Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
            }
        });
    }


    public void rauletteValidation() {
        int currentAmount = Integer.parseInt(HomePageActivity.wallet_amt);
        pointString = roulettePointEdt.getText().toString().trim();
        numberString = roulletNumberTextView.getText().toString().trim();
        if (pointString.isEmpty()) {
            roulettePointEdt.setError("Please enter amount");
        } else if (Integer.parseInt(pointString) <= 0) {
            Toast.makeText(BettingRouletteActivity.this, "Please Enter Valid Amount", Toast.LENGTH_SHORT).show();
        } else if (numberString.isEmpty()) {
            Toast.makeText(BettingRouletteActivity.this, "Please select number for betting", Toast.LENGTH_SHORT).show();
        } else {
            if (Integer.parseInt(pointString) <= currentAmount) {
                setBatRoulette();
            } else {
                Toast.makeText(BettingRouletteActivity.this, "Insufficient Amount Wallet", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
