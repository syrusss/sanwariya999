package com.sanwariya999.BettingFramgnet;


import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.Activity.StarLineMarketActivity;
import com.sanwariya999.AdapterClasses.NumberListAdapter;
import com.sanwariya999.AdapterClasses.OpenGameListAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.GameNumberModel;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.Mvvm.FetchDataRepository;
import com.sanwariya999.R;
import com.sanwariya999.RoomDatabase.ProfileDetailListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;
import com.sanwariya999.Utility.JsonDeserializer;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;
import static com.sanwariya999.Activity.HomePageActivity.wallet_amt;


public class SingleDigitFragment extends Fragment implements View.OnClickListener
{
    View view;
    EditText edtSinglePoints;
    Dialog dialog;
    TextView okSingleDigit;
    AutoCompleteTextView edt_SingleDigits;
    TextView todayDateSingleDigite;
    LinearLayout radioGroup;
    RadioButton open, close;
    String bettype = "";
    String memberId;
    RelativeLayout ralativeLayoutGroupViewSingleDigite;
    MediaPlayer mediaPlayer;
    TextView submitSingleDigite;
    List<String> listNumberSingleDigite;
    LinearLayout parentSingleDigiteLayout;
    String number = "";
    TextView SingleDigitetextView;
    CardView successSingleDigiteBat;
    Button done;
    String gameName="SingleDigit";
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    public  TextView wallet_balanceToolbar;
    TextView toolbarTitle;
    ProgressBar progressBar;
    ImageView successIconWithdraw;

    String status,bettingTimeStarLine;
    String betNumberString, betPointString;
    String marketId, gameId, gameChoiceId, marketName, marketStatus;
    ImageView titleicon;
    LinearLayoutManager llm;
    NumberListAdapter numberListAdapter;
    List<GameNumberModel> gameNumberModels=new ArrayList<>();
    List<Integer> numberarrray=new ArrayList<>();
    JsonArray jsonArray=new JsonArray();
    String amount="0",totalAmountGame;
    JsonObject jsonObject=new JsonObject();
    RecyclerView game_list_recycler;
    List<GameNumberModel> list = new ArrayList<>();
    TextView openGameTotalAmount;
    CardView successdialog;
    OpenGameListAdapter adapter;
    int minimumbettingamount=0,minimumstarlineamount=0,minimumstarlineoneamount=0,minimumstarlinetwoamount=0;
    View.OnClickListener onClickListener;
    String lastsearchtext="";
    int maximumbettingamount=0;
    String bettingstatus="";
    boolean isfirst=true;
    RelativeLayout scrollview;
    TextView layoutRadioSingle;
    public SingleDigitFragment(String marketId, String gameId, String gameChoiceId, String marketName, String marketStatus, String status, String bettingTimeStarLine)
    {
        this.marketId = marketId;
        this.gameId = gameId;
        this.gameChoiceId = gameChoiceId;
        this.marketName = marketName;
        this.marketStatus = marketStatus;
        this.status = status;
        this.bettingTimeStarLine = bettingTimeStarLine;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_single_digit, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        onClickListener = this;
        init();
        if (status.equalsIgnoreCase("starLineMarket"))
        {
            ralativeLayoutGroupViewSingleDigite.setVisibility(View.GONE);
            layoutRadioSingle.setVisibility(View.GONE);
        }
        mutablelivedata();
//        roomdatabase();

        Calendar calendar = Calendar.getInstance();
        String currnetDate = DateFormat.getDateInstance(DateFormat.FULL).format(calendar.getTime());
        todayDateSingleDigite.setText(currnetDate);
        return view;
    }


