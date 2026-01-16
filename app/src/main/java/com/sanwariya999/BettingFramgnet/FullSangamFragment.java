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
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import com.sanwariya999.Utility.GameNumberList;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;
import static com.sanwariya999.Activity.HomePageActivity.wallet_amt;


public class FullSangamFragment extends Fragment implements View.OnClickListener
{
    String marketId,gameId,gameChoiceId,marketName,marketStatus;
    View view;
    CardView successFullSangamBat;
    Button succesBtnFullSangam;
    public  TextView wallet_balanceToolbar;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    TextView toolbarTitle;
    String number1,number2;
    String points1;
    Dialog dialog;
    ArrayAdapter<String> adapter;
    String number = "";
    String edttype="";
    ImageView successIconWithdraw;
    MediaPlayer mediaPlayer;
    List<GameNumberModel> gameNumberModels = new ArrayList<>();
    List<GameNumberModel> gameNumberModels2 = new ArrayList<>();

    RecyclerView searchListRecycler;
    NumberListAdapter numberListAdapter;
    int type;

    String memberId;
    String status;
    String bettype="FullSangam";
    String gameName="FullSangam";
    TextView fullSangamOpenPana, fullSangmaClosePana, fullSangamBtn,todayDatefullSnagam, openGameTotalAmount, submitFullSangam;
    EditText fullSangamPoints;
    ImageView titleicon;
    ProgressBar progressBar;
    private int minimumbettingamount=0;
    int maximumbettingamount=0;
    String bettingstatus="";

    LinearLayout parentHalfSangam;
    CardView footerCardView;
    public FullSangamFragment(String marketId,String gameId, String gameChoiceId ,String marketName,String marketStatus)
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
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_full_sangam, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        init();
        wireAmountUpdater();
        singleDigite();
        mutablelivedata();

