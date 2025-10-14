package com.kalyan786.NavigationPackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.kalyan786.Activity.HomePageActivity;
import com.kalyan786.Classes.ProgressBar;
import com.kalyan786.Connection.ApiConfig;
import com.kalyan786.Connection.AppConfig;
import com.kalyan786.Models.AdminDetaisModel;
import com.kalyan786.Models.DataResponse;
import com.kalyan786.Mvvm.DataViewModel;
import com.kalyan786.Mvvm.FetchDataRepository;
import com.kalyan786.R;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WithdrawPointsFragment extends Fragment implements View.OnClickListener
{
    View view;
    EditText edt_withdrawPoints;
    String withdrawAmountString;
    String memberId;
    MaterialButton withdrawBtn;
    RelativeLayout parentRelativeLayout;
    LinearLayout childRelativeLayout;
    Button okay;
    ProgressBar progressBar;
    DataViewModel mainViewModel;
    TextView txt_minamount;
    RelativeLayout layout;
    int minimumwithdrwalamt=0,maximumwithdrawalamount=0;
    boolean iswithdrawalenabled=false;
    TextView withdrawTxttime;
    TextView marqueeWithdrawText;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        view = inflater.inflate(R.layout.fragment_withdraw_points, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", Context.MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        init();
        mutablelivedata();
        return view;
    }

    private void init()
    {
        HomePageActivity.isHomeFragment = false;
        progressBar = new ProgressBar(getActivity());
        edt_withdrawPoints = view.findViewById(R.id.edt_withdrawPoints);
        txt_minamount = view.findViewById(R.id.txt_minamount);

        withdrawBtn = view.findViewById(R.id.withdrawBtn);
        withdrawTxttime = view.findViewById(R.id.withdrawTxttime);
        marqueeWithdrawText = view.findViewById(R.id.marqueeWithdrawText);
        withdrawBtn.setOnClickListener(this);
        childRelativeLayout = view.findViewById(R.id.childRelativeLayout);
        parentRelativeLayout = view.findViewById(R.id.parentRelativeLayout);
        okay = view.findViewById(R.id.succesBtnWithdraw);
        layout = view.findViewById(R.id.layout);
        layout.setOnClickListener(this);
    }

    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        
        // Trigger API call to get admin details
        FetchDataRepository.getAdminDetailsall();
        
        mainViewModel.getAdminDetailsall().observe(getActivity(), new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels)
            {
                if(adminDetaisModels!=null)
                {
                    if(adminDetaisModels.size()>0)
                    {
                        try
                        {
                            minimumwithdrwalamt=Integer.parseInt(adminDetaisModels.get(0).getMin_withdreal_rate());
                            maximumwithdrawalamount=Integer.parseInt(adminDetaisModels.get(0).getMax_withdrawal_rate());
                            txt_minamount.setText("Minimum Withdrawal Amount \u20B9"+minimumwithdrwalamt);
                            iswithdrawalenabled=adminDetaisModels.get(0).isIswithdrwaltenable();
                            withdrawTxttime.setText("Withdrawal time: "+adminDetaisModels.get(0).getWithdrwalOpenTime()+" to "+adminDetaisModels.get(0).getWithdrwalCloseTime());
                            
                            // Create marquee text with English and Hindi
                            String openTime = adminDetaisModels.get(0).getWithdrwalOpenTime();
                            String closeTime = adminDetaisModels.get(0).getWithdrwalCloseTime();
                            String marqueeText = "Note: Withdrawals are allowed only between " + openTime + " and " + closeTime + " | नोट: निकासी केवल " + openTime + " से " + closeTime + " तक की अनुमति है";
                            marqueeWithdrawText.setText(marqueeText);
                            
                            // Start marquee animation
                            marqueeWithdrawText.setSelected(true);
                        }
                        catch (Exception e)
                        {
                            // Set default text if there's an error
                            marqueeWithdrawText.setText("Note: Withdrawal time information is not available");
                            withdrawTxttime.setText("Withdrawal time: Not available");
                        }
                    }
                    else
                    {
                        // Set default text if no data
                        marqueeWithdrawText.setText("Note: Withdrawal time information is not available");
                        withdrawTxttime.setText("Withdrawal time: Not available");
                    }
                }
                else
                {
                    // Set default text if null data
                    marqueeWithdrawText.setText("Note: Withdrawal time information is not available");
                    withdrawTxttime.setText("Withdrawal time: Not available");
                }
            }
        });
    }

    private void sendRequest()
    {
        withdrawAmountString = edt_withdrawPoints.getText().toString().trim();
        if (withdrawAmountString.isEmpty()) {
            edt_withdrawPoints.setError("Please Enter Points");
        }
        else if (!iswithdrawalenabled) {
            Toast.makeText(getActivity(),"You can not withdrawal this time.Please try on withdrawal time",Toast.LENGTH_LONG).show();
        }
       else if (Integer.parseInt(withdrawAmountString)<minimumwithdrwalamt) {
            edt_withdrawPoints.setError("Minimum Withdrawal points "+minimumwithdrwalamt);
        }
        else if (Integer.parseInt(withdrawAmountString)>maximumwithdrawalamount) {
            edt_withdrawPoints.setError("Maximum Withdrawal points "+maximumwithdrawalamount);
        }
        else {
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.withdrawPointRequest(memberId, withdrawAmountString);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()) {
                        String status = response.body().getStatus();
                        String newAmount = response.body().getNewWalletAmount();
                        if (status.equalsIgnoreCase("Processing")) {
                            Toast.makeText(getContext(), "Request Successfully Send", Toast.LENGTH_SHORT).show();
                            childRelativeLayout.setVisibility(View.GONE);
                            parentRelativeLayout.setVisibility(View.VISIBLE);
                            okay.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    startActivity(new Intent(getContext(), HomePageActivity.class));

//                                    parentRelativeLayout.setVisibility(View.GONE);
//                                    edt_withdrawPoints.setText("");
//                                    childRelativeLayout.setVisibility(View.VISIBLE);
                                }
                            });
                        } else if (status.equalsIgnoreCase("Low Wallet Balance")) {
                            Toast.makeText(getContext(), "Insufficient Fund In Wallet", Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(getContext(), "Can't Not Send Request", Toast.LENGTH_SHORT).show();
                        }
                    }
                    progressBar.hideDiaolg();
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                }
            });
        }
    }

    private void hideInputMethod() {
        InputMethodManager imm = (InputMethodManager) getActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(view.findViewById(android.R.id.content).getWindowToken(), 0);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.withdrawBtn) {
//                withdrawAmountString = edt_withdrawPoints.getEditText().getText().toString().trim();
//                int enteredAmount = 0;
//                enteredAmount = Integer.parseInt(withdrawAmountString);
//                if (enteredAmount >= 500) {
            sendRequest();
            closeKeyboard();
//                } else {
//                    Toast.makeText(getContext(), "You Can Withdraw minimum 500", Toast.LENGTH_SHORT).show();
//                }
        } else if (v.getId() == R.id.layout) {
            // Do nothing
        }
    }

    private void closeKeyboard()
    {
        InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(view.getWindowToken(),0);
    }

}