    public void init()
    {
        successIconWithdraw= view.findViewById(R.id.successIconWithdraw);
        progressBar = new ProgressBar(getActivity());
        Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);
        toolbarTitle.setText(gameName);
        toolbar.setNavigationIcon(R.drawable.ic_baseline_arrow_back_24);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        scrollview= view.findViewById(R.id.scrollview);
        game_list_recycler= view.findViewById(R.id.game_list_recycler);
        SingleDigitetextView = view.findViewById(R.id.SingleDigitetextView);
        SingleDigitetextView.setOnClickListener(this::onClick);
        edtSinglePoints = view.findViewById(R.id.edtSinglePoints);
        layoutRadioSingle= view.findViewById(R.id.layoutRadioSingle);
        openGameTotalAmount= view.findViewById(R.id.openGameTotalAmount);
        todayDateSingleDigite = view.findViewById(R.id.todayDateSingleDigite);
        radioGroup = view.findViewById(R.id.radioGroupSingleDigite);
        open = view.findViewById(R.id.radioBtnOpenSingleDigite);
        close = view.findViewById(R.id.radioBtnCloseSingleDigite);
        submitSingleDigite = view.findViewById(R.id.submitSingleDigite);
        parentSingleDigiteLayout = view.findViewById(R.id.parentSingleDigite);
        //success all id
        successSingleDigiteBat = view.findViewById(R.id.successSingleDigiteBat);
        done = view.findViewById(R.id.succesBtnSingleDigite);
        ralativeLayoutGroupViewSingleDigite = view.findViewById(R.id.ralativeLayoutGroupViewSingleDigite);
        //get the value of edit text
        betPointString = edtSinglePoints.getText().toString().trim();
        //on Click listener partision
        submitSingleDigite.setOnClickListener(this);
        done.setOnClickListener(this);
//        titleicon = view.findViewById(R.id.titleicon);
//        Glide.with(getActivity()).load(AppConfig.BASE_URL + ReplaceActivity.gameicon).into(titleicon);
        
        // Set initial state for radio buttons
        open.setBackgroundResource(R.drawable.modern_radio_button_selected);
        close.setBackgroundResource(R.drawable.modern_radio_button_unselected);
        open.setTextColor(getResources().getColor(R.color.betting_txt));
        close.setTextColor(getResources().getColor(R.color.txt_color_other));
        bettype = "Open";
        
        openGameTotalAmount= view.findViewById(R.id.openGameTotalAmount);
        game_list_recycler= view.findViewById(R.id.game_list_recycler);
        llm = new LinearLayoutManager(getContext());
        game_list_recycler.setLayoutManager(llm);
        adapter = new OpenGameListAdapter(list, getContext(),onClickListener);
        game_list_recycler.setAdapter(adapter);
        game_list_recycler.setNestedScrollingEnabled(false);
        adapter.notifyDataSetChanged();
        if (marketStatus.equalsIgnoreCase("Close")){
            open.setEnabled(false);
        }

