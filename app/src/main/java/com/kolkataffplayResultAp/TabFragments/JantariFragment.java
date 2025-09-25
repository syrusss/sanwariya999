package com.kolkataffplayResultAp.TabFragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.kolkataffplayResultAp.Activity.GameCategoriesActivity;
import com.kolkataffplayResultAp.Activity.HomePageActivity;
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

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class JantariFragment extends Fragment implements View.OnClickListener, TextWatcher {
    View view;
    RecyclerView countingRecycler;
    GridLayoutManager gridLayoutManager;
    List<String> countingList = new ArrayList<>();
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
    String game_name = "Jodi Bat";
    CardView crad_view;
    AppCompatButton success_btn;
    //    InternetStateChecker checker;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    RelativeLayout layoytParent;
    TextWatcher textWatcher;
    int minimumbettingamount=0,maximumbettingamount=0;
    String memberId;
    String marketId = "", gameId = "", marketName = "", marketStatus = "";
    String bettingstatus="";
    public JantariFragment(String marketId, String gameId, String marketName, String marketStatus) {
        this.marketId = marketId;
        this.gameId = gameId;
        this.marketName = marketName;
        this.marketStatus = marketStatus;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_jantari, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", Context.MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        Intent intent = getActivity().getIntent();
        marketId = intent.getStringExtra("marketId");
        textWatcher = this;
        init();
        btn_continitue.setOnClickListener(this);
        mutablelivedata();
        roomdatabase();
        gridLayoutManager = new GridLayoutManager(getContext(), 5);
        countingRecycler.setLayoutManager(gridLayoutManager);
        adapter = new JantariAdapter(getContext(), GameCategoriesActivity.countingList, textWatcher);
        countingRecycler.setAdapter(adapter);
        return view;
    }

    public void init() {
        noteViewModel = new ViewModelProvider(getActivity()).get(RoomViewModel.class);
        progressBar = new ProgressBar(getActivity());
        countingRecycler = view.findViewById(R.id.countingRecycler);
        btn_continitue = view.findViewById(R.id.btn_continitue);
        jan_total_amt = view.findViewById(R.id.jan_total_amt);
        layoytParent= view.findViewById(R.id.layoytParent);
        crad_view = view.findViewById(R.id.jantari_card_view_success);
        success_btn = view.findViewById(R.id.sucess_jantari_game_btn);
    }


    public void mutablelivedata() {
        mainViewModel = new ViewModelProvider(getActivity()).get(DataViewModel.class);
        mainViewModel.profileDetails().observe(getActivity(), new Observer<List<ProfileDetailsModal>>() {
            @Override
            public void onChanged(List<ProfileDetailsModal> profileDetailsModals) {
                if (profileDetailsModals != null) {
                    if (profileDetailsModals.size() > 0) {
                        ProfileDetailListTable profileDetailListTable = new ProfileDetailListTable(profileDetailsModals);
                        bettingstatus = profileDetailListTable.getProfileDetailsModals().get(0).getMember_bettingstatus();
                        noteViewModel.InsertProfileDetailList(profileDetailListTable);
                    }
                }
            }
        });

        mainViewModel.fetchadmindetailmodel().observe(getActivity(), new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels) {

                if(adminDetaisModels!=null)
                {
                    if(adminDetaisModels.size()>0)
                    {
                        try {
                            minimumbettingamount=Integer.parseInt(adminDetaisModels.get(0).getMin_betting_rate());
                            maximumbettingamount=Integer.parseInt(adminDetaisModels.get(0).getMaximum_bid_amount());
                        }
                        catch (Exception e)
                        {

                        }
                    }
                }

            }
        });
    }

    public void roomdatabase() {
        noteViewModel.getprofiledetailslist().observe(getActivity(), new Observer<List<ProfileDetailListTable>>() {
            @Override
            public void onChanged(List<ProfileDetailListTable> profileDetailListTables) {
                if (profileDetailListTables != null) {
                    if (profileDetailListTables.size() > 0) {
                        HomePageActivity.wallet_amt = profileDetailListTables.get(0).getProfileDetailsModals().get(0).getMember_wallet_balance();
                    }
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
            if (marketStatus.equalsIgnoreCase("Close"))
            {
                Toast.makeText(getContext(), "Betting has been close on today", Toast.LENGTH_SHORT).show();
            }
            else if (!bettingstatus.equalsIgnoreCase("Active"))
            {
                Toast.makeText(getActivity(),"You Betting has been deactivated.Please Contact Admin to reactivate your Betting",Toast.LENGTH_LONG).show();
            }
            else
            {
                jantaribet();
            }
        }
    }

    public void getLotties() {
        jsonArray = new JsonArray();
        int amount,number = 0;
        boolean isminbetting=false;
        boolean ismaxbetting=false;
        for (int i = 0; i < jantariViewmodels.size(); i++)
        {
            JsonObject jsonObject = new JsonObject();
            TextView txtlottries = jantariViewmodels.get(i).getViewtext().findViewById(R.id.listCounting);
            txtlottryamount = jantariViewmodels.get(i).getViewetxt().findViewById(R.id.jan_enumber);
            if (!txtlottryamount.getText().toString().isEmpty()) {
                jsonObject.addProperty("LottryNumber", txtlottries.getText().toString());
                jsonObject.addProperty("Lottryamount", txtlottryamount.getText().toString());
                try {
                    amount = Integer.parseInt(txtlottryamount.getText().toString());
                    number = Integer.parseInt(txtlottries.getText().toString());
                    if (amount < minimumbettingamount) {
                        isminbetting = true;
                    }
                    else if (amount > maximumbettingamount)
                    {
                        ismaxbetting = true;
                    }
                }
                catch (Exception e)
                {

                }

                jsonArray.add(jsonObject);
            }
        }
        if(isminbetting)
        {
            Toast.makeText(getActivity(),"Enter Minimum Betting "+minimumbettingamount+" For Number "+number, Toast.LENGTH_LONG).show();
        }
        else if(ismaxbetting)
        {
            Toast.makeText(getContext(), "maximum betting amount is "+String.valueOf(maximumbettingamount), Toast.LENGTH_SHORT).show();
        }
        else {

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
                    // Always hide loader on any terminal response
                    progressBar.hideDiaolg();
                    if (response.isSuccessful() && response.body() != null) {
                        String status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            mutablelivedata();
                            Toast.makeText(getActivity(), "Success", Toast.LENGTH_SHORT).show();
                            crad_view.setVisibility(View.VISIBLE);
                            layoytParent.setVisibility(View.GONE);
                            success_btn.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    crad_view.setVisibility(View.GONE);
                                    getActivity().finish();
                                }
                            });

                        } else if (status.equalsIgnoreCase("closed") | status.equalsIgnoreCase("closed")) {
                            Toast.makeText(getActivity(), "Market is closed on today", Toast.LENGTH_SHORT).show();
                        } else {
                            // Unknown API status
                            Toast.makeText(getActivity(), "Something went wrong. Please try again.", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        // Non-2xx HTTP response (e.g., 500) -> show a friendly error
                        Toast.makeText(getActivity(), "Server error. Please try again later.", Toast.LENGTH_SHORT).show();
                    }

                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getActivity(), "Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                }
            });
        }
    }

    public void jantaribet() {
        int current_amount = Integer.parseInt(HomePageActivity.wallet_amt);
        if (totalamount != 0) {
            if (totalamount <= current_amount)  //check user enter current amount
            {
                getLotties();
            } else {
                Toast.makeText(getContext(), "Insufficient Fund on Wallet", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(getContext(), "please Enter Amount", Toast.LENGTH_SHORT).show();
        }
    }
}



