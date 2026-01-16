package com.sanwariya999.BettingFramgnet;

import static android.content.Context.MODE_PRIVATE;
import static com.sanwariya999.Activity.HomePageActivity.wallet_amt;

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
import com.sanwariya999.AdapterClasses.DPMotorBetListAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.DPMotorBetItem;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.Mvvm.FetchDataRepository;
import com.sanwariya999.R;
import com.sanwariya999.RoomDatabase.ProfileDetailListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;
import com.sanwariya999.Utility.JsonDeserializer;
import com.sanwariya999.Utility.PattiValidator;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * DP Motor fragment (digits input + DP generation flow)
 */
public class DPMotorFragment extends Fragment implements View.OnClickListener {

    String marketId, gameId, gameChoiceId, marketName, marketStatus;
    View view;
    TextView date;
    RadioGroup radioGroup;
    RadioButton open, close;
    EditText edtDigits, edtPoints;
    AppCompatButton btnGeneratePannas, submit;
    Button successBtn;
    RecyclerView recyclerBetList;
    TextView txtBidsCount, txtTotalPoints;
    String bettype = "";
    RelativeLayout relativeLayoutGroupView;
    DataViewModel mainViewModel;
    MediaPlayer mediaPlayer;
    LinearLayoutManager llm;

    private RoomViewModel noteViewModel;
    DPMotorBetListAdapter betListAdapter;
    ProgressBar progressBar;
    CardView successCard;
    public TextView wallet_balanceToolbar;
    TextView toolbarTitle;
    String memberId;
    String gameName = "DP Motor";
    String status, bettingTimeStarLine;
    private int minimumbettingamount = 0, minimumstarlineamount = 0;
    int maximumbettingamount = 0;
    String bettingstatus = "";
    RelativeLayout scrollview;
    TextView txtSection;

    public DPMotorFragment(String marketId, String gameId, String gameChoiceId, String marketName, String marketStatus, String status, String bettingTimeStarLine) {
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
        view = inflater.inflate(R.layout.fragment_dp_motor, container, false);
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
        return view;
    }

    private void init() {
        Toolbar toolbar = view.findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);
        toolbarTitle.setText(gameName);
        toolbar.setNavigationIcon(R.drawable.ic_baseline_arrow_back_24);
        toolbar.setNavigationOnClickListener(v -> getActivity().onBackPressed());

        scrollview = view.findViewById(R.id.scrollview);
        txtSection = view.findViewById(R.id.txtSectionDPMotor);
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        progressBar = new ProgressBar(getActivity());
        date = view.findViewById(R.id.todayDateDPMotor);
        edtDigits = view.findViewById(R.id.edtDPMotorDigits);
        edtPoints = view.findViewById(R.id.edtDPMotorPoints);
        btnGeneratePannas = view.findViewById(R.id.btnGenerateDPPannas);
        submit = view.findViewById(R.id.submitDPMotor);
        submit.setEnabled(false);
        successBtn = view.findViewById(R.id.successBtnDPMotor);
        recyclerBetList = view.findViewById(R.id.recyclerDPMotorBetList);
        txtBidsCount = view.findViewById(R.id.txtBidsCount);
        txtTotalPoints = view.findViewById(R.id.txtTotalPoints);
        successCard = view.findViewById(R.id.successDPMotorBat);
        successCard.setVisibility(View.GONE);

        radioGroup = view.findViewById(R.id.radioGroupDPMotor);
        open = view.findViewById(R.id.radioBtnOpenDPMotor);
        close = view.findViewById(R.id.radioBtnCloseDPMotor);
        relativeLayoutGroupView = view.findViewById(R.id.relativeLayoutGroupViewDPMotor);

        llm = new LinearLayoutManager(getContext());
        llm.setAutoMeasureEnabled(true);
        recyclerBetList.setLayoutManager(llm);
        betListAdapter = new DPMotorBetListAdapter(getContext(), position -> {
            betListAdapter.removeBet(position);
            updateSummary();
            updateSubmitButton();
        });
        recyclerBetList.setAdapter(betListAdapter);
        recyclerBetList.setNestedScrollingEnabled(false);

