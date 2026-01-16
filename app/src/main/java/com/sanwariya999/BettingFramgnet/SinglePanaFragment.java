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
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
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


public class SinglePanaFragment extends Fragment implements View.OnClickListener {

    String marketId, gameId, gameChoiceId, marketName, marketStatus;
    View view;
    TextView date;
    RadioGroup radioGroup;
    RadioButton open, close;
    LinearLayout layout;
    EditText points;
    TextView SinglePanaNumbertextView;
    TextView submit;
    Button succesBtnSinglePana;
    RecyclerView game_list_recycler_singlePana;
    String bettype = "";
    RelativeLayout ralativeLayoutGroupViewSinglepana;
    DataViewModel mainViewModel;
    List<GameNumberModel> gameNumberModels = new ArrayList<>();
    NumberListAdapter numberListAdapter;
    MediaPlayer mediaPlayer;
    LinearLayoutManager llm;

    RecyclerView game_list_recycler;

    private RoomViewModel noteViewModel;
    OpenGameListAdapter adapter;
    ProgressBar progressBar;
    CardView successSinglePanaBat;
    Button succesBtn;
    public TextView wallet_balanceToolbar;
    Dialog dialog;
    TextView toolbarTitle;
    List<GameNumberModel> list = new ArrayList<>();
    String amount = "0", totalAmountGame;
    TextView totalAmountSinglePana, submitSingleDigite;
    JsonObject jsonObject = new JsonObject();
    JsonArray jsonArray = new JsonArray();

    View.OnClickListener onClickListener;
  TextView txtSecction;
    String number = "";
    String singlePanaPoints;
    String memberId;
    String gameName = "Single Pana/Bulk";
    String status, bettingTimeStarLine;
    ImageView titleicon;
    private int minimumbettingamount = 0,minimumstarlineamount=0,minimumstarlineoneamount=0,minimumstarlinetwoamount=0;
    String lastsearchtext="";
    int maximumbettingamount=0;
    String bettingstatus="";
    boolean isfirst=true;
    TextView okSingleDigit;
    RelativeLayout scrollview;
    public SinglePanaFragment(String marketId, String gameId, String gameChoiceId, String marketName, String marketStatus, String status, String bettingTimeStarLine) {
        this.marketId = marketId;
        this.gameId = gameId;
        this.gameChoiceId = gameChoiceId;
        this.marketName = marketName;
        this.marketStatus = marketStatus;
        this.status = status;
        this.bettingTimeStarLine = bettingTimeStarLine;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_single_pana, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        onClickListener = this;
        init();
        if (status.equalsIgnoreCase("starLineMarket")) {
            ralativeLayoutGroupViewSinglepana.setVisibility(View.GONE);
            txtSecction.setVisibility(View.GONE);
        }
        mutablelivedata();

        Calendar calendar = Calendar.getInstance();
        String currentDate = DateFormat.getDateInstance(DateFormat.FULL).format(calendar.getTime());
        date.setText(currentDate);
        return view;
    }