        Calendar calendar = Calendar.getInstance();
        String currnetDate = DateFormat.getDateInstance(DateFormat.FULL).format(calendar.getTime());
        todayDatefullSnagam.setText(currnetDate);
        return view;
    }

    public void init() {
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
        parentHalfSangam= view.findViewById(R.id.parentHalfSangam);
        //success card
        successFullSangamBat = view.findViewById(R.id.successFullSangamBat);
        succesBtnFullSangam = view.findViewById(R.id.succesBtnFullSangam);
        todayDatefullSnagam=view.findViewById(R.id.todayDatefullSnagam);
        //open
        fullSangamOpenPana = view.findViewById(R.id.fullSangamOpenPana);
        fullSangmaClosePana = view.findViewById(R.id.fullSangmaClosePana);
        fullSangamBtn = view.findViewById(R.id.fullSangamBtn);
        fullSangamPoints = view.findViewById(R.id.fullSangamPoints);
        successFullSangamBat = view.findViewById(R.id.successFullSangamBat);
        openGameTotalAmount = view.findViewById(R.id.openGameTotalAmount);
        submitFullSangam = view.findViewById(R.id.submitFullSangam);
        footerCardView = view.findViewById(R.id.footerCardView);

        //onclick listener
        fullSangamOpenPana.setOnClickListener(this);
        fullSangmaClosePana.setOnClickListener(this);
        // hidden; use bottom submit instead
        submitFullSangam.setOnClickListener(this);

        succesBtnFullSangam.setOnClickListener(this);
//        titleicon = view.findViewById(R.id.titleicon);
    }

    public void singleDigite() {
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getGameNumber();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        GameNumberList.setGameNumberList(response.body().getNumberList());
                    } else {
                        Toast.makeText(getActivity(), "List Can Not Fetch", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getActivity(), "Network Conneciton Failure", Toast.LENGTH_SHORT).show();
            }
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
                    }
                }
            }
        });
        mainViewModel.getsinglepana().observe(getViewLifecycleOwner(), new Observer<List<GameNumberModel>>() {
            @Override
            public void onChanged(List<GameNumberModel> gameNumberModels1) {
                if(gameNumberModels!=null)
                {
                    gameNumberModels=gameNumberModels1;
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


    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.fullSangamOpenPana) {
            type=1;
            showDialog();
        } else if (v.getId() == R.id.fullSangmaClosePana) {
            type=2;
            showDialog();
        } else if (v.getId() == R.id.submitFullSangam) {
            singleValidation();
        } else if (v.getId() == R.id.succesBtnFullSangam) {
            successFullSangamBat.setVisibility(View.GONE);
            getActivity().finish();
            mediaPlayer.stop();
        } else if (v.getId() == R.id.layout_Selection) {
            int pos =(Integer)v.getTag();
            String number = gameNumberModels.get(pos).getNumber();
            if (type == 1)
            {
                fullSangamOpenPana.setText(number);
                dialog.hide();
            }
            else if (type == 2)
            {
                fullSangmaClosePana.setText(number);
                dialog.hide();
            }
        }
    }

    private void wireAmountUpdater()
    {
        fullSangamPoints.addTextChangedListener(new TextWatcher() {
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
        });
    }

    public void showDialog()
    {
        dialog = new Dialog(getActivity());
        dialog.setContentView(R.layout.searchble_spinnerview_dialog);
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.show();
        EditText editText = dialog.findViewById(R.id.editSearch);
        TextView btn_ok = dialog.findViewById(R.id.btn_ok);
        btn_ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        searchListRecycler = dialog.findViewById(R.id.searchList);
        numberListAdapter = new NumberListAdapter(getActivity(), gameNumberModels, new ArrayList<>(), this::onClick);
        searchListRecycler.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL,false));
        searchListRecycler.setAdapter(numberListAdapter);

        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                numberListAdapter.getFilter().filter(s);
            }
        });
    }


    public void singleValidation()
    {
        int currentAmount = Integer.parseInt(HomePageActivity.wallet_amt);
        number1 = fullSangamOpenPana.getText().toString().trim();
        number2 = fullSangmaClosePana.getText().toString().trim();
        points1 = fullSangamPoints.getText().toString().trim();
        if (points1.isEmpty())
        {
            fullSangamPoints.setError("Please enter amount");
        }
        else if (!bettingstatus.equalsIgnoreCase("Active"))
        {
            Toast.makeText(getActivity(),"You Betting has been deactivated.Please Contact Admin to reactivate your Betting",Toast.LENGTH_LONG).show();
        }
        else if (Integer.parseInt(points1) < minimumbettingamount)
        {
            Toast.makeText(getContext(), "Minimum Betting Amt \u20B9"+minimumbettingamount, Toast.LENGTH_SHORT).show();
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
        else
        {
            if (Integer.parseInt(points1) <= currentAmount)
            {
                bettingFullSangam();
            }
            else
            {
                Toast.makeText(getContext(), "Insufficient Amount Wallet", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void bettingFullSangam()
    {
            //close
            number1 = fullSangamOpenPana.getText().toString().trim();
            number2 = fullSangmaClosePana.getText().toString().trim();
            points1 = fullSangamPoints.getText().toString().trim();
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        // Set default choice_id for FullSangam if not provided
        String choiceId = (gameChoiceId != null && !gameChoiceId.isEmpty()) ? gameChoiceId : "7";
        Call<DataResponse> call = apiConfig.sangamBat(memberId, marketId, marketName, gameName, gameId, choiceId, number1,number2, bettype, points1);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                progressBar.hideDiaolg();
                if (response.isSuccessful()) {
                    status = response.body().getStatus();
                    String message=response.body().getMessage();
                    if (status.equalsIgnoreCase("success"))
                    {
                        Toast.makeText(getContext(), "Bet Confirmed Successfully", Toast.LENGTH_SHORT).show();
                        
                        successFullSangamBat.setVisibility(View.VISIBLE);
                        parentHalfSangam.setVisibility(View.GONE);
                        if(footerCardView != null) footerCardView.setVisibility(View.GONE);
                        mutablelivedata();

                        mediaPlayer = MediaPlayer.create(getActivity(),R.raw.succes_sound);
                        mediaPlayer.start();
                    }
                    else if (status.equalsIgnoreCase("Failure"))
                    {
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

}

