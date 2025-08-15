package com.kolkataffplayResultAp.NavigationPackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.PaymentDetailsModel;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
public class ManageBankDetailsFragment extends Fragment {
    View view;
    EditText edt_HolderName, edt_AccountNumber, edt_ConfirmAccountNumber, edt_IFSCCode, edt_BankName, edt_BranchAddress;
    AppCompatButton btnSave;
    String status1 = "bank";
    String status;
    String memberId;
    SharedPreferences sharedPreferences;
    String nameString, acNumberString, conAccNumberString, ifscString, bankNameString, brachNameString;
    RelativeLayout layout;
    ProgressBar progressBar;
    DataViewModel mainViewModel;
    public  String paytmNumberString, googlePayNumString, phonePeNumString;
    public  String accountHolderNameString, accountNumberString, ifscCodeString, branchAddressString;
    public  List<PaymentDetailsModel> list1 = new ArrayList<>();
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_manage_bank_details, container, false);
        sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", Context.MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        progressBar = new ProgressBar(getActivity());
        init();
        mutablelivedata();
        return view;
    }

    public void init() {
        HomePageActivity.isHomeFragment = false;
        edt_HolderName = view.findViewById(R.id.edt_HolderName);
        edt_AccountNumber = view.findViewById(R.id.edt_AccountNumber);
        edt_ConfirmAccountNumber = view.findViewById(R.id.edt_ConfirmAccountNumber);
        edt_IFSCCode = view.findViewById(R.id.edt_IFSCCode);
        edt_BankName = view.findViewById(R.id.edt_BankName);
        edt_BranchAddress = view.findViewById(R.id.edt_BranchAddress);
        //set bank details existing users

        layout=view.findViewById(R.id.layout);
        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
        btnSave = view.findViewById(R.id.btnSave);
        //get all the string data
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validation();
            }
        });

    }


    private void updateBankDetails() {
        nameString = edt_HolderName.getText().toString().trim();
        acNumberString = edt_AccountNumber.getText().toString().trim();
        conAccNumberString = edt_ConfirmAccountNumber.getText().toString().trim();
        ifscString = edt_IFSCCode.getText().toString().trim();
        bankNameString = edt_BankName.getText().toString().trim();
        brachNameString = edt_BranchAddress.getText().toString().trim();
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.updateBankDetails(memberId, status1, nameString, acNumberString, ifscString, bankNameString, brachNameString);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("Banksuccess")) {
                        Toast.makeText(getContext(), "Bank Account Details Updated Successfully", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(getContext(), "Bank Account Con't Updated", Toast.LENGTH_SHORT).show();
                    }
                }
                progressBar.hideDiaolg();
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.showDialog();
            }
        });
    }
    
    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.fetchSavePaymentList().observe(getActivity(), new Observer<List<PaymentDetailsModel>>() {
            @Override
            public void onChanged(List<PaymentDetailsModel> paymentDetailsModels) {
                if (paymentDetailsModels != null) {
                    if (paymentDetailsModels.size() > 0) {
                        list1 = paymentDetailsModels;
                        paytmNumberString = paymentDetailsModels.get(0).getPaytmNum();
                        googlePayNumString = paymentDetailsModels.get(0).getGooglePayNum();
                        phonePeNumString = paymentDetailsModels.get(0).getPhonePayNum();
                        //member bank account account details
                        accountHolderNameString = paymentDetailsModels.get(0).getAccountHolderName();
                        accountNumberString = paymentDetailsModels.get(0).getAccountNum();
                        ifscCodeString = paymentDetailsModels.get(0).getIfscCode();
                        bankNameString = paymentDetailsModels.get(0).getBankName();
                        branchAddressString = paymentDetailsModels.get(0).getBranchName();
                        edt_HolderName.setText(accountHolderNameString);
                        edt_AccountNumber.setText(accountNumberString);
                        edt_ConfirmAccountNumber.setText(accountNumberString);
                        edt_IFSCCode.setText(ifscCodeString);
                        edt_BankName.setText(bankNameString);
                        edt_BranchAddress.setText(branchAddressString);
                    }
                }
            }
        });
    }

    private void validation() {
        nameString = edt_HolderName.getText().toString().trim();
        acNumberString = edt_AccountNumber.getText().toString().trim();
        conAccNumberString = edt_ConfirmAccountNumber.getText().toString().trim();
        ifscString = edt_IFSCCode.getText().toString().trim();
        bankNameString = edt_BankName.getText().toString().trim();
        brachNameString = edt_BranchAddress.getText().toString().trim();

        if (nameString.isEmpty()) {
            edt_HolderName.setError("Please Enter Name");
        } else if (acNumberString.isEmpty()) {
            edt_AccountNumber.setError("Please Enter Account Number");
        } else if (acNumberString.length() <= 9) {
            Toast.makeText(getContext(), "Enter Valid Account Number", Toast.LENGTH_SHORT).show();
        } else if (conAccNumberString.isEmpty()) {
            edt_ConfirmAccountNumber.setError("Please Enter Confirm Account Number");
        } else if (conAccNumberString.length() <= 9) {
            Toast.makeText(getContext(), "Enter Valid Confirm Account Number", Toast.LENGTH_SHORT).show();
        } else if (ifscString.isEmpty()) {
            edt_IFSCCode.setError("Please Enter IFSC Code");
        }
//        else if(ifscString.length() == 11){Toast.makeText(getContext(), "Please Enter Valid IFSC Code", Toast.LENGTH_SHORT).show(); }
        else if (bankNameString.isEmpty()) {
            edt_BankName.setError("Please Enter Bank Name");
        } else if (brachNameString.isEmpty()) {
            edt_BranchAddress.setError("Please Enter Branch Name");
        } else if (!acNumberString.equalsIgnoreCase(conAccNumberString)) {
            Toast.makeText(getContext(), "Account Num And Confirm Account Num Can't Match", Toast.LENGTH_SHORT).show();
        } else {
            updateBankDetails();
        }
    }
}