        edtSinglePoints.addTextChangedListener(new TextWatcher() {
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
                    totalAmountGame =String.valueOf(Integer.parseInt(amount) * list.size());
                    // Use proper Rupee symbol
                    openGameTotalAmount.setText("₹" + totalAmountGame + "/-");
                    if (!s.toString().equalsIgnoreCase("amount")) {
                        if (list.size() > 0) {
                            adapter.setData(list, s.toString());
                        }
                    }
                } else {
                    amount = "-";
                    adapter.setData(list, amount);
                    // Reset to 0 with proper Rupee symbol
                    openGameTotalAmount.setText("₹0/-");
                }
            }
        });

        // Set click listeners for radio buttons
        open.setOnClickListener(v -> {
            bettype = "Open";
            open.setChecked(true);
            close.setChecked(false);
            open.setBackgroundResource(R.drawable.modern_radio_button_selected);
            close.setBackgroundResource(R.drawable.modern_radio_button_unselected);
            open.setTextColor(getResources().getColor(R.color.betting_txt));
            close.setTextColor(getResources().getColor(R.color.txt_color_other));
        });
        
        close.setOnClickListener(v -> {
            bettype = "Close";
            close.setChecked(true);
            open.setChecked(false);
            close.setBackgroundResource(R.drawable.modern_radio_button_selected);
            open.setBackgroundResource(R.drawable.modern_radio_button_unselected);
            close.setTextColor(getResources().getColor(R.color.betting_txt));
            open.setTextColor(getResources().getColor(R.color.txt_color_other));
        });
    }


    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.profileDetails().observe(getViewLifecycleOwner(), new Observer<List<ProfileDetailsModal>>() {
            @Override
            public void onChanged(List<ProfileDetailsModal> profileDetailsModals) {
                if (profileDetailsModals != null) {
                    if (profileDetailsModals.size() > 0) {
                        ProfileDetailListTable profileDetailListTable = new ProfileDetailListTable(profileDetailsModals);
                        noteViewModel.InsertProfileDetailList(profileDetailListTable);
                        wallet_amt = profileDetailListTable.getProfileDetailsModals().get(0).getMember_wallet_balance();
                        bettingstatus = profileDetailListTable.getProfileDetailsModals().get(0).getMember_bettingstatus();
                        FetchDataRepository.walletbalance.setValue(wallet_amt);

                        HomePageActivity.wallet_amt = wallet_amt;
                        try {
                            //HomePageActivity.wallet_balanceToolbar.setText(wallet_amt);
                        }
                        catch (Exception e)
                        {

                        }

                    }
                }
            }
        });
        mainViewModel.getsingledigit().observe(getViewLifecycleOwner(), new Observer<List<GameNumberModel>>() {
            @Override
            public void onChanged(List<GameNumberModel> gameNumberModels1) {
                if(gameNumberModels!=null)
                {
                    gameNumberModels=gameNumberModels1;

//                    showDialog();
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
                        try
                        {
                            minimumbettingamount=Integer.parseInt(adminDetaisModels.get(0).getMin_betting_rate());
                            minimumstarlineamount=Integer.parseInt(adminDetaisModels.get(0).getMin_starlinebetting_one());
                            minimumstarlineoneamount=Integer.parseInt(adminDetaisModels.get(0).getMin_starlinebetting_two());
                            minimumstarlinetwoamount=Integer.parseInt(adminDetaisModels.get(0).getMin_starlinebetting_three());

                            maximumbettingamount=Integer.parseInt(adminDetaisModels.get(0).getMaximum_bid_amount());
                        }
                        catch (Exception e)
                        {

                        }
                    }
                }

            }
        });

        mainViewModel.getwalletbalance().observe(getActivity(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                if(s!=null)
                {

                    wallet_balanceToolbar.setText("\u20B9"+s);
                }
            }
        });
    }


    public void singleValidation()
    {
        int minimum=0;
        if (status.equalsIgnoreCase("market"))
        {
            minimum=minimumbettingamount;
        }
        else
        {
            if(StarLineMarketActivity.str_markettype.equalsIgnoreCase("starline_market"))
                minimum=minimumstarlineamount;
            else if(StarLineMarketActivity.str_markettype.equalsIgnoreCase("starline_market_one"))
                minimum=minimumstarlineoneamount;
            else if(StarLineMarketActivity.str_markettype.equalsIgnoreCase("starline_market_two"))
                minimum=minimumstarlinetwoamount;
        }
        int currentAmount = Integer.parseInt(HomePageActivity.wallet_amt);
        betPointString = edtSinglePoints.getText().toString().trim();
        betNumberString = SingleDigitetextView.getText().toString().trim();
        if(list.size()<=0)
        {
            Toast.makeText(getContext(), "Please select number for betting", Toast.LENGTH_SHORT).show();
        }
        else if (!bettingstatus.equalsIgnoreCase("Active"))
        {
            Toast.makeText(getActivity(),"You Betting has been deactivated.Please Contact Admin to reactivate your Betting",Toast.LENGTH_LONG).show();
        }
       else if (betPointString.isEmpty())
        {
            edtSinglePoints.setError("Please enter amount");
        }
        else if (Integer.parseInt(betPointString) <= 0)
        {
            Toast.makeText(getContext(), "Please Enter Valid Amount", Toast.LENGTH_SHORT).show();
        }
        else if (Integer.parseInt(betPointString) < minimum)
        {
            Toast.makeText(getContext(), "Minimum betting amount is "+String.valueOf(minimum), Toast.LENGTH_SHORT).show();
        }
        else if (Integer.parseInt(betPointString) > maximumbettingamount)
        {
            Toast.makeText(getContext(), "maximum betting amount is "+String.valueOf(maximumbettingamount), Toast.LENGTH_SHORT).show();
        }
        else {
            if (Integer.parseInt(totalAmountGame) <= currentAmount) {

                if (status.equalsIgnoreCase("market")){
                     if (bettype.isEmpty()) {
                        Toast.makeText(getContext(), "Please choose betting type", Toast.LENGTH_SHORT).show();
                    }
                     else {
                         openGame();
                     }
                }
                else if (status.equalsIgnoreCase("starLineMarket")){
                    openGameStartLine();
                }
            } else {
                Toast.makeText(getContext(), "Insufficient Amount Wallet", Toast.LENGTH_SHORT).show();
            }
        }
    }




    public void showDialog()
    {

        dialog = new Dialog(getActivity());
        dialog.setContentView(R.layout.searchble_spinnerview_dialog);
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setGravity(Gravity.CENTER);
//        dialog.setCancelable(false);
        dialog.show();
        EditText editText = dialog.findViewById(R.id.editSearch);
        TextView btn_ok=dialog.findViewById(R.id.btn_ok);
        btn_ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        okSingleDigit = dialog.findViewById(R.id.okSingleDigit);
        okSingleDigit.setOnClickListener(this);
        editText.setText(lastsearchtext);
        RecyclerView listView = dialog.findViewById(R.id.searchList);
        numberListAdapter=new NumberListAdapter(getActivity(),gameNumberModels,list,onClickListener);
        listView.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL,false));
        listView.setAdapter(numberListAdapter);
