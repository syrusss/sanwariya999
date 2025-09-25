package com.kolkataffplayResultAp.Activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.AdapterClasses.JantariAdapter;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.AdminDetaisModel;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.JantariViewmodel;
import com.kolkataffplayResultAp.Models.ProfileDetailsModal;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.RoomDatabase.ProfileDetailListTable;
import com.kolkataffplayResultAp.RoomDatabase.RoomViewModel;
import com.kolkataffplayResultAp.Utility.JsonDeserializer;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.kolkataffplayResultAp.Activity.HomePageActivity.wallet_amt;

public class DelhiMarketDetailActivity extends AppCompatActivity implements View.OnClickListener, TextWatcher{
    View view;
    RecyclerView countingRecycler;
    GridLayoutManager gridLayoutManager;
    JantariAdapter adapter;
    int totalamount = 0;
    public static List<JantariViewmodel> jantariViewmodels = new ArrayList<>();
    TextView btn_continitue;
    TextView jan_total_amt;
    JsonArray jsonArray;
    EditText txtlottryamount;
    JsonObject jsonObject = new JsonObject();
    ProgressBar progressBar;
    int previousvalue;
    String game_name = "Jodi Bet";
    CardView crad_view;
    Button success_btn;
    //    InternetStateChecker checker;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
 RelativeLayout layoutDeliList;
    TextWatcher textWatcher;
    List<String> countingList = new ArrayList<>();
    String memberId;
    String marketId = "", gameId = "", marketName = "", marketStatus = "";

    TextView toolbarTitle;
    RelativeLayout wallet;
    public  TextView wallet_balanceToolbar;
    int minimumbettingamount=0;
    String bettingstatus="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delhi_market_detail);
        init();
    }

    public void init() {
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        progressBar = new ProgressBar(this);
        countingRecycler = findViewById(R.id.countingRecycler);
        btn_continitue = findViewById(R.id.btn_continitue);
        jan_total_amt = findViewById(R.id.jan_total_amt);
        layoutDeliList =findViewById(R.id.layoutDeliList);
        crad_view = findViewById(R.id.jantari_card_view_success);
        success_btn = findViewById(R.id.sucess_jantari_game_btn);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationIcon(R.drawable.ic_baseline_arrow_back_24);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);

        toolbarTitle.setText("Game");
