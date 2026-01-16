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

import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.AdapterClasses.NumberListAdapter;
import com.sanwariya999.AdapterClasses.NumberListAdapterSecond;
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

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;
import static com.sanwariya999.Activity.HomePageActivity.wallet_amt;


public class HalfSangamFragment extends Fragment implements View.OnClickListener
{

    String marketId, gameId, gameChoiceId, marketName, marketStatus;
    RelativeLayout halfSangamOpenLayout, halfSangamCloseLayout;
    String memberId;
    String bettype = "";
    RadioButton open, close;
    String number1,number2,number3,number4;
    String points1="",points2;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    RadioGroup radioGroupHalfSangam;
    public  TextView wallet_balanceToolbar;
    TextView toolbarTitle;
    CardView successHalfSangamBat;
    Button succesBtnHalfSangam;
    Dialog dialog;
    String number = "";
    String gameName="Half Sangam";
    String status;
    MediaPlayer mediaPlayer;
    //open
    TextView HalfSangamOpenDigite, HalfSangmaClosePana, halfSangamOpenBtn;
    EditText halfSangamOpenPoints;
    ImageView successIconWithdraw;
    //close
    TextView HalfSangamCloseDigite, HalfSangmaOpenPana, halfCloseSangamBtn,todayDateHalfSangam, openGameTotalAmount, submitHalfSangam;
    EditText halfSangamClosePoints;

