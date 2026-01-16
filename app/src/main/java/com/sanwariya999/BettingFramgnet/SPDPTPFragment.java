package com.sanwariya999.BettingFramgnet;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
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
import com.sanwariya999.AdapterClasses.SPDPTPBetListAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.Models.SPDPTPBetItem;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.Mvvm.FetchDataRepository;
import com.sanwariya999.R;
import com.sanwariya999.RoomDatabase.ProfileDetailListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;
import com.sanwariya999.Utility.JsonDeserializer;
import com.sanwariya999.Utility.SPDPTPChart;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;
import static com.sanwariya999.Activity.HomePageActivity.wallet_amt;

/**
 * SP/DP/TP Fragment - New Flow
 * 
 * Flow:
 * 1. User enters single digit (0-9)
 * 2. User selects SP/DP/TP (multi-select checkboxes)
 * 3. User enters points (same for all generated pannas)
 * 4. User selects session (OPEN/CLOSE)
 * 5. On "Generate" button:
 *    - Validates all inputs
 *    - Generates pannas based on selected types and digit
 *    - Adds each panna to bet list
 * 6. Bet list shows: [Panna] [Points] [Type] [Delete]
 * 7. Summary shows: Bids count and Points sum
 * 8. Submit button enabled only when at least 1 bet exists
 * 9. On Submit: sends array of bets to API with game_type = "SP_DP_TP"
 */
public class SPDPTPFragment extends Fragment implements View.OnClickListener {

    String marketId, gameId, gameChoiceId, marketName, marketStatus;
    View view;
    TextView date;
    RadioGroup radioGroup;
    RadioButton open, close;
    CheckBox checkBoxSP, checkBoxDP, checkBoxTP;
    EditText edtDigit, edtPoints;
    AppCompatButton btnGenerate, submit;
    Button successBtn;
    RecyclerView recyclerBetList;
    TextView txtBidsCount, txtTotalPoints;
    String bettype = "";
    RelativeLayout relativeLayoutGroupView;
    DataViewModel mainViewModel;
    MediaPlayer mediaPlayer;
    LinearLayoutManager llm;

    private RoomViewModel noteViewModel;
    SPDPTPBetListAdapter betListAdapter;
    ProgressBar progressBar;
    CardView successCard;
    public TextView wallet_balanceToolbar;
    TextView toolbarTitle;
    String memberId;
    String gameName = "SP DP TP";
    String status, bettingTimeStarLine;
    private int minimumbettingamount = 0, minimumstarlineamount = 0;
    int maximumbettingamount = 0;
    String bettingstatus = "";
    RelativeLayout scrollview;
    TextView txtSection;