//        wallet = toolbar.findViewById(R.id.wallet);
//        wallet.setVisibility(View.GONE);

        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", Context.MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        Intent intent = getIntent();
        marketId = intent.getStringExtra("marketId");
        marketName = intent.getStringExtra("marketName");
        marketId = intent.getStringExtra("marketId");
        marketStatus = intent.getStringExtra("marketStatus");
        textWatcher = this;
        btn_continitue.setOnClickListener(this);
        mutablelivedata();

        setlist();
        gridLayoutManager = new GridLayoutManager(getApplicationContext(), 5);
        countingRecycler.setLayoutManager(gridLayoutManager);
        adapter = new JantariAdapter(getApplicationContext(), countingList, textWatcher);
        countingRecycler.setAdapter(adapter);
    }
    public void setlist()
    {
        countingList.clear();
        for (int i=0;i<100;i++){
            if (i<10){
                countingList.add("0"+String.valueOf(i));
                continue;
            }
            countingList.add(String.valueOf(i));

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
                        wallet_amt = profileDetailListTable.getProfileDetailsModals().get(0).getMember_wallet_balance();
                        bettingstatus = profileDetailListTable.getProfileDetailsModals().get(0).getMember_bettingstatus();

                        HomePageActivity.wallet_amt = wallet_amt;
                        try {
                            HomePageActivity.wallet_balanceToolbar.setText(wallet_amt);
                        }
                        catch (Exception e)
                        {

                        }

                    }
                }
            }
        });

        mainViewModel.fetchadmindetailmodel().observe(this, new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels) {

                if(adminDetaisModels!=null)
                {
                    if(adminDetaisModels.size()>0)
                    {
                        try {
                            minimumbettingamount=Integer.parseInt(adminDetaisModels.get(0).getMin_betting_rate());
                        }
                        catch (Exception e)
                        {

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





    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        if (!s.toString().isEmpty()) {
            previousvalue = Integer.parseInt(s.toString());
        } else {
            previousvalue = 0;
        }
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        String string = s.toString();
        if (string.isEmpty())
            string = "0";
        totalamount = totalamount - previousvalue + Integer.parseInt(string);
        jan_total_amt.setText(String.valueOf(totalamount));

    }

    @Override
    public void afterTextChanged(Editable s) {
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_continitue) {
            if (marketStatus.equalsIgnoreCase("Close")) {
                Toast.makeText(getApplicationContext(), "Betting has been close on today", Toast.LENGTH_SHORT).show();
            }
            else if (!bettingstatus.equalsIgnoreCase("Active"))
            {
                Toast.makeText(getApplicationContext(),"You Betting has been deactivated.Please Contact Admin to reactivate your Betting",Toast.LENGTH_LONG).show();
            }
            else {
                jantaribet();
            }
        }
    }

    public void getLotties() {
        jsonArray = new JsonArray();
        for (int i = 0; i < jantariViewmodels.size(); i++) {
            JsonObject jsonObject = new JsonObject();
            TextView txtlottries = jantariViewmodels.get(i).getViewtext().findViewById(R.id.listCounting);
            txtlottryamount = jantariViewmodels.get(i).getViewetxt().findViewById(R.id.jan_enumber);
            if (!txtlottryamount.getText().toString().isEmpty()) {
                jsonObject.addProperty("LottryNumber", txtlottries.getText().toString());
                jsonObject.addProperty("Lottryamount", txtlottryamount.getText().toString());
                jsonArray.add(jsonObject);
            }
        }
        jsonObject.add("Lottries", jsonArray);
        jsonObject.addProperty("Memberid", memberId);
        jsonObject.addProperty("MarketId", marketId);
        jsonObject.addProperty("GameId", gameId);
        jsonObject.addProperty("status", "Active");
        jsonObject.addProperty("MarketName", marketName);
        jsonObject.addProperty("GameName", game_name);
        jsonObject.addProperty("totalLotteriesAmount", totalamount);
        String mainJsonString = JsonDeserializer.serializeJson(jsonObject);
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.setJantariBettingDetails(mainJsonString);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                // Always hide loader
                progressBar.hideDiaolg();
                if (response.isSuccessful() && response.body() != null) {
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        mutablelivedata();
                        Toast.makeText(getApplicationContext(), "Success", Toast.LENGTH_SHORT).show();
                        crad_view.setVisibility(View.VISIBLE);
                        layoutDeliList.setVisibility(View.GONE);
                        success_btn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                crad_view.setVisibility(View.GONE);
                                finish();
                            }
                        });

                    } else if (status.equalsIgnoreCase("closed") | status.equalsIgnoreCase("closed")) {
                        Toast.makeText(getApplicationContext(), "Market is closed on today", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(getApplicationContext(), "Something went wrong. Please try again.", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    // Non-2xx HTTP -> avoid endless loading and inform user
                    Toast.makeText(getApplicationContext(), "Server error. Please try again later.", Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getApplicationContext(), "Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
            }
        });
    }

    public void jantaribet() {
        Double amount= Double.parseDouble(txtlottryamount.getText().toString());
        int current_amount = Integer.parseInt(HomePageActivity.wallet_amt);
        if (totalamount != 0) {
            if (totalamount <= current_amount)  //check user enter current amount
            {
                if(amount<minimumbettingamount)
                {
                    Toast.makeText(getApplicationContext(), "Minimum betting amount is "+String.valueOf(minimumbettingamount), Toast.LENGTH_SHORT).show();
                }
                else {
                    getLotties();
                }

            } else {
                Toast.makeText(getApplicationContext(), "Insufficient Fund on Wallet", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(getApplicationContext(), "please Enter Amount", Toast.LENGTH_SHORT).show();
        }
    }
}