    ImageView titleicon;
    View view;
    int edttype;
    ProgressBar progressBar;
    private int minimumbettingamount=0;
    List<GameNumberModel> gameNumberModels = new ArrayList<>();
    List<GameNumberModel> gameNumberModels2 = new ArrayList<>();
    RecyclerView searchListRecycler;
    NumberListAdapterSecond numberListAdapterSecond;
    NumberListAdapter numberListAdapter;
    int type;
    LinearLayout parentHalfSangam;
    int maximumbettingamount=0;
    String bettingstatus="";
    View.OnClickListener onClickListener;
    CardView footerCardView;
    public HalfSangamFragment(String marketId, String gameId, String gameChoiceId, String marketName, String marketStatus)
    {
        this.marketId = marketId;
        this.gameId = gameId;
        this.gameChoiceId = gameChoiceId;
        this.marketName = marketName;
        this.marketStatus = marketStatus;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        view = inflater.inflate(R.layout.fragment_half_sangam, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        onClickListener = this;
        init();
        wireAmountUpdater();
        mutablelivedata();

        Calendar calendar = Calendar.getInstance();
        String currnetDate = DateFormat.getDateInstance(DateFormat.FULL).format(calendar.getTime());
        todayDateHalfSangam.setText(currnetDate);
        return view;
    }

    public void init()
    {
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
        parentHalfSangam= view.findViewById(R.id.parentHalfSangam);
        successIconWithdraw= view.findViewById(R.id.successIconWithdraw);
        progressBar = new ProgressBar(getActivity());
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        radioGroupHalfSangam = view.findViewById(R.id.radioGroupHalfSangam);
        open = view.findViewById(R.id.radioBtnOpnHalfSangam);
        close = view.findViewById(R.id.radioBtnCloseHalfSangam);
        todayDateHalfSangam =view.findViewById(R.id.todayDateHalfSangam);
        //success card
        successHalfSangamBat = view.findViewById(R.id.successHalfSangamBat);
        succesBtnHalfSangam = view.findViewById(R.id.succesBtnHalfSangam);

        halfSangamOpenLayout = view.findViewById(R.id.halfSangamOpenLayout);
        halfSangamCloseLayout = view.findViewById(R.id.halfSangamCloseLayout);
        //open
        HalfSangamOpenDigite = view.findViewById(R.id.HalfSangamOpenDigite);
        HalfSangmaClosePana = view.findViewById(R.id.HalfSangmaClosePana);
        halfSangamOpenBtn = view.findViewById(R.id.halfSangamOpenBtn);
        halfSangamOpenPoints = view.findViewById(R.id.halfSangamOpenPoints);

        //close
        HalfSangamCloseDigite = view.findViewById(R.id.HalfSangamCloseDigite);
        HalfSangmaOpenPana = view.findViewById(R.id.HalfSangmaOpenPana);
        halfCloseSangamBtn = view.findViewById(R.id.halfCloseSangamBtn);
        halfSangamClosePoints = view.findViewById(R.id.halfSangamClosePoints);
        openGameTotalAmount = view.findViewById(R.id.openGameTotalAmount);
        submitHalfSangam = view.findViewById(R.id.submitHalfSangam);

        //onclick listener open
        HalfSangamOpenDigite.setOnClickListener(this);
        HalfSangmaClosePana.setOnClickListener(this);
        // hidden button; use bottom bar submit instead

        //onclick listener close
        HalfSangamCloseDigite.setOnClickListener(this);
        HalfSangmaOpenPana.setOnClickListener(this);
        // hidden button; use bottom bar submit instead
        submitHalfSangam.setOnClickListener(this);
//        titleicon = view.findViewById(R.id.titleicon);
        radioGroupHalfSangam.setSelected(true);
//        Glide.with(getActivity()).load(AppConfig.BASE_URL + ReplaceActivity.gameicon).into(titleicon);
        succesBtnHalfSangam.setOnClickListener(this);

        // default Open selected and visible
        open.setChecked(true);
        halfSangamOpenLayout.setVisibility(View.VISIBLE);
        halfSangamCloseLayout.setVisibility(View.GONE);
        bettype = "Open";
        applyRadioStyles();
        radioGroupHalfSangam.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId)
            {
                if (group.getCheckedRadioButtonId() == R.id.radioBtnOpnHalfSangam)
                {
                    bettype = "Open";
                    halfSangamOpenLayout.setVisibility(View.VISIBLE);
                    halfSangamCloseLayout.setVisibility(View.GONE);
                }
                else
                {
                    bettype = "Close";
                    halfSangamOpenLayout.setVisibility(View.GONE);
                    halfSangamCloseLayout.setVisibility(View.VISIBLE);
                }
                applyRadioStyles();
            }
        });
        footerCardView = view.findViewById(R.id.footerCardView);
    }

    private void applyRadioStyles() {
        try {
            boolean isOpen = open != null && open.isChecked();
            if (open != null)
                open.setBackgroundResource(isOpen ? R.drawable.modern_radio_button_selected : R.drawable.modern_radio_button_unselected);
            if (close != null)
                close.setBackgroundResource(close.isChecked() ? R.drawable.modern_radio_button_selected : R.drawable.modern_radio_button_unselected);
            if (open != null)
                open.setTextColor(isOpen ? Color.parseColor("#DC2626") : Color.parseColor("#95A5A6"));
            if (close != null)
                close.setTextColor(close.isChecked() ? Color.parseColor("#DC2626") : Color.parseColor("#95A5A6"));
        } catch (Exception ignored) {}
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
                }

            }
        });
        mainViewModel.getsinglepana().observe(getViewLifecycleOwner(), new Observer<List<GameNumberModel>>() {
            @Override
            public void onChanged(List<GameNumberModel> gameNumberModels1) {
                if(gameNumberModels2!=null)
                {
                    gameNumberModels2=gameNumberModels1;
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
    public void roomdatabase()
    {
        noteViewModel.getprofiledetailslist().observe(getActivity(), new Observer<List<ProfileDetailListTable>>() {
            @Override
            public void onChanged(List<ProfileDetailListTable> profileDetailListTables) {
                if (profileDetailListTables != null) {
                    if (profileDetailListTables.size() > 0) {
                        wallet_amt = profileDetailListTables.get(0).getProfileDetailsModals().get(0).getMember_wallet_balance();
                        wallet_balanceToolbar.setText(wallet_amt);

                    }
                }
            }
        });

    }

    public void singleValidation(String type)
    {
        points1 = halfSangamOpenPoints.getText().toString().trim();
        points1 = halfSangamClosePoints.getText().toString().trim();
        if (type.equalsIgnoreCase("open"))
        {
            //open
            number1 = HalfSangamOpenDigite.getText().toString().trim();
            number2 = HalfSangmaClosePana.getText().toString().trim();
            points1 = halfSangamOpenPoints.getText().toString().trim();
        }
        else if (type.equalsIgnoreCase("close"))
        {
            //close
            number1 = HalfSangamCloseDigite.getText().toString().trim();
            number2 = HalfSangmaOpenPana.getText().toString().trim();
            points1 = halfSangamClosePoints.getText().toString().trim();
        }
        int currentAmount = Integer.parseInt(HomePageActivity.wallet_amt);
        if (points1.isEmpty())
        {
            halfSangamOpenPoints.setError("Please enter amount");
        }
        else if (!bettingstatus.equalsIgnoreCase("Active"))
        {
            Toast.makeText(getActivity(),"You Betting has been deactivated.Please Contact Admin to reactivate your Betting",Toast.LENGTH_LONG).show();
        }
        else if (Integer.parseInt(points1) < minimumbettingamount)
        {
            Toast.makeText(getContext(), "Minimum betting amount is "+String.valueOf(minimumbettingamount), Toast.LENGTH_SHORT).show();
        }
        else if (Integer.parseInt(points1) > maximumbettingamount)
        {
            Toast.makeText(getContext(), "maximum betting amount is "+String.valueOf(maximumbettingamount), Toast.LENGTH_SHORT).show();
        }
        else if (number1.isEmpty())
        {
            Toast.makeText(getContext(), "Please select single digit number for betting", Toast.LENGTH_SHORT).show();
        }
        else if (number2.isEmpty())
        {
            Toast.makeText(getContext(), "Please select single pana number for betting", Toast.LENGTH_SHORT).show();
        }
        else {
            if (Integer.parseInt(points1) <= currentAmount) {

                betting("open");

            } else {
                Toast.makeText(getContext(), "Insufficient Amount Wallet", Toast.LENGTH_SHORT).show();
            }
        }
    }

    public void showDialog(int type)
    {
        dialog = new Dialog(getActivity());
        dialog.setContentView(R.layout.searchble_spinnerview_dialog);
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.show();
        EditText editText = dialog.findViewById(R.id.editSearch);
        TextView btn_ok=dialog.findViewById(R.id.btn_ok);
        btn_ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        RecyclerView listView = dialog.findViewById(R.id.searchList);
        
        // Set the appropriate list and adapter based on type
        if (type == 1 || type == 3) {
            // Open Digit or Close Digit - use gameNumberModels
            numberListAdapter = new NumberListAdapter(getActivity(), gameNumberModels, new ArrayList<>(), this::onClick);
        } else if (type == 2 || type == 4) {
            // Close Pana or Open Pana - use gameNumberModels2
            numberListAdapter = new NumberListAdapter(getActivity(), gameNumberModels2, new ArrayList<>(), this::onClick);
        }
        
        listView.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        listView.setAdapter(numberListAdapter);

        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                numberListAdapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void betting(String type)
    {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        // Set default choice_id for HalfSangam if not provided
        String choiceId = (gameChoiceId != null && !gameChoiceId.isEmpty()) ? gameChoiceId : "6";
        Call<DataResponse> call = apiConfig.sangamBat(memberId, marketId, marketName, gameName, gameId, choiceId, number1,number2, bettype, points1);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                progressBar.hideDiaolg();
                if (response.isSuccessful()) {
                    status = response.body().getStatus();
                    String message=response.body().getMessage();
                    if (status.equalsIgnoreCase("success")) {
//                        Glide.with(getActivity()).load(AppConfig.BASE_URL + ReplaceActivity.gameicon).into(successIconWithdraw);
                        Toast.makeText(getContext(), "Bet Confirmed Successfully", Toast.LENGTH_SHORT).show();
                        
                        successHalfSangamBat.setVisibility(View.VISIBLE);
                        parentHalfSangam.setVisibility(View.GONE);
                        if(footerCardView != null) footerCardView.setVisibility(View.GONE);
                        mutablelivedata();

                        mediaPlayer = MediaPlayer.create(getActivity(),R.raw.succes_sound);
                        mediaPlayer.start();
                    } else if (status.equalsIgnoreCase("Failure")) {
                        Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();
                    } else if (status.equalsIgnoreCase("Failure")) {
                        Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();
                    } else if (status.equalsIgnoreCase("Removed")) {
                        Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();
                    }
                    else if (status.equalsIgnoreCase("closed")) {
                        Toast.makeText(getContext(), "you can bet only on open time", Toast.LENGTH_LONG).show();
                    }
                }
            }
            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                progressBar.hideDiaolg();
                Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();

            }
        });
    }

    @Override
    public void onClick(View v)
    {
        if (v.getId() == R.id.HalfSangamOpenDigite) {
            type=1;
            showDialog(1);
        } else if (v.getId() == R.id.HalfSangmaClosePana) {
            type=2;
            showDialog(2);
        } else if (v.getId() == R.id.HalfSangamCloseDigite) {
            type=3;
            showDialog(3);
        } else if (v.getId() == R.id.HalfSangmaOpenPana) {
            type=4;
            showDialog(4);
        } else if (v.getId() == R.id.layout_Selection) {
            int pos=(Integer)v.getTag();
            String number = "";
            if (type == 1 || type == 3) {
                // Single digit selection
                if (type == 1) {
                    number = gameNumberModels.get(pos).getNumber();
                    HalfSangamOpenDigite.setText(number);
                    dialog.hide();
                } else if (type == 3) {
                    number = gameNumberModels.get(pos).getNumber();
                    HalfSangamCloseDigite.setText(number);
                    dialog.hide();
                }
            } else if (type == 2 || type == 4) {
                // Pana selection
                if (type == 2) {
                    number = gameNumberModels2.get(pos).getNumber();
                    HalfSangmaClosePana.setText(number);
                    dialog.hide();
                } else if (type == 4) {
                    number = gameNumberModels2.get(pos).getNumber();
                    HalfSangmaOpenPana.setText(number);
                    dialog.hide();
                }
            }
        } else if (v.getId() == R.id.okSingleDigit) {
            dialog.dismiss();
        } else if (v.getId() == R.id.submitHalfSangam) {
            if (radioGroupHalfSangam.getCheckedRadioButtonId() == R.id.radioBtnOpnHalfSangam) {
                singleValidation("Open");
            } else {
                singleValidation("Close");
            }
        } else if (v.getId() == R.id.succesBtnHalfSangam) {
            successHalfSangamBat.setVisibility(View.GONE);
            getActivity().finish();
            mediaPlayer.stop();
        }
    }

    private void wireAmountUpdater()
    {
        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                try {
                    String amountStr = s.toString();
                    if (amountStr.isEmpty()) {
                        openGameTotalAmount.setText("\u20B90/-");
                        return;
                    }
                    int amount = Integer.parseInt(amountStr);
                    openGameTotalAmount.setText("\u20B9" + amount + "/-");
                } catch (Exception e) {
                    openGameTotalAmount.setText("\u20B90/-");
                }
            }
        };
        halfSangamOpenPoints.addTextChangedListener(watcher);
        halfSangamClosePoints.addTextChangedListener(watcher);
    }

}

