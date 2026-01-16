package com.sanwariya999.BettingFramgnet;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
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
import com.sanwariya999.AdapterClasses.OddEvenBetListAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.OddEvenBetItem;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.Mvvm.FetchDataRepository;
import com.sanwariya999.R;
import com.sanwariya999.RoomDatabase.ProfileDetailListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;
import com.sanwariya999.Utility.JsonDeserializer;

import java.text.DateFormat;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;
import static com.sanwariya999.Activity.HomePageActivity.wallet_amt;

/**
 * Odd/Even game fragment.
 * Flow:
 * - Pick session (OPEN/CLOSE)
 * - Pick Odd or Even
+ * - Enter points and Add -> merges by (choice + session)
 * - Shows list with delete, summary, submit to API (game_type = "ODD_EVEN")
 */
public class OddEvenFragment extends Fragment implements View.OnClickListener {

    String marketId, gameId, gameChoiceId, marketName, marketStatus, status, bettingTimeStarLine;
    View view;
    TextView date;
    RadioGroup radioGroupSession, radioGroupChoice;
    RadioButton open, close, odd, even;
    EditText edtPoints;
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
    OddEvenBetListAdapter betListAdapter;
    ProgressBar progressBar;
    CardView successCard;
    public TextView wallet_balanceToolbar;
    TextView toolbarTitle;
    String memberId;
    String gameName = "Odd/Even";
    private int minimumbettingamount = 0, minimumstarlineamount = 0;
    int maximumbettingamount = 0;
    String bettingstatus = "";
    RelativeLayout scrollview;

