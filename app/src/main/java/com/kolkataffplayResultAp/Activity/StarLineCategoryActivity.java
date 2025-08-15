package com.kolkataffplayResultAp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.AdminDetaisModel;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.GameListModel;
import com.kolkataffplayResultAp.Models.ProfileDetailsModal;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.RoomDatabase.ProfileDetailListTable;
import com.kolkataffplayResultAp.RoomDatabase.RoomViewModel;
import com.kolkataffplayResultAp.Utility.GameNumberList;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class StarLineCategoryActivity extends AppCompatActivity implements View.OnClickListener {
    String bettingTimeStarLine, bettingStatusStartLine,MarketId;
    ImageView imgSingleDigit, imgSinglePanna, imgDoublePanna, imgTriplePanna;
    List<GameListModel> list;
    String status="starLineMarket";
    ProgressBar progressBar;

    public static TextView wallet_balanceToolbar;
    TextView toolbarTitle,starlinemarket;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    String str_markettype;
    Toolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_star_line_category);
        Intent intent = getIntent();
        bettingTimeStarLine = intent.getStringExtra("bettingTimeStarLine");
        bettingStatusStartLine = intent.getStringExtra("statusStarLine");
        init();
        mutablelivedata();

        singleDigite();
//        loadImage();
    }

    public void init() {
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("Star Line Game");
        MarketId = getIntent().getStringExtra("MarketId");
        str_markettype= getIntent().getStringExtra("MarketType");
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        //find all id
        progressBar = new ProgressBar(this);
        imgSingleDigit = findViewById(R.id.imgstarLineSingelDigite);
        imgSinglePanna = findViewById(R.id.imgstarLineSinglePana);
        imgDoublePanna = findViewById(R.id.imgstarLineDoublePana);
        imgTriplePanna = findViewById(R.id.imgstarLineTriplePana);
        find();
    }

    public void find() {
        //apply onClick Listener
        imgSingleDigit.setOnClickListener(this);
        imgSinglePanna.setOnClickListener(this);
        imgDoublePanna.setOnClickListener(this);
        imgTriplePanna.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.imgstarLineSingelDigite) {
            Intent intent = new Intent(this, ReplaceActivity.class);
            intent.putExtra("typeId", "3");
            intent.putExtra("status", status);
            intent.putExtra("bettingTimeStarLine", bettingTimeStarLine);
            intent.putExtra("marketId",MarketId);
            intent.putExtra("gameId","1");
            intent.putExtra("gameChoiceId","1");
            intent.putExtra("marketName","Null");
            intent.putExtra("marketStatus","Null");
            startActivity(intent);
        } else if (view.getId() == R.id.imgstarLineSinglePana) {
            Intent intent1 = new Intent(this, ReplaceActivity.class);
            intent1.putExtra("typeId", "5");
            intent1.putExtra("status", status);
            intent1.putExtra("bettingTimeStarLine", bettingTimeStarLine);
            intent1.putExtra("marketId",MarketId);
            intent1.putExtra("gameId","3");
            intent1.putExtra("gameChoiceId","3");
            intent1.putExtra("marketName","Null");
            intent1.putExtra("marketStatus","Null");
            startActivity(intent1);
        } else if (view.getId() == R.id.imgstarLineDoublePana) {
            Intent intent12 = new Intent(this, ReplaceActivity.class);
            intent12.putExtra("typeId", "6");
            intent12.putExtra("status", status);
            intent12.putExtra("bettingTimeStarLine", bettingTimeStarLine);
            intent12.putExtra("marketId",MarketId);
            intent12.putExtra("gameId","4");
            intent12.putExtra("gameChoiceId","4");
            intent12.putExtra("marketName","Null");
            intent12.putExtra("marketStatus","Null");
            startActivity(intent12);
        } else if (view.getId() == R.id.imgstarLineTriplePana) {
            Intent intent3 = new Intent(this, ReplaceActivity.class);
            intent3.putExtra("typeId", "7");
            intent3.putExtra("status", status);
            intent3.putExtra("bettingTimeStarLine", bettingTimeStarLine);
            intent3.putExtra("marketId",MarketId);
            intent3.putExtra("gameId","5");
            intent3.putExtra("gameChoiceId","5");
            intent3.putExtra("marketName","Null");
            intent3.putExtra("marketStatus","Null");
            startActivity(intent3);
        }
    }

    public void loadImage() {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getGameDetails();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    progressBar.hideDiaolg();
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        list = response.body().getGameList();
                        Glide.with(getApplicationContext()).load(AppConfig.BASE_URL + list.get(0).getGameIcon()).into(imgSingleDigit);
                        Glide.with(getApplicationContext()).load(AppConfig.BASE_URL + list.get(2).getGameIcon()).into(imgSinglePanna);
                        Glide.with(getApplicationContext()).load(AppConfig.BASE_URL + list.get(3).getGameIcon()).into(imgDoublePanna);
                        Glide.with(getApplicationContext()).load(AppConfig.BASE_URL + list.get(4).getGameIcon()).into(imgTriplePanna);
                    } else {
                        Toast.makeText(getApplicationContext(), "Game Not Avialable", Toast.LENGTH_SHORT).show();
                    }
                }

            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getApplicationContext(), "Netwrok Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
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
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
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
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename()+" Games");
                        else if(str_markettype.equalsIgnoreCase("starline_market_one"))
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename2()+" Games");
                        else if(str_markettype.equalsIgnoreCase("starline_market_two"))
                            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(adminDetaisModels1.get(0).getGamename3()+" Games");

                    }
                }
            }
        });
    }

}
