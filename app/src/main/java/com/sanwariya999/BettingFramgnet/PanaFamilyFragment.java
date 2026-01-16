package com.sanwariya999.BettingFramgnet;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.Activity.StarLineMarketActivity;
import com.sanwariya999.AdapterClasses.PanaFamilyBetListAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.PanaFamilyBetItem;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.Mvvm.FetchDataRepository;
import com.sanwariya999.R;
import com.sanwariya999.RoomDatabase.ProfileDetailListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;
import com.sanwariya999.Utility.JsonDeserializer;
import com.sanwariya999.Utility.PanaFamilyChart;

import java.text.DateFormat;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;
import static com.sanwariya999.Activity.HomePageActivity.wallet_amt;

/**
 * Pana Family game fragment.
 * Flow:
 * - Pick session (OPEN/CLOSE)
 * - Enter 3-digit panna (000-999)
 * - Enter points
 * - On ADD: Get family pannas from PanaFamilyChart, add all to bet list
 * - Shows list with delete, summary, submit to API (game_type = "PANA_FAMILY")
 */
public class PanaFamilyFragment extends Fragment implements View.OnClickListener {

    String marketId, gameId, gameChoiceId, marketName, marketStatus, status, bettingTimeStarLine;
    View view;
    TextView date;
    RadioGroup radioGroupSession;
    RadioButton open, close;
    EditText edtPanna, edtPoints;
    AppCompatButton btnAdd, submit;
    Button successBtn;
    RecyclerView recyclerBetList;
    TextView txtBidsCount, txtTotalPoints, txtSection;
    String bettype = "";
    RelativeLayout relativeLayoutGroupView;
    DataViewModel mainViewModel;
    MediaPlayer mediaPlayer;
    LinearLayoutManager llm;

    private RoomViewModel noteViewModel;
    PanaFamilyBetListAdapter betListAdapter;
    ProgressBar progressBar;
    CardView successCard;
    public TextView wallet_balanceToolbar;
    TextView toolbarTitle;
    String memberId;
    String gameName = "Pana Family";
    private int minimumbettingamount = 0, minimumstarlineamount = 0;
    int maximumbettingamount = 0;
    String bettingstatus = "";
    RelativeLayout scrollview;