        if (marketStatus != null && marketStatus.equalsIgnoreCase("Close")) {
            open.setEnabled(false);
        }

        // Prevent duplicate digits while typing (each digit 0-9 can appear at most once)
        edtDigits.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {
                String current = s.toString();
                boolean[] seen = new boolean[10];
                StringBuilder filtered = new StringBuilder();
                for (int i = 0; i < current.length() && filtered.length() < 10; i++) {
                    char c = current.charAt(i);
                    if (c < '0' || c > '9') {
                        continue;
                    }
                    int idx = c - '0';
                    if (!seen[idx]) {
                        seen[idx] = true;
                        filtered.append(c);
                    }
                }

                String result = filtered.toString();
                if (!result.equals(current)) {
                    edtDigits.removeTextChangedListener(this);
                    edtDigits.setText(result);
                    edtDigits.setSelection(result.length());
                    edtDigits.addTextChangedListener(this);
                }
            }
        });

        if (marketStatus == null || !marketStatus.equalsIgnoreCase("Close")) {
            open.setChecked(true);
            bettype = "OPEN";
        } else {
            bettype = "CLOSE";
        }
        applyRadioStyles();

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioBtnOpenDPMotor) {
                bettype = "OPEN";
            } else if (checkedId == R.id.radioBtnCloseDPMotor) {
                bettype = "CLOSE";
            }
            applyRadioStyles();
        });

        btnGeneratePannas.setOnClickListener(this);
        submit.setOnClickListener(this);
        successBtn.setOnClickListener(this);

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

    private void generateAndAddPannas() {
        if (bettype.isEmpty()) {
            Toast.makeText(getContext(), "Please select session (OPEN/CLOSE)", Toast.LENGTH_SHORT).show();
            return;
        }

        String digitsInput = edtDigits.getText().toString().trim();
        if (digitsInput.isEmpty()) {
            edtDigits.setError("Please enter digits");
            return;
        }

        if (digitsInput.length() < 4 || digitsInput.length() > 10) {
            edtDigits.setError("Enter 4-10 digits");
            return;
        }

        for (char c : digitsInput.toCharArray()) {
            if (!Character.isDigit(c)) {
                edtDigits.setError("Only digits 0-9 allowed");
                return;
            }
        }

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

        int minimum = (status != null && status.equalsIgnoreCase("market")) ? minimumbettingamount : minimumstarlineamount;
        if (pointsValue <= 0) {
            edtPoints.setError("Points must be greater than 0");
            return;
        }
        if (minimum > 0 && pointsValue < minimum) {
            edtPoints.setError("Minimum betting amount is " + minimum);
            return;
        }
        if (maximumbettingamount > 0 && pointsValue > maximumbettingamount) {
            edtPoints.setError("Maximum betting amount is " + maximumbettingamount);
            return;
        }

        // Clear old pannas before generating new ones
        betListAdapter.clearBets();
        
        List<String> generatedPannas = generateDpPannasFromDigits(digitsInput);
        if (generatedPannas.isEmpty()) {
            Toast.makeText(getContext(), "No valid DP pannas generated", Toast.LENGTH_SHORT).show();
            updateSummary();
            updateSubmitButton();
            return;
        }

        int addedCount = 0;
        String sessionType = bettype;

        for (String panna : generatedPannas) {
            DPMotorBetItem betItem = new DPMotorBetItem(panna, String.valueOf(pointsValue), sessionType);
            betListAdapter.addBet(betItem);
            addedCount++;
        }

        if (addedCount > 0) {
            Toast.makeText(getContext(), "Added " + addedCount + " pannas to bet list", Toast.LENGTH_SHORT).show();
        }

        updateSummary();
        updateSubmitButton();
    }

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

    private void updateSubmitButton() {
        boolean hasBets = betListAdapter.getTotalBids() > 0;
        if (submit != null) {
            submit.setEnabled(hasBets);
        }
    }

    private void submitBets() {
        if (betListAdapter.getTotalBids() == 0) {
            Toast.makeText(getContext(), "No bets to submit", Toast.LENGTH_SHORT).show();
            if (submit != null) submit.setEnabled(false);
            return;
        }

        int currentAmount = Integer.parseInt(HomePageActivity.wallet_amt);
        int totalPoints = betListAdapter.getTotalPoints();

        if (totalPoints > currentAmount) {
            Toast.makeText(getContext(), "Insufficient wallet balance", Toast.LENGTH_SHORT).show();
            if (submit != null) submit.setEnabled(true);
            return;
        }

        if (!bettingstatus.equalsIgnoreCase("Active")) {
            Toast.makeText(getActivity(), "Your betting has been deactivated. Please contact admin to reactivate", Toast.LENGTH_LONG).show();
            if (submit != null) submit.setEnabled(true);
            return;
        }

        placeBet();
    }

    private void placeBet() {
        try {
            JsonArray betsArray = new JsonArray();
            List<DPMotorBetItem> betList = betListAdapter.getBetList();

            for (DPMotorBetItem bet : betList) {
                JsonObject betObject = new JsonObject();
                betObject.addProperty("number", bet.getPanna());
                betObject.addProperty("amount", bet.getPoints());
                betObject.addProperty("type", bet.getType());
                betsArray.add(betObject);
            }

            JsonObject jsonObject = new JsonObject();
            jsonObject.add("openGame", betsArray);
            jsonObject.addProperty("MemberId", memberId);
            jsonObject.addProperty("MarketId", marketId);
            jsonObject.addProperty("GameId", "1");
            jsonObject.addProperty("GamechoiceId", gameChoiceId != null ? gameChoiceId : "11");
            jsonObject.addProperty("status", "Active");
            jsonObject.addProperty("MarketName", marketName);
            jsonObject.addProperty("GameName", gameName);
            jsonObject.addProperty("game_type", "DP_MOTOR");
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

    private void resetFields() {
        betListAdapter.clearBets();
        edtDigits.setText("");
        edtPoints.setText("");
        updateSummary();
        updateSubmitButton();
    }

    private List<String> generateDpPannasFromDigits(String digitsInput) {
        LinkedHashSet<String> pannas = new LinkedHashSet<>();
        if (digitsInput == null || digitsInput.trim().isEmpty()) {
            return new ArrayList<>();
        }

        Set<Character> digitSet = new LinkedHashSet<>();
        for (char c : digitsInput.toCharArray()) {
            if (Character.isDigit(c)) {
                digitSet.add(c);
            }
        }

        if (digitSet.size() < 2) {
            return new ArrayList<>();
        }

        List<Character> digits = new ArrayList<>(digitSet);
        Collections.sort(digits);

        for (int i = 0; i < digits.size(); i++) {
            char sameDigit = digits.get(i);
            for (int j = 0; j < digits.size(); j++) {
                char diffDigit = digits.get(j);
                if (sameDigit == diffDigit) continue;
                char[] combo = new char[]{sameDigit, sameDigit, diffDigit};
                Arrays.sort(combo);
                String panna = new String(combo);
                if (PattiValidator.isDP(panna)) {
                    pannas.add(panna);
                }
            }
        }

        return new ArrayList<>(pannas);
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
        if (v.getId() == R.id.btnGenerateDPPannas) {
            generateAndAddPannas();
        } else if (v.getId() == R.id.submitDPMotor) {
            if (v.isEnabled()) {
                v.setEnabled(false);
                submitBets();
            }
        } else if (v.getId() == R.id.successBtnDPMotor) {
            successCard.setVisibility(View.GONE);
            getActivity().finish();
        }
    }
}