    public OddEvenFragment(String marketId, String gameId, String gameChoiceId, String marketName, String marketStatus, String status, String bettingTimeStarLine) {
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
        view = inflater.inflate(R.layout.fragment_odd_even, container, false);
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
        applyChoiceStyles();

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
        date = view.findViewById(R.id.todayDateOddEven);
        edtPoints = view.findViewById(R.id.edtOddEvenPoints);
        btnAdd = view.findViewById(R.id.btnAddOddEven);
        submit = view.findViewById(R.id.submitOddEven);
        successBtn = view.findViewById(R.id.successBtnOddEven);
        recyclerBetList = view.findViewById(R.id.recyclerOddEvenBetList);
        txtBidsCount = view.findViewById(R.id.txtBidsCount);
        txtTotalPoints = view.findViewById(R.id.txtTotalPoints);
        successCard = view.findViewById(R.id.successOddEvenBat);
        successCard.setVisibility(View.GONE);
        radioGroupSession = view.findViewById(R.id.radioGroupOddEvenSession);
        open = view.findViewById(R.id.radioBtnOpenOddEven);
        close = view.findViewById(R.id.radioBtnCloseOddEven);
        txtSection = view.findViewById(R.id.txtSectionOddEven);
        relativeLayoutGroupView = view.findViewById(R.id.relativeLayoutGroupViewOddEven);
        radioGroupChoice = view.findViewById(R.id.radioGroupOddEvenChoice);
        odd = view.findViewById(R.id.radioOdd);
        even = view.findViewById(R.id.radioEven);

        llm = new LinearLayoutManager(getContext());
        llm.setAutoMeasureEnabled(true);
        recyclerBetList.setLayoutManager(llm);
        betListAdapter = new OddEvenBetListAdapter(getContext(), position -> {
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
            if (checkedId == R.id.radioBtnOpenOddEven) {
                bettype = "OPEN";
            } else if (checkedId == R.id.radioBtnCloseOddEven) {
                bettype = "CLOSE";
            }
            applySessionStyles();
        });

        radioGroupChoice.setOnCheckedChangeListener((group, checkedId) -> applyChoiceStyles());

        btnAdd.setOnClickListener(this);
        submit.setOnClickListener(this);
        submit.setEnabled(false);
        successBtn.setOnClickListener(this);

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

    private void applyChoiceStyles() {
        try {
            boolean isOdd = odd.isChecked();
            odd.setBackgroundResource(isOdd ? R.drawable.modern_radio_button_selected : R.drawable.modern_radio_button_unselected);
            even.setBackgroundResource(even.isChecked() ? R.drawable.modern_radio_button_selected : R.drawable.modern_radio_button_unselected);
            odd.setTextColor(isOdd ? Color.parseColor("#DC2626") : Color.parseColor("#95A5A6"));
            even.setTextColor(even.isChecked() ? Color.parseColor("#DC2626") : Color.parseColor("#95A5A6"));
        } catch (Exception ignored) {
        }
    }

    private void addBet() {
        // Validate date present
        if (date.getText() == null || date.getText().toString().trim().isEmpty()) {
            Toast.makeText(getContext(), "Please select date", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate session
        if (bettype.isEmpty()) {
            Toast.makeText(getContext(), "Please select session (OPEN/CLOSE)", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate choice
        String choiceSelection = "";
        if (odd.isChecked()) choiceSelection = "ODD";
        if (even.isChecked()) choiceSelection = "EVEN";
        if (choiceSelection.isEmpty()) {
            Toast.makeText(getContext(), "Please select Odd or Even", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate points
        String pointsInput = edtPoints.getText().toString().trim();
        if (pointsInput.isEmpty()) {
            edtPoints.setError("Please enter points");
            return;
        }

        int pointsValue;
        try {
            pointsValue = Integer.parseInt(pointsInput);
        } catch (NumberFormatException e) {
            edtPoints.setError("Invalid points value");
            return;
        }

        if (pointsValue <= 0) {
            edtPoints.setError("Points must be greater than 0");
            return;
        }

        int minimum = (status != null && status.equalsIgnoreCase("market")) ?
                minimumbettingamount : minimumstarlineamount;
        if (minimum > 0 && pointsValue < minimum) {
            edtPoints.setError("Minimum betting amount is " + minimum);
            return;
        }

        if (maximumbettingamount > 0 && pointsValue > maximumbettingamount) {
            edtPoints.setError("Maximum betting amount is " + maximumbettingamount);
            return;
        }

        edtPoints.setError(null);

        // Build digit list based on choice
        int[] digits = choiceSelection.equals("ODD")
                ? new int[]{1,3,5,7,9}
                : new int[]{0,2,4,6,8};

        // Replace any previous Odd/Even bets for the same session so the
        // latest choice (Odd or Even) is the only one kept per session.
        betListAdapter.removeBetsBySession(bettype);

        // Add/merge each digit as ank
        for (int d : digits) {
            OddEvenBetItem bet = new OddEvenBetItem(String.valueOf(d), String.valueOf(pointsValue), bettype);
            betListAdapter.addOrMergeBet(bet);
        }

        updateSummary();
        updateSubmitButton();

        // Reset inputs (keep session and date)
        radioGroupChoice.clearCheck();
        applyChoiceStyles();
        edtPoints.setText("");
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
            List<OddEvenBetItem> betList = betListAdapter.getBetList();

            for (OddEvenBetItem bet : betList) {
                JsonObject betObject = new JsonObject();
                betObject.addProperty("number", bet.getChoice());
                betObject.addProperty("amount", bet.getPoints());
                betObject.addProperty("type", bet.getSession());
                betsArray.add(betObject);
            }

            JsonObject jsonObject = new JsonObject();
            jsonObject.add("openGame", betsArray);
            jsonObject.addProperty("MemberId", memberId);
            jsonObject.addProperty("MarketId", marketId);
            jsonObject.addProperty("GameId", gameId != null ? gameId : "1");
            jsonObject.addProperty("GamechoiceId", gameChoiceId != null ? gameChoiceId : "9");  // Fixed: Odd/Even CID = 9
            jsonObject.addProperty("status", "Active");
            jsonObject.addProperty("MarketName", marketName);
            jsonObject.addProperty("GameName", gameName);
            jsonObject.addProperty("game_type", "ODD_EVEN");
            jsonObject.addProperty("date", date.getText().toString());
            // Add current time in HH:MM:SS format
            java.text.SimpleDateFormat timeFormat = new java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault());
            String currentTime = timeFormat.format(new java.util.Date());
            jsonObject.addProperty("time", currentTime);
            String sessionSummary = betListAdapter.getSessionSummary();
            jsonObject.addProperty("session", sessionSummary.isEmpty() ? bettype : sessionSummary);
            jsonObject.addProperty("total_bids", betListAdapter.getTotalBids());
            jsonObject.addProperty("total_points", betListAdapter.getTotalPoints());
            jsonObject.addProperty("totalAmountGame", String.valueOf(betListAdapter.getTotalPoints()));
            jsonObject.addProperty("BetType", sessionSummary.isEmpty() ? bettype : sessionSummary);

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
                            // Handle other status cases
                            String errorMsg = response.body().getMessage();
                            if (errorMsg == null || errorMsg.isEmpty()) {
                                errorMsg = "Bet submission failed. Status: " + status;
                            }
                            Toast.makeText(getContext(), errorMsg, Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        // Response not successful or body is null
                        Toast.makeText(getContext(), "Failed to submit bet. Please try again.", Toast.LENGTH_SHORT).show();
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
            List<OddEvenBetItem> betList = betListAdapter.getBetList();

            for (OddEvenBetItem bet : betList) {
                JsonObject betObject = new JsonObject();
                betObject.addProperty("number", bet.getChoice());
                betObject.addProperty("amount", bet.getPoints());
                betObject.addProperty("type", bet.getSession());
                betsArray.add(betObject);
            }

            JsonObject jsonObject = new JsonObject();
            jsonObject.add("openGame", betsArray);
            jsonObject.addProperty("MemberId", memberId);
            jsonObject.addProperty("MarketId", marketId);
            jsonObject.addProperty("GameId", gameId != null ? gameId : "1");
            jsonObject.addProperty("GamechoiceId", gameChoiceId != null ? gameChoiceId : "9");  // Fixed: Odd/Even CID = 9
            jsonObject.addProperty("status", "Active");
            jsonObject.addProperty("MarketName", marketName);
            jsonObject.addProperty("GameName", gameName);
            jsonObject.addProperty("game_type", "ODD_EVEN");
            jsonObject.addProperty("date", date.getText().toString());
            // Add current time in HH:MM:SS format
            java.text.SimpleDateFormat timeFormat = new java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault());
            String currentTime = timeFormat.format(new java.util.Date());
            jsonObject.addProperty("time", currentTime);
            String sessionSummary = betListAdapter.getSessionSummary();
            jsonObject.addProperty("session", sessionSummary.isEmpty() ? bettype : sessionSummary);
            jsonObject.addProperty("total_bids", betListAdapter.getTotalBids());
            jsonObject.addProperty("total_points", betListAdapter.getTotalPoints());
            jsonObject.addProperty("totalAmountGame", String.valueOf(betListAdapter.getTotalPoints()));
            jsonObject.addProperty("BetType", sessionSummary.isEmpty() ? bettype : sessionSummary);
            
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
                            // Handle other status cases
                            String errorMsg = response.body().getMessage();
                            if (errorMsg == null || errorMsg.isEmpty()) {
                                errorMsg = "No Bet. Status: " + status;
                            }
                            Toast.makeText(getContext(), errorMsg, Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        // Response not successful or body is null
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
        edtPoints.setText("");
        radioGroupChoice.clearCheck();
        applyChoiceStyles();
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
        if (id == R.id.btnAddOddEven) {
            addBet();
        } else if (id == R.id.submitOddEven) {
            if (v.isEnabled()) {
                v.setEnabled(false);
                submitBets();
            }
        } else if (id == R.id.successBtnOddEven) {
            successCard.setVisibility(View.GONE);
            getActivity().finish();
        }
    }
}