//
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {

                    lastsearchtext=s.toString();
                    numberListAdapter.getFilter().filter(s);



            }

            @Override
            public void afterTextChanged(Editable s)
            {

            }
        });
        isfirst=false;
    }

    public void openGame()
    {
        try {
            List<GameNumberModel> selectedbid=numberListAdapter.getallSelectedItem();
            for (int i = 0; i < selectedbid.size(); i++)
            {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("number", selectedbid.get(i).getNumber());
                jsonObject.addProperty("amount", amount);
                jsonArray.add(jsonObject);
            }

            jsonObject.add("openGame", jsonArray);
            jsonObject.addProperty("MemberId", memberId);
            jsonObject.addProperty("MarketId", marketId);
            jsonObject.addProperty("GameId", "1");
            jsonObject.addProperty("GamechoiceId", "1");
            jsonObject.addProperty("status", "Active");
            jsonObject.addProperty("MarketName", marketName);
            jsonObject.addProperty("GameName", gameName);
            jsonObject.addProperty("date", todayDateSingleDigite.getText().toString());
            // Add current time in HH:MM:SS format
            java.text.SimpleDateFormat timeFormat = new java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault());
            String currentTime = timeFormat.format(new java.util.Date());
            jsonObject.addProperty("time", currentTime);
            jsonObject.addProperty("BetType",bettype);
            jsonObject.addProperty("totalAmountGame", totalAmountGame);
            String gameMainJson = JsonDeserializer.serializeJson(jsonObject);
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.setOpenGameDetails(gameMainJson);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    // Re-enable button when API call completes
                    submitSingleDigite.setEnabled(true);
                    if (response.isSuccessful()) {
                        progressBar.hideDiaolg();
                        String status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            Toast.makeText(getContext(), "Bet Confirmed Successfully", Toast.LENGTH_SHORT).show();
                            mutablelivedata();
                            successSingleDigiteBat.setVisibility(View.VISIBLE);
                            scrollview.setVisibility(View.GONE);
                            mediaPlayer = MediaPlayer.create(getActivity(),R.raw.succes_sound);
                            mediaPlayer.start();
                            done.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    successSingleDigiteBat.setVisibility(View.GONE);
                                    getActivity().finish();
                                    mediaPlayer.stop();
                                }
                            });

                        } else if (status.equalsIgnoreCase("closed") | status.equalsIgnoreCase("closed")) {
                            Toast.makeText(getContext(), "Market Betting closed", Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    // Re-enable button when API call fails
                    submitSingleDigite.setEnabled(true);
                    Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.submitSingleDigite)
        {
            // Prevent multiple clicks
            if (v.isEnabled()) {
                v.setEnabled(false);
                singleValidation();
                // Re-enable after 3 seconds
                new android.os.Handler().postDelayed(() -> v.setEnabled(true), 3000);
            }
        }
        else if(v.getId() == R.id.succesBtnSingleDigite)
        {
            successSingleDigiteBat.setVisibility(View.GONE);
            getActivity().finish();
        }
        else if(v.getId() == R.id.SingleDigitetextView)
        {
            if(isfirst)
            {
                showDialog();
            }
            else
            {
                dialog.show();
                numberListAdapter.setData(gameNumberModels,list);
            }

        }
        else if(v.getId() == R.id.layout_Selection)
        {
            int pos=(Integer)v.getTag();
            numberListAdapter.setselected(pos);
            list=numberListAdapter.getallSelectedItem();


                amount = edtSinglePoints.getText().toString();
                if (amount.isEmpty()) {
                    amount = "-";
                }
                else
                {
                    if (list.size()>0)
                    {
                        totalAmountGame =String.valueOf(Integer.parseInt(amount) * list.size());
                        openGameTotalAmount.setText("₹" + totalAmountGame + "/-");
                    } else {
                        amount = "-";
                        openGameTotalAmount.setText("₹0/-");
                    }
                }

                    adapter.setData(list, amount);
                updateSelectedNumbersText();
        }
        else if(v.getId() == R.id.okSingleDigit)
        {
            dialog.dismiss();
        }
        else if(v.getId() == R.id.deleteMultiList) {
            try {
                int pos = (Integer) v.getTag();
                GameNumberModel gameNumberModel=list.get(pos);
                list.remove(pos);
                amount = edtSinglePoints.getText().toString();
                if (amount.isEmpty()) {
                    amount = "-";
                } else {
                    if (list.size() > 0) {
                        totalAmountGame = String.valueOf(Integer.parseInt(amount) * list.size());
                        openGameTotalAmount.setText("₹" + totalAmountGame + "/-");
                    } else {
                        amount = "-";
                        openGameTotalAmount.setText("₹0/-");
                    }
                }




                adapter.setData(list,amount);
                updateSelectedNumbersText();
//                numberListAdapter.setselected(gameNumberModel);



            } catch (Exception e) {
            }
        }



    }

    public void openGameStartLine()
    {
        List<GameNumberModel> selectedbid=numberListAdapter.getallSelectedItem();

        try {
            for (int i = 0; i < selectedbid.size(); i++)
            {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("number", selectedbid.get(i).getNumber());
                jsonObject.addProperty("amount", amount);
                jsonArray.add(jsonObject);
            }
            jsonObject.add("openGame", jsonArray);
            jsonObject.addProperty("MemberId", memberId);
            jsonObject.addProperty("MarketId", marketId);
            jsonObject.addProperty("status", "Active");
            jsonObject.addProperty("GameName", gameName);
            jsonObject.addProperty("GameId", "1");
            jsonObject.addProperty("totalAmountGame", totalAmountGame);
            jsonObject.addProperty("starline_market_type", StarLineMarketActivity.str_markettype);
            jsonObject.addProperty("star_line_bat_time", bettingTimeStarLine);
            String gameMainJson = JsonDeserializer.serializeJson(jsonObject);
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.setStarLineBid(gameMainJson);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()) {
                        progressBar.hideDiaolg();
                        String status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            mutablelivedata();
                            successSingleDigiteBat.setVisibility(View.VISIBLE);
                            scrollview.setVisibility(View.GONE);

                            mediaPlayer = MediaPlayer.create(getActivity(),R.raw.succes_sound);
                            mediaPlayer.start();
                            done.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    successSingleDigiteBat.setVisibility(View.GONE);
                                    getActivity().finish();
                                    mediaPlayer.stop();
                                }
                            });

                        }
                        else{
                            Toast.makeText(getContext(), "No Bet", Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    // Re-enable button when API call fails
                    submitSingleDigite.setEnabled(true);
                    Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void updateSelectedNumbersText()
    {
        try {
            if (SingleDigitetextView == null) return;
            if (list == null || list.size() == 0) {
                SingleDigitetextView.setText("");
                return;
            }
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                String num = list.get(i).getNumber();
                if (num == null) continue;
                if (builder.length() > 0) builder.append(", ");
                builder.append(num);
            }
            SingleDigitetextView.setText(builder.toString());
        } catch (Exception ignored) {
        }
    }

}

