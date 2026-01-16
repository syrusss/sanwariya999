package com.sanwariya999.TabFragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.AdapterClasses.OpenGameListAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.GameNumberModel;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.R;
import com.sanwariya999.RoomDatabase.ProfileDetailListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;
import com.sanwariya999.Utility.JsonDeserializer;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OpenGameFragment extends Fragment implements View.OnClickListener {

    View view;
    RecyclerView game_list_recycler;
    EditText number_betting, number_amount;
    List<GameNumberModel> list = new ArrayList<>();
    LinearLayoutManager llm;
    TextView openGameContinue;
    String amount = "";
    String memberId = "";
    int totalAmountGame = 0;
    TextView openGameTotalAmount;

    // Format total amount with proper INR symbol and grouping
    private String formatINR(int amount) {
        java.text.NumberFormat nf = java.text.NumberFormat.getInstance(new java.util.Locale("en", "IN"));
        nf.setGroupingUsed(true);
        return "\u20B9" + nf.format(amount) + "/-";
    }
    JsonObject jsonObject = new JsonObject();
    JsonArray jsonArray = new JsonArray();
    ProgressBar progressBar;
    CardView crad_view;
    Button success_btn;
    String market_status = "";
    String gameName = "Open Game";
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    RelativeLayout layoyParent;
    String marketId = "", gameId = "", gameChoiceId = "2", marketName = "", marketStatus = "";
    int minimumbettingamount=0,maximumbettingamount=0;
    OpenGameListAdapter adapter;
    View.OnClickListener onClickListener;

    String bettingstatus="";

    public OpenGameFragment(String marketId, String gameId, String marketName, String marketStatus) {
        this.marketId = marketId;
        this.gameId = gameId;
        this.marketName = marketName;
        this.marketStatus = marketStatus;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_open_game, container, false);
        onClickListener = this;
        init();
//        checker = new InternetStateChecker.Builder(getContext()).build();
        mutablelivedata();
        roomdatabase();
        openGameBetting();
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", Context.MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        Intent intent = getActivity().getIntent();
        marketId = intent.getStringExtra("marketId");

        return view;
    }

    public void openGame() {
        try {

            for (int i = 0; i < list.size(); i++) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("number", list.get(i).getNumber());
                jsonObject.addProperty("amount", amount);
                jsonArray.add(jsonObject);
            }
            jsonObject.add("openGame", jsonArray);
            jsonObject.addProperty("MemberId", memberId);
            jsonObject.addProperty("MarketId", marketId);
            jsonObject.addProperty("GameId", gameId);
            jsonObject.addProperty("GamechoiceId", gameChoiceId);
            jsonObject.addProperty("status", "Active");
            jsonObject.addProperty("MarketName", marketName);
            jsonObject.addProperty("GameName", gameName);
            // Add current date
            java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault());
            String currentDate = dateFormat.format(new java.util.Date());
            jsonObject.addProperty("date", currentDate);
            // Add current time in HH:MM:SS format
            java.text.SimpleDateFormat timeFormat = new java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault());
            String currentTime = timeFormat.format(new java.util.Date());
            jsonObject.addProperty("time", currentTime);
            jsonObject.addProperty("totalAmountGame", totalAmountGame);
            jsonObject.addProperty("BetType", "Open"); // Ã°Å¸â€Â§ Fix: Add missing BetType property
            String gameMainJson = JsonDeserializer.serializeJson(jsonObject);
            progressBar.showDialog();

            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.setOpenGameDetails(gameMainJson);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    progressBar.hideDiaolg();
                    // Re-enable button when API call completes
                    openGameContinue.setEnabled(true);
                    if (response.isSuccessful()) {
                        if (response.body() != null) {
                            String status = response.body().getStatus();
                            if (status != null && status.equalsIgnoreCase("success")) {
                                Toast.makeText(getContext(), "Open Game Bet Success", Toast.LENGTH_SHORT).show();
                                mutablelivedata();
                                crad_view.setVisibility(View.VISIBLE);
                                layoyParent.setVisibility(View.GONE);
                                success_btn.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        crad_view.setVisibility(View.GONE);
                                        getActivity().finish();
                                    }
                                });
                            } else if (status != null && (status.equalsIgnoreCase("closed") || status.equalsIgnoreCase("closed"))) {
                                Toast.makeText(getContext(), "Market Betting closed", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(getContext(), "Betting failed. Please try again.", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(getContext(), "Server response is empty", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(getContext(), "Server error: " + response.code(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    progressBar.hideDiaolg();
                    // Re-enable button when API call fails
                    openGameContinue.setEnabled(true);
                    if (t instanceof java.net.UnknownHostException) {
                        Toast.makeText(getContext(), "No internet connection", Toast.LENGTH_SHORT).show();
                    } else if (t instanceof java.net.SocketTimeoutException) {
                        Toast.makeText(getContext(), "Request timeout. Please try again.", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(getContext(), "Connection error. Please try again.", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void init() {
        noteViewModel = new ViewModelProvider(getActivity()).get(RoomViewModel.class);
        progressBar = new ProgressBar(getActivity());
        openGameContinue = view.findViewById(R.id.openGameContinue);
        number_betting = view.findViewById(R.id.number_betting);
        number_amount = view.findViewById(R.id.number_amount);
        game_list_recycler = view.findViewById(R.id.game_list_recycler);
        openGameTotalAmount = view.findViewById(R.id.openGameTotalAmount);
        crad_view = view.findViewById(R.id.open_game_success_layout);
        success_btn = view.findViewById(R.id.sucess_opne_game_btn);
        layoyParent=view.findViewById(R.id.layoyParent);
        crad_view.setVisibility(View.GONE);
        llm = new LinearLayoutManager(getContext());
        game_list_recycler.setLayoutManager(llm);
        adapter = new OpenGameListAdapter(list, getContext(),onClickListener);
        game_list_recycler.setAdapter(adapter);
        adapter.notifyDataSetChanged();
        number_amount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (!s.toString().isEmpty()) {
                    amount = s.toString();
                    totalAmountGame = Integer.parseInt(amount) * list.size();
                    openGameTotalAmount.setText(formatINR(totalAmountGame));
                    if (!s.toString().equalsIgnoreCase("amount"))
                    {
                        if(list.size() > 0)
                        {
                            adapter.setData(list, s.toString());
                        }
                    }
                } else {
                    amount = "-";
                    adapter.setData(list, amount);
                    openGameTotalAmount.setText(formatINR(0));
                }
            }
        });

        number_betting.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s)
            {
                if (!s.toString().isEmpty()) {
                    amount = number_amount.getText().toString();
                        if (amount.isEmpty()) {
                            amount = "0";
                        }
                    if (check(s.length())) {
                        List<String> temp = splitEqually(s.toString(), 2);
                        list.clear();
                        for(int i=0;i<temp.size();i++)
                        {
                            list.add(new GameNumberModel(temp.get(i),false));
                        }
                        totalAmountGame = Integer.parseInt(amount) * list.size();
                        openGameTotalAmount.setText(formatINR(totalAmountGame));
                        adapter.setData(list, amount);
                    }
                } else {
                    list.clear();
                    amount = "0";
                    adapter.setData(list, amount);
                    openGameTotalAmount.setText(formatINR(0));
                }
            }
        });

        openGameTotalAmount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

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


    public List<String> splitEqually(String text, int size) {
        List<String> ret = new ArrayList<String>((text.length() + size - 1) / size);
        for (int start = 0; start < text.length(); start += size) {
            ret.add(text.substring(start, Math.min(text.length(), start + size)));
        }
        return ret;
    }

    private boolean check(int l) {
        return l % 2 == 0;
    }

    private void openGameBetting() {
        openGameContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Prevent multiple clicks
                if (!v.isEnabled()) {
                    return;
                }
                v.setEnabled(false);
                
                if (market_status.equalsIgnoreCase("Close")) {
                    Toast.makeText(getContext(), "Betting has been close on today", Toast.LENGTH_SHORT).show();
                    v.setEnabled(true);
                } else {
                    if (!(number_betting.getText().toString().trim().isEmpty() | number_amount.getText().toString().trim().isEmpty())) {
                        if (number_betting.length() != 0 | !number_amount.getText().toString().isEmpty()) {
                            int current_amount = Integer.parseInt(HomePageActivity.wallet_amt);
                            if (totalAmountGame != 0) {
                                if (totalAmountGame <= current_amount)  //check user enter current amount
                                {
                                    if(Double.parseDouble(amount)<minimumbettingamount)
                                    {
                                        Toast.makeText(getActivity(), "Minimum betting amount is "+String.valueOf(minimumbettingamount), Toast.LENGTH_SHORT).show();
                                    }
                                    else if (Integer.parseInt(amount) > maximumbettingamount)
                                    {
                                        Toast.makeText(getContext(), "maximum betting amount is "+String.valueOf(maximumbettingamount), Toast.LENGTH_SHORT).show();
                                    }
                                    else if (!bettingstatus.equalsIgnoreCase("Active"))
                                    {
                                        Toast.makeText(getActivity(),"You Betting has been deactivated.Please Contact Admin to reactivate your Betting",Toast.LENGTH_LONG).show();
                                    }
                                    else {
                                        openGame();
                                    }


                                } else {
                                    Toast.makeText(getContext(), "Insufficient Fund on Wallet", Toast.LENGTH_SHORT).show();
                                }
                            } else {
                                Toast.makeText(getContext(), "please Enter Amount", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(getContext(), "Please Enter Fields", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(getContext(), "Please enter valid details ", Toast.LENGTH_SHORT).show();
                    }
                }
                
                // Re-enable button after 3 seconds
                new android.os.Handler().postDelayed(() -> v.setEnabled(true), 3000);
            }
        });

    }

    @Override
    public void onClick(View v) {
        if(v.getId() == R.id.deleteMultiList)
        {
            try {
                int pos = (Integer) v.getTag();
                GameNumberModel gameNumberModel=list.get(pos);
                list.remove(pos);
                amount = number_amount.getText().toString();
                if (amount.isEmpty()) {
                    amount = "-";
                } else {
                        if (list.size() > 0) {
                        totalAmountGame = Integer.parseInt(amount) * list.size();
                        openGameTotalAmount.setText(formatINR(totalAmountGame));
                    } else {
                        amount = "-";
                        openGameTotalAmount.setText(formatINR(0));
                    }
                }
//               number_betting.setText(number_betting.getText().toString().substring(0, number_betting.getText().toString().length() - 2));



                adapter.setData(list,amount);
//                numberListAdapter.setselected(gameNumberModel);



            } catch (Exception e) {
            }
        }
    }
}