    private void init() {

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
        scrollview= view.findViewById(R.id.scrollview);
        txtSecction= view.findViewById(R.id.txtSecction);
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        progressBar = new ProgressBar(getActivity());
        date = view.findViewById(R.id.todayDateSinglePana);
        SinglePanaNumbertextView = view.findViewById(R.id.SinglePanaNumbertextView);
        points = view.findViewById(R.id.edtSinglePanaPoints);
        submit = view.findViewById(R.id.submitSinglePana);
        succesBtnSinglePana = view.findViewById(R.id.succesBtnSinglePana);
        game_list_recycler = view.findViewById(R.id.game_list_recycler_singlePana);

		radioGroup = view.findViewById(R.id.radioGroupSinglePana);
		open = view.findViewById(R.id.radioBtnOpenSinglePana);
		close = view.findViewById(R.id.radioBtnCloseSinglePana);
        successSinglePanaBat = view.findViewById(R.id.successSinglePanaBat);
        totalAmountSinglePana = view.findViewById(R.id.totalAmountSinglePana);
        adapter = new OpenGameListAdapter(list, getContext(), onClickListener);
        submitSingleDigite = view.findViewById(R.id.submitSingleDigite);
        succesBtn = view.findViewById(R.id.succesBtnSinglePana);
        layout = view.findViewById(R.id.parentSinglePana);
        ralativeLayoutGroupViewSinglepana = view.findViewById(R.id.ralativeLayoutGroupViewSinglepana);
//        titleicon = view.findViewById(R.id.titleicon);
//      Glide.with(getActivity()).load(AppConfig.BASE_URL + ReplaceActivity.gameicon).into(titleicon);

        llm = new LinearLayoutManager(getContext());
        llm.setAutoMeasureEnabled(true);
        game_list_recycler.setLayoutManager(llm);
        adapter = new OpenGameListAdapter(list, getContext(), onClickListener);
        game_list_recycler.setAdapter(adapter);
        game_list_recycler.setNestedScrollingEnabled(false);
        adapter.notifyDataSetChanged();
        if (marketStatus.equalsIgnoreCase("Close")) {
            open.setEnabled(false);
        }
        points.addTextChangedListener(new TextWatcher() {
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
                    totalAmountGame = String.valueOf(Integer.parseInt(amount) * list.size());
                    // Use proper Rupee symbol
                    totalAmountSinglePana.setText("₹" + totalAmountGame + "/-");
                    if (!s.toString().equalsIgnoreCase("amount")) {
                        if (list.size() > 0) {
                            adapter.setData(list, s.toString());
                        }
                    }
                } else {
                    amount = "-";
                    adapter.setData(list, amount);
                    // Reset to 0 with proper Rupee symbol
                    totalAmountSinglePana.setText("₹0/-");
                }
            }
        });
		// Ensure initial selection and styles
		if (!marketStatus.equalsIgnoreCase("Close")) {
			open.setChecked(true);
			bettype = "Open";
		}
		applyRadioStyles();

		radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(RadioGroup group, int checkedId) {
				if (checkedId == R.id.radioBtnOpenSinglePana) {
					bettype = "Open";
				} else if (checkedId == R.id.radioBtnCloseSinglePana) {
					bettype = "Close";
				}
				applyRadioStyles();
			}
		});

		// Rely on RadioGroup change listener; no explicit click overrides

        submit.setOnClickListener(this);
        SinglePanaNumbertextView.setOnClickListener(this);
        succesBtnSinglePana.setOnClickListener(this);

    }

	private void applyRadioStyles() {
		try {
			boolean isOpen = open.isChecked();
			open.setBackgroundResource(isOpen ? R.drawable.modern_radio_button_selected : R.drawable.modern_radio_button_unselected);
			close.setBackgroundResource(close.isChecked() ? R.drawable.modern_radio_button_selected : R.drawable.modern_radio_button_unselected);
			open.setTextColor(isOpen ? Color.parseColor("#DC2626") : Color.parseColor("#95A5A6"));
			close.setTextColor(close.isChecked() ? Color.parseColor("#DC2626") : Color.parseColor("#95A5A6"));
		} catch (Exception ignored) {}
	}

    public void mutablelivedata() {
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
                        HomePageActivity.wallet_amt = wallet_amt;
                        wallet_balanceToolbar.setText(wallet_amt);
                        FetchDataRepository.walletbalance.setValue(wallet_amt);
                        //HomePageActivity.wallet_balanceToolbar.setText(wallet_amt);
                    }
                }
            }
        });

        mainViewModel.getsinglepana().observe(getViewLifecycleOwner(), new Observer<List<GameNumberModel>>() {
            @Override
            public void onChanged(List<GameNumberModel> gameNumberModels1) {
                if (gameNumberModels != null) {
                    gameNumberModels = gameNumberModels1;


                }

            }
        });


        mainViewModel.fetchadmindetailmodel().observe(getActivity(), new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels) {

                if (adminDetaisModels != null) {
                    if (adminDetaisModels.size() > 0)
                    {
                        try {
                            minimumbettingamount = Integer.parseInt(adminDetaisModels.get(0).getMin_betting_rate());
                            minimumstarlineamount=Integer.parseInt(adminDetaisModels.get(0).getMin_starlinebetting_one());
                            minimumstarlineoneamount=Integer.parseInt(adminDetaisModels.get(0).getMin_starlinebetting_two());
                            minimumstarlinetwoamount=Integer.parseInt(adminDetaisModels.get(0).getMin_starlinebetting_three());

                            maximumbettingamount=Integer.parseInt(adminDetaisModels.get(0).getMaximum_bid_amount());
                        } catch (Exception e) {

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

    public void roomdatabase() {
        noteViewModel.getprofiledetailslist().observe(getActivity(), new Observer<List<ProfileDetailListTable>>() {
            @Override
            public void onChanged(List<ProfileDetailListTable> profileDetailListTables) {
                if (profileDetailListTables != null) {
                    if (profileDetailListTables.size() > 0) {
                        wallet_amt = profileDetailListTables.get(0).getProfileDetailsModals().get(0).getMember_wallet_balance();
//                        wallet_balanceToolbar.setText(wallet_amt);
                        //HomePageActivity.wallet_balanceToolbar.setText(wallet_amt);
                    }
                }
            }
        });


    }

    public void singlePanaValidation() {
        int minimum=0;
        if(list.size()<=0)
        {
            Toast.makeText(getContext(), "Please select number for betting", Toast.LENGTH_SHORT).show();
            if (submit != null) submit.setEnabled(true);
        }
        else if (status.equalsIgnoreCase("market"))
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
        singlePanaPoints = points.getText().toString().trim();
        if (singlePanaPoints.isEmpty()) {
            points.setError("Please enter amount");
            if (submit != null) submit.setEnabled(true);
        }
        else if (!bettingstatus.equalsIgnoreCase("Active"))
        {
            Toast.makeText(getActivity(),"You Betting has been deactivated.Please Contact Admin to reactivate your Betting",Toast.LENGTH_LONG).show();
            if (submit != null) submit.setEnabled(true);
        }
        else if (Integer.parseInt(singlePanaPoints) <= 0) {
            Toast.makeText(getContext(), "Please Enter Valid Amount", Toast.LENGTH_SHORT).show();
            if (submit != null) submit.setEnabled(true);
        } else if (Integer.parseInt(singlePanaPoints) < minimum) {
            Toast.makeText(getContext(), "Minimum betting amount is " + String.valueOf(minimum), Toast.LENGTH_SHORT).show();
            if (submit != null) submit.setEnabled(true);
        }
        else if (Integer.parseInt(singlePanaPoints) > maximumbettingamount)
        {
            Toast.makeText(getContext(), "maximum betting amount is "+String.valueOf(maximumbettingamount), Toast.LENGTH_SHORT).show();
            if (submit != null) submit.setEnabled(true);
        }
//        else if (number.isEmpty()) {
//            Toast.makeText(getContext(), "Please select number for betting", Toast.LENGTH_SHORT).show();
//        }
        else {
            if (Integer.parseInt(totalAmountGame) <= currentAmount) {

                if (status.equalsIgnoreCase("market")) {
                    if (!bettype.isEmpty()) {
                        openGame();
                    } else {
                        Toast.makeText(getContext(), "Please choose betting type", Toast.LENGTH_SHORT).show();
                        if (submit != null) submit.setEnabled(true);
                    }
                } else if (status.equalsIgnoreCase("starLineMarket")) {
                    openGameStartLine();
                }
            } else {
                Toast.makeText(getContext(), "Insufficient Amount Wallet", Toast.LENGTH_SHORT).show();
                if (submit != null) submit.setEnabled(true);
            }
        }
    }

    public void openGame() {
        List<GameNumberModel> selectedbid=numberListAdapter.getallSelectedItem();

        try {
            for (int i = 0; i < selectedbid.size(); i++) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("number", selectedbid.get(i).getNumber());
                jsonObject.addProperty("amount", amount);
                jsonArray.add(jsonObject);
            }
            jsonObject.add("openGame", jsonArray);
            jsonObject.addProperty("MemberId", memberId);
            jsonObject.addProperty("MarketId", marketId);
            jsonObject.addProperty("GameId", "1");
            jsonObject.addProperty("GamechoiceId", "3");
            jsonObject.addProperty("status", "Active");
            jsonObject.addProperty("MarketName", marketName);
            jsonObject.addProperty("GameName", gameName);
            jsonObject.addProperty("date", date.getText().toString());
            // Add current time in HH:MM:SS format
            java.text.SimpleDateFormat timeFormat = new java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault());
            String currentTime = timeFormat.format(new java.util.Date());
            jsonObject.addProperty("time", currentTime);
            jsonObject.addProperty("totalAmountGame", totalAmountGame);
            jsonObject.addProperty("BetType", bettype);
            String gameMainJson = JsonDeserializer.serializeJson(jsonObject);
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.setOpenGameDetails(gameMainJson);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()) {
                        progressBar.hideDiaolg();
                        String status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            Toast.makeText(getContext(), "Bet Confirmed Successfully", Toast.LENGTH_SHORT).show();
                            mutablelivedata();
                            successSinglePanaBat.setVisibility(View.VISIBLE);
                            scrollview.setVisibility(View.GONE);
                            mediaPlayer = MediaPlayer.create(getActivity(), R.raw.succes_sound);
                            mediaPlayer.start();
                            succesBtn.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    successSinglePanaBat.setVisibility(View.GONE);
                                    getActivity().finish();
                                    mediaPlayer.stop();
                                }
                            });

                        } else if (status.equalsIgnoreCase("closed") | status.equalsIgnoreCase("closed")) {
                            Toast.makeText(getContext(), "Market Betting closed", Toast.LENGTH_SHORT).show();
                            // Re-enable button if bet was not placed
                            if (submit != null) submit.setEnabled(true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                    // Re-enable button on failure
                    if (submit != null) submit.setEnabled(true);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void openGameStartLine() {
        try {
            List<GameNumberModel> selectedbid=numberListAdapter.getallSelectedItem();
            for (int i = 0; i < selectedbid.size(); i++) {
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
            jsonObject.addProperty("GamechoiceId", "3");
            jsonObject.addProperty("GameId", '3');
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
                            successSinglePanaBat.setVisibility(View.VISIBLE);
                            scrollview.setVisibility(View.GONE);
                            mediaPlayer = MediaPlayer.create(getActivity(), R.raw.succes_sound);
                            mediaPlayer.start();
                            succesBtn.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    successSinglePanaBat.setVisibility(View.GONE);
                                    getActivity().finish();
                                    mediaPlayer.stop();
                                }
                            });

                        } else {
                            Toast.makeText(getContext(), "No Bet", Toast.LENGTH_SHORT).show();
                            // Re-enable button if bet was not placed
                            if (submit != null) submit.setEnabled(true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                    // Re-enable button on failure
                    if (submit != null) submit.setEnabled(true);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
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

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.SinglePanaNumbertextView) {
            if(isfirst) {
                showDialog();
            }
            else
            {
                dialog.show();
                numberListAdapter.setData(gameNumberModels,list);
            }

        }
        else if(v.getId() == R.id.okSingleDigit)
        {
            dialog.dismiss();

        }
        else if (v.getId() == R.id.submitSinglePana) {
            // Prevent multiple clicks - button will be re-enabled in API callbacks
            if (v.isEnabled()) {
                v.setEnabled(false);
                singlePanaValidation();
            }
        } else if (v.getId() == R.id.succesBtnSingleDigite) {
            successSinglePanaBat.setVisibility(View.GONE);
            getActivity().finish();
        }
        else if (v.getId() == R.id.layout_Selection)
        {
            int pos=(Integer)v.getTag();
            numberListAdapter.setselected(pos);
            list=numberListAdapter.getallSelectedItem();


            amount = points.getText().toString();
            if (amount.isEmpty()) {
                amount = "-";
            }
            else
            {
                if (list.size()>0)
                {
                    totalAmountGame =String.valueOf(Integer.parseInt(amount) * list.size());
                    totalAmountSinglePana.setText("₹" + totalAmountGame + "/-");
                } else {
                    amount = "-";
                    totalAmountSinglePana.setText("₹0/-");
                }
            }

            adapter.setData(list, amount);
            updateSelectedNumbersText();
        } else if (v.getId() == R.id.deleteMultiList) {
            try {
                try
                {
                    int pos = (Integer) v.getTag();
                    GameNumberModel gameNumberModel=list.get(pos);
                    list.remove(pos);
                    amount = points.getText().toString();
                    if (amount.isEmpty()) {
                        amount = "-";
                    }
                    else
                    {
                        if (list.size() > 0) {
                            totalAmountGame = String.valueOf(Integer.parseInt(amount) * list.size());
                            totalAmountSinglePana.setText("₹" + totalAmountGame + "/-");
                        } else {
                            amount = "-";
                            totalAmountSinglePana.setText("₹0/-");
                        }
                    }
                    adapter.setData(list,amount);
                    updateSelectedNumbersText();

                } catch (Exception e) {
                }

            } catch (Exception e) {
            }
        }
    }

    private void updateSelectedNumbersText()
    {
        try {
            if (SinglePanaNumbertextView == null) return;
            if (list == null || list.size() == 0) {
                SinglePanaNumbertextView.setText("");
                return;
            }
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                String num = list.get(i).getNumber();
                if (num == null) continue;
                if (builder.length() > 0) builder.append(", ");
                builder.append(num);
            }
            SinglePanaNumbertextView.setText(builder.toString());
        } catch (Exception ignored) {
        }
    }
}

