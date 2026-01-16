package com.sanwariya999.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.sanwariya999.AdapterClasses.MyAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.Models.TabGameList;
import com.sanwariya999.Mvvm.DataViewModel;

import com.sanwariya999.RoomDatabase.ProfileDetailListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;
import com.sanwariya999.Utility.GameNumberList;
import com.sanwariya999.R;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GameCategoriesActivity extends AppCompatActivity implements View.OnClickListener, Serializable {
    Toolbar toolbar;
    RelativeLayout wallet;
    ImageView imgSingleDigit;
    String marketId = "", marketName = "", marketStatus = "";
    List<TabGameList> list = new ArrayList<>();
    TabLayout tabLayout;
    ViewPager viewPager;
    public TextView wallet_balanceToolbar;
    public TextView toolbarTitle;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    public  static  List<String> countingList = new ArrayList<>();
    ProgressBar progressBar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_categories);
        Intent intent = getIntent();
        progressBar = new ProgressBar(this);
        marketName = intent.getStringExtra("marketName");
        marketId = intent.getStringExtra("marketId");
        marketStatus = intent.getStringExtra("marketStatus");
        
        System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: Market Data - ID: " + marketId + ", Name: " + marketName + ", Status: " + marketStatus);
        
        getListTab();
        init();
        mutablelivedata();

        singleDigite();
    }


    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }


    @Override
    public void onClick(View v)
    {

    }

    private void init()
    {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);
        toolbarTitle.setText(marketName);
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        toolbarTitle.setText(marketName);
        setSupportActionBar(toolbar);
        wallet= toolbar.findViewById(R.id.wallet);
        wallet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(GameCategoriesActivity.this,WalletPageActivity.class));
            }
        });
        tabLayout = (TabLayout) findViewById(R.id.tabLayout);
        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);
        viewPager = (ViewPager) findViewById(R.id.viewPager);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        countingList.clear();
        for (int i=0;i<100;i++){
            if (i<10){
                countingList.add("0"+String.valueOf(i));
                continue;
            }
            countingList.add(String.valueOf(i));

        }

    }


    public void getListTab() {

        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getTabGameList(marketId, marketName);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                progressBar.hideDiaolg();
                if (response.isSuccessful()) {
                    String status = response.body().getStatus();
                    System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: API Response Status - " + status);
                    if (status.equalsIgnoreCase("success")) {
                        // Always use standard single 'GAME' tab regardless of API response
                        list = getStandardGames();
                        System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: Forcing standard single 'GAME' tab for all markets");

                        if (list != null && list.size() > 0) {
                            System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: Creating adapter with " + list.size() + " tabs");
                            final MyAdapter adapter = new MyAdapter(getApplicationContext(), getSupportFragmentManager(), list.size(),list,marketId,marketName,marketStatus);
                            viewPager.setAdapter(adapter);
                            tabLayout.setupWithViewPager(viewPager);
                            System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: Adapter set successfully");
                        } else {
                            System.out.println("ÃƒÂ¢Ã‚ÂÃ…â€™ GameCategoriesActivity: Tab list is null or empty - Using standard games");
                            
                            // Use standard games when API returns empty list
                            list = getStandardGames();
                            
                            if (list != null && list.size() > 0) {
                                System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: Using standard games for empty response - " + list.size() + " tabs");
                                final MyAdapter adapter = new MyAdapter(getApplicationContext(), getSupportFragmentManager(), list.size(), list, marketId, marketName, marketStatus);
                                viewPager.setAdapter(adapter);
                                tabLayout.setupWithViewPager(viewPager);
                                System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: Standard games adapter set successfully");
                            } else {
                                System.out.println("ÃƒÂ¢Ã‚ÂÃ…â€™ GameCategoriesActivity: Failed to create standard games for empty response");
                                Toast.makeText(GameCategoriesActivity.this, "Failed to load standard games", Toast.LENGTH_LONG).show();
                            }
                        }
                    } else {
                        System.out.println("ÃƒÂ¢Ã‚ÂÃ…â€™ GameCategoriesActivity: API returned failure status - Using standard games for all markets");
                        
                        // Use standard games for all markets instead of showing "no games"
                        list = getStandardGames();
                        
                        if (list != null && list.size() > 0) {
                            System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: Using standard games - " + list.size() + " tabs");
                            final MyAdapter adapter = new MyAdapter(getApplicationContext(), getSupportFragmentManager(), list.size(), list, marketId, marketName, marketStatus);
                            viewPager.setAdapter(adapter);
                            tabLayout.setupWithViewPager(viewPager);
                            System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: Standard games adapter set successfully");
                        } else {
                            System.out.println("ÃƒÂ¢Ã‚ÂÃ…â€™ GameCategoriesActivity: Failed to create standard games");
                            Toast.makeText(GameCategoriesActivity.this, "Failed to load standard games", Toast.LENGTH_LONG).show();
                        }
                    }
                } else {
                    System.out.println("ÃƒÂ¢Ã‚ÂÃ…â€™ GameCategoriesActivity: API response not successful - " + response.code());
                    Toast.makeText(GameCategoriesActivity.this, "Server error: " + response.code(), Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                progressBar.hideDiaolg();
                System.out.println("ÃƒÂ¢Ã‚ÂÃ…â€™ GameCategoriesActivity: Network failure - Using standard games");
                
                // Use standard games when network fails
                list = getStandardGames();
                
                if (list != null && list.size() > 0) {
                    System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: Using standard games for network failure - " + list.size() + " tabs");
                    final MyAdapter adapter = new MyAdapter(getApplicationContext(), getSupportFragmentManager(), list.size(), list, marketId, marketName, marketStatus);
                    viewPager.setAdapter(adapter);
                    tabLayout.setupWithViewPager(viewPager);
                    System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: Standard games adapter set successfully for network failure");
                } else {
                    System.out.println("ÃƒÂ¢Ã‚ÂÃ…â€™ GameCategoriesActivity: Failed to create standard games for network failure");
                    Toast.makeText(GameCategoriesActivity.this, "Network Connection Failure", Toast.LENGTH_SHORT).show();
                }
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

    public void setArguments(Bundle args) {
    }

    /**
     * Provides standard games for all markets when API fails or returns no games
     * Single fallback tab labelled 'GAME' to mirror working markets
     */
    private List<TabGameList> getStandardGames() {
        List<TabGameList> standardGames = new ArrayList<>();
        TabGameList gameTab = new TabGameList();
        gameTab.setMarket_game_id("1");
        gameTab.setTab_game_name("GAME");
        standardGames.add(gameTab);
        System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â GameCategoriesActivity: Created standard fallback with single 'GAME' tab");
        return standardGames;
    }

    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.profileDetails().observe(this, new Observer<List<ProfileDetailsModal>>() {
            @Override
            public void onChanged(List<ProfileDetailsModal> profileDetailsModals) {
                if (profileDetailsModals != null)
                {
                    if (profileDetailsModals.size() > 0)
                    {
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