    public SPDPTPFragment(String marketId, String gameId, String gameChoiceId, String marketName, String marketStatus, String status, String bettingTimeStarLine) {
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
        view = inflater.inflate(R.layout.fragment_sp_dp_tp, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        init();
        if (status != null && status.equalsIgnoreCase("starLineMarket")) {
            relativeLayoutGroupView.setVisibility(View.GONE);
            txtSection.setVisibility(View.GONE);
        }
        mutablelivedata();

        // Set today's date (read-only)
        Calendar calendar = Calendar.getInstance();
        String currentDate = DateFormat.getDateInstance(DateFormat.FULL).format(calendar.getTime());
        date.setText(currentDate);
        
        // Default session to OPEN
        open.setChecked(true);
        bettype = "OPEN";
        applyRadioStyles();
        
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
        txtSection = view.findViewById(R.id.txtSectionSPDPTP);
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        progressBar = new ProgressBar(getActivity());
        date = view.findViewById(R.id.todayDateSPDPTP);
        edtDigit = view.findViewById(R.id.edtSPDPTPDigit);
        edtPoints = view.findViewById(R.id.edtSPDPTPPoints);
        btnGenerate = view.findViewById(R.id.btnGenerateSPDPTP);
        submit = view.findViewById(R.id.submitSPDPTP);
        successBtn = view.findViewById(R.id.successBtnSPDPTP);
        recyclerBetList = view.findViewById(R.id.recyclerSPDPTPBetList);
        txtBidsCount = view.findViewById(R.id.txtBidsCount);
        txtTotalPoints = view.findViewById(R.id.txtTotalPoints);
        successCard = view.findViewById(R.id.successSPDPTPBat);
        successCard.setVisibility(View.GONE);

        radioGroup = view.findViewById(R.id.radioGroupSPDPTP);
        open = view.findViewById(R.id.radioBtnOpenSPDPTP);
        close = view.findViewById(R.id.radioBtnCloseSPDPTP);
        checkBoxSP = view.findViewById(R.id.checkBoxSP);
        checkBoxDP = view.findViewById(R.id.checkBoxDP);
        checkBoxTP = view.findViewById(R.id.checkBoxTP);
        relativeLayoutGroupView = view.findViewById(R.id.relativeLayoutGroupViewSPDPTP);

        // Setup bet list RecyclerView
        llm = new LinearLayoutManager(getContext());
        llm.setAutoMeasureEnabled(true);
        recyclerBetList.setLayoutManager(llm);
        betListAdapter = new SPDPTPBetListAdapter(getContext(), position -> {
            // Delete bet from list
            betListAdapter.removeBet(position);
            updateSummary();
            updateSubmitButton();
        });
        recyclerBetList.setAdapter(betListAdapter);
        recyclerBetList.setNestedScrollingEnabled(false);

        if (marketStatus != null && marketStatus.equalsIgnoreCase("Close")) {
            open.setEnabled(false);
        }

        // Session radio button listener
        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioBtnOpenSPDPTP) {
                bettype = "OPEN";
            } else if (checkedId == R.id.radioBtnCloseSPDPTP) {
                bettype = "CLOSE";
            }
            applyRadioStyles();
        });

        // Ensure all checkboxes start unchecked
        checkBoxSP.setChecked(false);
        checkBoxDP.setChecked(false);
        checkBoxTP.setChecked(false);
        
        // Apply initial styles (all unselected)
        applyCheckboxStyles();
        
        // Checkbox listeners for styling
        checkBoxSP.setOnCheckedChangeListener((buttonView, isChecked) -> applyCheckboxStyles());
        checkBoxDP.setOnCheckedChangeListener((buttonView, isChecked) -> applyCheckboxStyles());
        checkBoxTP.setOnCheckedChangeListener((buttonView, isChecked) -> applyCheckboxStyles());

        // Generate button
        btnGenerate.setOnClickListener(this);
        
        // Submit button
        submit.setOnClickListener(this);
        submit.setEnabled(false); // Initially disabled
        
        // Success button
        successBtn.setOnClickListener(this);
        
        // Update summary initially
        updateSummary();
    }

    private void applyRadioStyles() {
        try {
            boolean isOpen = open.isChecked();
            open.setBackgroundResource(isOpen ? R.drawable.modern_radio_button_selected : R.drawable.modern_radio_button_unselected);
            close.setBackgroundResource(close.isChecked() ? R.drawable.modern_radio_button_selected : R.drawable.modern_radio_button_unselected);
            open.setTextColor(isOpen ? Color.parseColor("#DC2626") : Color.parseColor("#95A5A6"));
            close.setTextColor(close.isChecked() ? Color.parseColor("#DC2626") : Color.parseColor("#95A5A6"));
        } catch (Exception ignored) {
        }
    }

    private void applyCheckboxStyles() {
        try {
            // SP CheckBox
            if (checkBoxSP.isChecked()) {
                checkBoxSP.setBackgroundResource(R.drawable.patti_button_selected_pressed);
                checkBoxSP.setTextColor(Color.parseColor("#FFFFFF"));
                checkBoxSP.setElevation(4f);
            } else {
                checkBoxSP.setBackgroundResource(R.drawable.patti_button_unselected_pressed);
                checkBoxSP.setTextColor(Color.parseColor("#6B7280"));
                checkBoxSP.setElevation(2f);
            }
            
            // DP CheckBox
            if (checkBoxDP.isChecked()) {
                checkBoxDP.setBackgroundResource(R.drawable.patti_button_selected_pressed);
                checkBoxDP.setTextColor(Color.parseColor("#FFFFFF"));
                checkBoxDP.setElevation(4f);
            } else {
                checkBoxDP.setBackgroundResource(R.drawable.patti_button_unselected_pressed);
                checkBoxDP.setTextColor(Color.parseColor("#6B7280"));
                checkBoxDP.setElevation(2f);
            }
            
            // TP CheckBox
            if (checkBoxTP.isChecked()) {
                checkBoxTP.setBackgroundResource(R.drawable.patti_button_selected_pressed);
                checkBoxTP.setTextColor(Color.parseColor("#FFFFFF"));
                checkBoxTP.setElevation(4f);
            } else {
                checkBoxTP.setBackgroundResource(R.drawable.patti_button_unselected_pressed);
                checkBoxTP.setTextColor(Color.parseColor("#6B7280"));
                checkBoxTP.setElevation(2f);
            }
        } catch (Exception ignored) {
        }
    }

    /**
     * Validates and generates SP/DP/TP pannas, then adds to bet list
     * 
     * IMPORTANT: This method uses ONLY chart-based lookups from SPDPTPChart.
     * It does NOT generate pannas mathematically using loops, combinations, or permutations.
     * 
     * Flow:
     * 1. Validate all inputs (session, checkboxes, digit, points)
     * 2. Get pannas from SPDPTPChart based on selected types and digit
     * 3. For each panna from chart, create bet row (panna, points, type)
     * 4. Skip duplicates (same panna + same type)
     * 5. Update summary and submit button
     * 
     * Example: Digit="1", only SP selected → generates exactly 12 pannas (from SP chart for digit 1)
     */
    private void generateAndAddPannas() {
        // Validate session
        if (bettype.isEmpty()) {
            Toast.makeText(getContext(), "Please select session (OPEN/CLOSE)", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate at least one checkbox selected
        if (!checkBoxSP.isChecked() && !checkBoxDP.isChecked() && !checkBoxTP.isChecked()) {
            Toast.makeText(getContext(), "Please select at least one patti type (SP/DP/TP)", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate digit input (exactly 1 digit)
        String digitInput = edtDigit.getText().toString().trim();
        if (digitInput.isEmpty()) {
            edtDigit.setError("Please enter a digit");
            return;
        }
        
        if (digitInput.length() != 1) {
            edtDigit.setError("Enter exactly 1 digit (0-9)");
            return;
        }
        
        if (!Character.isDigit(digitInput.charAt(0))) {
            edtDigit.setError("Only digits 0-9 allowed");
            return;
        }
        
        char digit = digitInput.charAt(0);
        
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
        
        // Check minimum betting amount
        int minimum = (status != null && status.equalsIgnoreCase("market")) ? 
                      minimumbettingamount : minimumstarlineamount;
        if (minimum > 0 && pointsValue < minimum) {
            edtPoints.setError("Minimum betting amount is " + minimum);
            return;
        }
        
        // Check maximum betting amount
        if (maximumbettingamount > 0 && pointsValue > maximumbettingamount) {
            edtPoints.setError("Maximum betting amount is " + maximumbettingamount);
            return;
        }
        
        // Clear errors
        edtDigit.setError(null);
        edtPoints.setError(null);
        
        // IMPORTANT: Clear old pannas before generating new ones
        // This ensures that when user changes digit, only new digit's pannas are shown
        betListAdapter.clearBets();
        
        // Generate pannas based on selected types using chart lookup
        // DO NOT use mathematical combinations - only use chart data
        String sessionType = bettype; // OPEN or CLOSE
        String digitStr = String.valueOf(digit);
        int addedCount = 0;
        int duplicateCount = 0;
        boolean hasEmptyChart = false;
        
        // Get pannas from charts based on selected types
        // IMPORTANT: DO NOT generate mathematically - only use chart lookup
        // All pannas must come from SPDPTPChart, not from loops/combinations
        List<String> spList = checkBoxSP.isChecked() ? 
            SPDPTPChart.getSpPannasForDigit(digitStr) : 
            Collections.emptyList();
        
        List<String> dpList = checkBoxDP.isChecked() ? 
            SPDPTPChart.getDpPannasForDigit(digitStr) : 
            Collections.emptyList();
        
        List<String> tpList = checkBoxTP.isChecked() ? 
            SPDPTPChart.getTpPannasForDigit(digitStr) : 
            Collections.emptyList();
        
        // Process SP pannas from chart
        if (checkBoxSP.isChecked()) {
            if (spList == null || spList.isEmpty()) {
                hasEmptyChart = true;
                Toast.makeText(getContext(), "SP chart data not available for digit " + digitStr, Toast.LENGTH_SHORT).show();
            } else {
                for (String panna : spList) {
                    // Validate panna format (should be 3 digits)
                    if (panna != null && panna.length() == 3) {
                        SPDPTPBetItem betItem = new SPDPTPBetItem(panna, String.valueOf(pointsValue), sessionType, "SP");
                        // Check for duplicate (same panna + same type)
                        if (!betListAdapter.containsBet(betItem)) {
                            betListAdapter.addBet(betItem);
                            addedCount++;
                        } else {
                            duplicateCount++;
                        }
                    }
                }
            }
        }
        
        // Process DP pannas from chart
        if (checkBoxDP.isChecked()) {
            if (dpList == null || dpList.isEmpty()) {
                hasEmptyChart = true;
                Toast.makeText(getContext(), "DP chart data not available for digit " + digitStr, Toast.LENGTH_SHORT).show();
            } else {
                for (String panna : dpList) {
                    // Validate panna format (should be 3 digits)
                    if (panna != null && panna.length() == 3) {
                        SPDPTPBetItem betItem = new SPDPTPBetItem(panna, String.valueOf(pointsValue), sessionType, "DP");
                        // Check for duplicate (same panna + same type)
                        if (!betListAdapter.containsBet(betItem)) {
                            betListAdapter.addBet(betItem);
                            addedCount++;
                        } else {
                            duplicateCount++;
                        }
                    }
                }
            }
        }
        
        // Process TP pannas from chart
        if (checkBoxTP.isChecked()) {
            if (tpList == null || tpList.isEmpty()) {
                hasEmptyChart = true;
                Toast.makeText(getContext(), "TP chart data not available for digit " + digitStr, Toast.LENGTH_SHORT).show();
            } else {
                for (String panna : tpList) {
                    // Validate panna format (should be 3 digits)
                    if (panna != null && panna.length() == 3) {
                        SPDPTPBetItem betItem = new SPDPTPBetItem(panna, String.valueOf(pointsValue), sessionType, "TP");
                        // Check for duplicate (same panna + same type)
                        if (!betListAdapter.containsBet(betItem)) {
                            betListAdapter.addBet(betItem);
                            addedCount++;
                        } else {
                            duplicateCount++;
                        }
                    }
                }
            }
        }
        
        // Show feedback
        if (addedCount > 0) {
            Toast.makeText(getContext(), "Added " + addedCount + " pannas to bet list", Toast.LENGTH_SHORT).show();
        } else if (!hasEmptyChart) {
            // No pannas added but charts were available (all duplicates)
            Toast.makeText(getContext(), "All pannas already exist in bet list", Toast.LENGTH_SHORT).show();
        }
        if (duplicateCount > 0) {
            Toast.makeText(getContext(), duplicateCount + " duplicates skipped", Toast.LENGTH_SHORT).show();
        }
        
        // Update summary and submit button
        updateSummary();
        updateSubmitButton();
    }

    /**
     * Updates summary: Bids count and Points sum
     */
    private void updateSummary() {
        int bids = betListAdapter.getTotalBids();
        int totalPoints = betListAdapter.getTotalPoints();
        
        if (txtBidsCount != null) {
            txtBidsCount.setText(String.valueOf(bids));
        }
        if (txtTotalPoints != null) {
            txtTotalPoints.setText("₹" + totalPoints);
        }
    }

    /**
     * Updates Submit button enabled state
     */
    private void updateSubmitButton() {
        boolean hasBets = betListAdapter.getTotalBids() > 0;
        if (submit != null) {
            submit.setEnabled(hasBets);
        }
    }

    /**
     * Validates and submits all bets
     */
    private void submitBets() {
        if (betListAdapter.getTotalBids() == 0) {
            Toast.makeText(getContext(), "No bets to submit", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Check wallet balance
        int currentAmount = Integer.parseInt(HomePageActivity.wallet_amt);
        int totalPoints = betListAdapter.getTotalPoints();
        
        if (totalPoints > currentAmount) {
            Toast.makeText(getContext(), "Insufficient wallet balance", Toast.LENGTH_SHORT).show();
            if (submit != null) submit.setEnabled(true);
            return;
        }
        
        // Check betting status
        if (!bettingstatus.equalsIgnoreCase("Active")) {
            Toast.makeText(getActivity(), "Your betting has been deactivated. Please contact admin to reactivate", Toast.LENGTH_LONG).show();
            if (submit != null) submit.setEnabled(true);
            return;
        }
        
        // Place bet
        placeBet();
    }

    /**
     * Places bet via API with array of bets
     */
    public void placeBet() {
        try {
            JsonArray betsArray = new JsonArray();
            List<SPDPTPBetItem> betList = betListAdapter.getBetList();
            
            // Create bet objects
            for (SPDPTPBetItem bet : betList) {
                JsonObject betObject = new JsonObject();
                betObject.addProperty("number", bet.getPanna());
                betObject.addProperty("amount", bet.getPoints());
                betObject.addProperty("type", bet.getType()); // OPEN or CLOSE
                betObject.addProperty("patti_type", bet.getPattiType()); // SP, DP, or TP
                betsArray.add(betObject);
            }
            
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("openGame", betsArray);
            jsonObject.addProperty("MemberId", memberId);
            jsonObject.addProperty("MarketId", marketId);
            jsonObject.addProperty("GameId", "1");
            jsonObject.addProperty("GamechoiceId", gameChoiceId != null ? gameChoiceId : "10");
            jsonObject.addProperty("status", "Active");
            jsonObject.addProperty("MarketName", marketName);
            jsonObject.addProperty("GameName", gameName);
            jsonObject.addProperty("game_type", "SP_DP_TP");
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
                    if (response.isSuccessful()) {
                        progressBar.hideDiaolg();
                        String status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            Toast.makeText(getContext(), "Bet Confirmed Successfully", Toast.LENGTH_SHORT).show();
                            mutablelivedata();
                            successCard.setVisibility(View.VISIBLE);
                            scrollview.setVisibility(View.GONE);
                            mediaPlayer = MediaPlayer.create(getActivity(), R.raw.succes_sound);
                            mediaPlayer.start();
                            
                            // Reset fields after success
                            resetFields();
                            
                            successBtn.setOnClickListener(v -> {
                                successCard.setVisibility(View.GONE);
                                getActivity().finish();
                                mediaPlayer.stop();
                            });
                        } else if (status.equalsIgnoreCase("closed")) {
                            Toast.makeText(getContext(), "Market Betting closed", Toast.LENGTH_SHORT).show();
                            if (submit != null) submit.setEnabled(true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                    if (submit != null) submit.setEnabled(true);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            if (submit != null) submit.setEnabled(true);
        }
    }

    /**
     * Resets all fields after successful bet
     */
    private void resetFields() {
        // Clear bet list
        betListAdapter.clearBets();
        
        // Reset input fields
        edtDigit.setText("");
        edtPoints.setText("");
        
        // Keep date and session as is
        // Uncheck all checkboxes
        checkBoxSP.setChecked(false);
        checkBoxDP.setChecked(false);
        checkBoxTP.setChecked(false);
        applyCheckboxStyles();
        
        // Update summary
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
        if (v.getId() == R.id.btnGenerateSPDPTP) {
            generateAndAddPannas();
        } else if (v.getId() == R.id.submitSPDPTP) {
            if (v.isEnabled()) {
                v.setEnabled(false);
                submitBets();
            }
        } else if (v.getId() == R.id.successBtnSPDPTP) {
            successCard.setVisibility(View.GONE);
            getActivity().finish();
        }
    }
}