    public PanaFamilyFragment(String marketId, String gameId, String gameChoiceId, String marketName, String marketStatus, String status, String bettingTimeStarLine) {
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
        view = inflater.inflate(R.layout.fragment_pana_family, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        init();
        if (status != null && status.equalsIgnoreCase("starLineMarket")) {
            relativeLayoutGroupView.setVisibility(View.GONE);
            txtSection.setVisibility(View.GONE);
        }
        mutablelivedata();

        Calendar calendar = Calendar.getInstance();
        String currentDate = DateFormat.getDateInstance(DateFormat.FULL).format(calendar.getTime());
        date.setText(currentDate);

        // Default session OPEN
        open.setChecked(true);
        bettype = "OPEN";
        applySessionStyles();

        return view;
    }

    private void init() {
        Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);
        toolbarTitle.setText(gameName);
        toolbar.setNavigationIcon(R.drawable.ic_baseline_arrow_back_24);
        toolbar.setNavigationOnClickListener(v -> getActivity().onBackPressed());

        scrollview = view.findViewById(R.id.scrollview);
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        progressBar = new ProgressBar(getActivity());
        date = view.findViewById(R.id.todayDatePanaFamily);
        edtPanna = view.findViewById(R.id.edtPanaFamilyPanna);
        edtPoints = view.findViewById(R.id.edtPanaFamilyPoints);
        btnAdd = view.findViewById(R.id.btnAddPanaFamily);
        submit = view.findViewById(R.id.submitPanaFamily);
        successBtn = view.findViewById(R.id.successBtnPanaFamily);
        recyclerBetList = view.findViewById(R.id.recyclerPanaFamilyBetList);
        txtBidsCount = view.findViewById(R.id.txtBidsCount);
        txtTotalPoints = view.findViewById(R.id.txtTotalPoints);
        successCard = view.findViewById(R.id.successPanaFamilyBat);
        successCard.setVisibility(View.GONE);
        radioGroupSession = view.findViewById(R.id.radioGroupPanaFamilySession);
        open = view.findViewById(R.id.radioBtnOpenPanaFamily);
        close = view.findViewById(R.id.radioBtnClosePanaFamily);
        txtSection = view.findViewById(R.id.txtSectionPanaFamily);
        relativeLayoutGroupView = view.findViewById(R.id.relativeLayoutGroupViewPanaFamily);

        llm = new LinearLayoutManager(getContext());
        llm.setAutoMeasureEnabled(true);
        recyclerBetList.setLayoutManager(llm);
        betListAdapter = new PanaFamilyBetListAdapter(getContext(), position -> {
            betListAdapter.removeBet(position);
            updateSummary();
            updateSubmitButton();
        });
        recyclerBetList.setAdapter(betListAdapter);
        recyclerBetList.setNestedScrollingEnabled(false);

        if (marketStatus != null && marketStatus.equalsIgnoreCase("Close")) {
            open.setEnabled(false);
        }

        radioGroupSession.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioBtnOpenPanaFamily) {
                bettype = "OPEN";
            } else if (checkedId == R.id.radioBtnClosePanaFamily) {
                bettype = "CLOSE";
            }
            applySessionStyles();
        });

        if (btnAdd != null) {
            btnAdd.setOnClickListener(this);
            btnAdd.setClickable(true);
            btnAdd.setEnabled(true);
        } else {
            Toast.makeText(getContext(), "Add button not found", Toast.LENGTH_SHORT).show();
        }
        
        if (submit != null) {
            submit.setOnClickListener(this);
            submit.setEnabled(false);
        }
        
        if (successBtn != null) {
            successBtn.setOnClickListener(this);
        }

        updateSummary();
    }

    private void applySessionStyles() {
        try {
            boolean isOpen = open.isChecked();
            open.setBackgroundResource(isOpen ? R.drawable.modern_radio_button_selected : R.drawable.modern_radio_button_unselected);
            close.setBackgroundResource(close.isChecked() ? R.drawable.modern_radio_button_selected : R.drawable.modern_radio_button_unselected);
            open.setTextColor(isOpen ? Color.parseColor("#DC2626") : Color.parseColor("#95A5A6"));
            close.setTextColor(close.isChecked() ? Color.parseColor("#DC2626") : Color.parseColor("#95A5A6"));
        } catch (Exception ignored) {
        }
    }

    private void addBet() {
        try {
            String pannaInput = edtPanna != null ? edtPanna.getText().toString().trim() : "";
            String pointsInput = edtPoints != null ? edtPoints.getText().toString().trim() : "";

            // 1. Validate inputs
            if (pannaInput.length() != 3 || !pannaInput.matches("\\d{3}")) {
                Toast.makeText(getContext(), "Enter valid 3-digit panna", Toast.LENGTH_SHORT).show();
                if (edtPanna != null) edtPanna.requestFocus();
                return;
            }
            if (pointsInput.isEmpty()) {
                Toast.makeText(getContext(), "Enter points", Toast.LENGTH_SHORT).show();
                if (edtPoints != null) edtPoints.requestFocus();
                return;
            }
            int points;
            try {
                points = Integer.parseInt(pointsInput);
            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "Enter points", Toast.LENGTH_SHORT).show();
                if (edtPoints != null) edtPoints.requestFocus();
                return;
            }
            if (points <= 0) {
                Toast.makeText(getContext(), "Points must be greater than 0", Toast.LENGTH_SHORT).show();
                if (edtPoints != null) edtPoints.requestFocus();
                return;
            }
            if (bettype == null || bettype.isEmpty()) {
                Toast.makeText(getContext(), "Select session", Toast.LENGTH_SHORT).show();
                return;
            }

            // 2. Fetch family pannas from chart
            List<String> familyPannas = PanaFamilyChart.getFamilyForPanna(pannaInput);
            android.util.Log.d("PANA_FAMILY", "Input " + pannaInput + " family size = " + (familyPannas != null ? familyPannas.size() : 0));
            
            if (familyPannas != null && !familyPannas.isEmpty()) {
                android.util.Log.d("PANA_FAMILY", "Family pannas: " + familyPannas.toString());
            }

            if (familyPannas == null || familyPannas.isEmpty()) {
                Toast.makeText(getContext(), "No family found for panna " + pannaInput, Toast.LENGTH_SHORT).show();
                return;
            }

            // 3. Clear previous pannas and add new family pannas
            betListAdapter.clearBets();
            
            int addedCount = 0;
            for (String p : familyPannas) {
                String normalizedFamilyPanna;
                try {
                    normalizedFamilyPanna = String.format("%03d", Integer.parseInt(p));
                } catch (Exception e) {
                    android.util.Log.e("PANA_FAMILY", "Error normalizing panna " + p + ": " + e.getMessage());
                    continue;
                }
                PanaFamilyBetItem bet = new PanaFamilyBetItem(pannaInput, normalizedFamilyPanna, String.valueOf(points), bettype);
                betListAdapter.addOrMergeBet(bet);
                addedCount++;
                android.util.Log.d("PANA_FAMILY", "Added panna: " + normalizedFamilyPanna);
            }

            // Refresh UI
            if (addedCount > 0) {
                updateSummary();
                updateSubmitButton();
                if (edtPanna != null) edtPanna.setText("");
                if (edtPoints != null) edtPoints.setText("");
                Toast.makeText(getContext(), "Added " + addedCount + " panna(s) from family " + pannaInput, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Failed to add pannas. Please try again.", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Error adding bet: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void updateSummary() {
        int bids = betListAdapter.getTotalBids();
        int totalPoints = betListAdapter.getTotalPoints();
        txtBidsCount.setText(String.valueOf(bids));
        txtTotalPoints.setText("₹" + totalPoints);
    }

    private void updateSubmitButton() {
        submit.setEnabled(betListAdapter.hasBets());
    }

    private void submitBets() {
        if (!betListAdapter.hasBets()) {
            Toast.makeText(getContext(), "No bets to submit", Toast.LENGTH_SHORT).show();
            return;
        }

        int currentAmount = Integer.parseInt(HomePageActivity.wallet_amt);
        int totalPoints = betListAdapter.getTotalPoints();

        if (totalPoints > currentAmount) {
            Toast.makeText(getContext(), "Insufficient wallet balance", Toast.LENGTH_SHORT).show();
            submit.setEnabled(true);
            return;
        }

        if (!bettingstatus.equalsIgnoreCase("Active")) {
            Toast.makeText(getActivity(), "Your betting has been deactivated. Please contact admin to reactivate", Toast.LENGTH_LONG).show();
            submit.setEnabled(true);
            return;
        }

        // Check if this is a starline market or regular market
        if (status != null && status.equalsIgnoreCase("starLineMarket")) {
            placeBetStarLine();
        } else {
            placeBet();
        }
    }

    private void placeBet() {
        try {
            JsonArray betsArray = new JsonArray();
            List<PanaFamilyBetItem> betList = betListAdapter.getBetList();

            for (PanaFamilyBetItem bet : betList) {
                JsonObject betObject = new JsonObject();
                betObject.addProperty("base_panna", bet.getBasePanna());
                betObject.addProperty("number", bet.getPanna());
                betObject.addProperty("panna", bet.getPanna());
                betObject.addProperty("amount", bet.getPoints());
                betObject.addProperty("type", bet.getType());
                betsArray.add(betObject);
            }

            JsonObject jsonObject = new JsonObject();
            jsonObject.add("openGame", betsArray);
            jsonObject.addProperty("MemberId", memberId);
            jsonObject.addProperty("MarketId", marketId);
            jsonObject.addProperty("GameId", gameId != null ? gameId : "1");
            jsonObject.addProperty("GamechoiceId", gameChoiceId != null ? gameChoiceId : "12");
            jsonObject.addProperty("status", "Active");
            jsonObject.addProperty("MarketName", marketName);
            jsonObject.addProperty("GameName", gameName);
            jsonObject.addProperty("game_type", "PANA_FAMILY");
            jsonObject.addProperty("date", date.getText().toString());
            // Add current time in HH:MM:SS format
            java.text.SimpleDateFormat timeFormat = new java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault());
            String currentTime = timeFormat.format(new java.util.Date());
            jsonObject.addProperty("time", currentTime);
            jsonObject.addProperty("session", bettype);
            jsonObject.addProperty("total_bids", betListAdapter.getTotalBids());
            jsonObject.addProperty("total_points", betListAdapter.getTotalPoints());
            jsonObject.addProperty("totalAmountGame", String.valueOf(betListAdapter.getTotalPoints()));
            jsonObject.addProperty("BetType", bettype);

            String gameMainJson = JsonDeserializer.serializeJson(jsonObject);
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.setOpenGameDetails(gameMainJson);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    progressBar.hideDiaolg();
                    submit.setEnabled(true);
                    
                    if (response.isSuccessful() && response.body() != null) {
                        String status = response.body().getStatus();
                        if (status != null && status.equalsIgnoreCase("success")) {
                            Toast.makeText(getContext(), "Bet Confirmed Successfully", Toast.LENGTH_SHORT).show();
                            mutablelivedata();
                            successCard.setVisibility(View.VISIBLE);
                            scrollview.setVisibility(View.GONE);
                            mediaPlayer = MediaPlayer.create(getActivity(), R.raw.succes_sound);
                            mediaPlayer.start();

                            resetFields();

                            successBtn.setOnClickListener(v -> {
                                successCard.setVisibility(View.GONE);
                                getActivity().finish();
                                mediaPlayer.stop();
                            });
                        } else if (status != null && status.equalsIgnoreCase("closed")) {
                            Toast.makeText(getContext(), "Market Betting closed", Toast.LENGTH_SHORT).show();
                        } else {
                            String errorMsg = response.body().getMessage();
                            if (errorMsg == null || errorMsg.isEmpty()) {
                                errorMsg = "Bet submission failed. Status: " + status;
                            }
                            Toast.makeText(getContext(), errorMsg, Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        String errorMsg = "Failed to submit bet";
                        if (response.body() != null && response.body().getMessage() != null) {
                            errorMsg = response.body().getMessage();
                        } else if (!response.isSuccessful()) {
                            errorMsg = "Server error: " + response.code();
                        }
                        Toast.makeText(getContext(), errorMsg, Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                    submit.setEnabled(true);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            progressBar.hideDiaolg();
            submit.setEnabled(true);
        }
    }

    private void placeBetStarLine() {
        try {
            JsonArray betsArray = new JsonArray();
            List<PanaFamilyBetItem> betList = betListAdapter.getBetList();

            for (PanaFamilyBetItem bet : betList) {
                JsonObject betObject = new JsonObject();
                betObject.addProperty("base_panna", bet.getBasePanna());
                betObject.addProperty("number", bet.getPanna());
                betObject.addProperty("panna", bet.getPanna());
                betObject.addProperty("amount", bet.getPoints());
                betObject.addProperty("type", bet.getType());
                betsArray.add(betObject);
            }

            JsonObject jsonObject = new JsonObject();
            jsonObject.add("openGame", betsArray);
            jsonObject.addProperty("MemberId", memberId);
            jsonObject.addProperty("MarketId", marketId);
            jsonObject.addProperty("GameId", gameId != null ? gameId : "1");
            jsonObject.addProperty("GamechoiceId", gameChoiceId != null ? gameChoiceId : "12");
            jsonObject.addProperty("status", "Active");
            jsonObject.addProperty("MarketName", marketName);
            jsonObject.addProperty("GameName", gameName);
            jsonObject.addProperty("game_type", "PANA_FAMILY");
            jsonObject.addProperty("date", date.getText().toString());
            // Add current time in HH:MM:SS format
            java.text.SimpleDateFormat timeFormat = new java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault());
            String currentTime = timeFormat.format(new java.util.Date());
            jsonObject.addProperty("time", currentTime);
            jsonObject.addProperty("session", bettype);
            jsonObject.addProperty("total_bids", betListAdapter.getTotalBids());
            jsonObject.addProperty("total_points", betListAdapter.getTotalPoints());
            jsonObject.addProperty("totalAmountGame", String.valueOf(betListAdapter.getTotalPoints()));
            jsonObject.addProperty("BetType", bettype);
            
            // Add starline-specific fields
            jsonObject.addProperty("starline_market_type", StarLineMarketActivity.str_markettype);
            jsonObject.addProperty("star_line_bat_time", bettingTimeStarLine);

            String gameMainJson = JsonDeserializer.serializeJson(jsonObject);
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.setStarLineBid(gameMainJson);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    progressBar.hideDiaolg();
                    submit.setEnabled(true);
                    
                    if (response.isSuccessful() && response.body() != null) {
                        String status = response.body().getStatus();
                        if (status != null && status.equalsIgnoreCase("success")) {
                            Toast.makeText(getContext(), "Bet Confirmed Successfully", Toast.LENGTH_SHORT).show();
                            mutablelivedata();
                            successCard.setVisibility(View.VISIBLE);
                            scrollview.setVisibility(View.GONE);
                            mediaPlayer = MediaPlayer.create(getActivity(), R.raw.succes_sound);
                            mediaPlayer.start();

                            resetFields();

                            successBtn.setOnClickListener(v -> {
                                successCard.setVisibility(View.GONE);
                                getActivity().finish();
                                mediaPlayer.stop();
                            });
                        } else {
                            String errorMsg = response.body().getMessage();
                            if (errorMsg == null || errorMsg.isEmpty()) {
                                errorMsg = "No Bet. Status: " + status;
                            }
                            Toast.makeText(getContext(), errorMsg, Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        String errorMsg = "Failed to submit bet";
                        if (response.body() != null && response.body().getMessage() != null) {
                            errorMsg = response.body().getMessage();
                        } else if (!response.isSuccessful()) {
                            errorMsg = "Server error: " + response.code();
                        }
                        Toast.makeText(getContext(), errorMsg, Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                    submit.setEnabled(true);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            progressBar.hideDiaolg();
            submit.setEnabled(true);
        }
    }

    private void resetFields() {
        betListAdapter.clearBets();
        edtPanna.setText("");
        edtPoints.setText("");
        updateSummary();
        updateSubmitButton();
    }

    public void mutablelivedata() {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.profileDetails().observe(getViewLifecycleOwner(), profileDetailsModals -> {
            if (profileDetailsModals != null && profileDetailsModals.size() > 0) {
                ProfileDetailListTable profileDetailListTable = new ProfileDetailListTable(profileDetailsModals);
                noteViewModel.InsertProfileDetailList(profileDetailListTable);
                wallet_amt = profileDetailListTable.getProfileDetailsModals().get(0).getMember_wallet_balance();
                bettingstatus = profileDetailListTable.getProfileDetailsModals().get(0).getMember_bettingstatus();
                HomePageActivity.wallet_amt = wallet_amt;
                wallet_balanceToolbar.setText(wallet_amt);
                FetchDataRepository.walletbalance.setValue(wallet_amt);
            }
        });

        mainViewModel.fetchadmindetailmodel().observe(getActivity(), adminDetaisModels -> {
            if (adminDetaisModels != null && adminDetaisModels.size() > 0) {
                try {
                    minimumbettingamount = Integer.parseInt(adminDetaisModels.get(0).getMin_betting_rate());
                    minimumstarlineamount = Integer.parseInt(adminDetaisModels.get(0).getMin_starlinebetting_one());
                    maximumbettingamount = Integer.parseInt(adminDetaisModels.get(0).getMaximum_bid_amount());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        mainViewModel.getwalletbalance().observe(getActivity(), s -> {
            if (s != null) {
                wallet_balanceToolbar.setText("₹" + s);
            }
        });
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.btnAddPanaFamily) {
            addBet();
        } else if (id == R.id.submitPanaFamily) {
            if (v.isEnabled()) {
                v.setEnabled(false);
                submitBets();
            }
        } else if (id == R.id.successBtnPanaFamily) {
            successCard.setVisibility(View.GONE);
            getActivity().finish();
        }
    }
}

