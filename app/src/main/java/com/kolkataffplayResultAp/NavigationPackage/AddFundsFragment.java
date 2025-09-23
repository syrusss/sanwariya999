package com.kolkataffplayResultAp.NavigationPackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.AdminDetaisModel;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.RoomDatabase.ProfileDetailListTable;
import com.kolkataffplayResultAp.RoomDatabase.RoomViewModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.app.Activity.RESULT_OK;
import static android.content.Context.MODE_PRIVATE;

public class AddFundsFragment extends Fragment implements View.OnClickListener {

    View view;
    private TextView payButton;
    private EditText fieldAmount;
    private TextView quick500, quick1000, quick2000, quick5000;
    String memberId;
    String transactionId;
    String amount;
    float f;
    LinearLayout layout;
    ProgressBar progressBar;
    CardView success;
    AppCompatButton btnSuccess;
    RelativeLayout relativeLayout;
    Double i;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    String whatsappNumber;
    TextView txtWalletBalance;
    int minimumdepositamount=0,maximumdepositamount=0;
    TextView txt_minamount;
    LinearLayout layoutGoogle,layoutPhonepe,layoutPaytm,layoutOther;
    int type=0;
    TextView txt_othernote,txt_paytmnote,txt_phonepenote,txt_googlepaynote;
    String paytm_upi,phonpe_upi,googlepay_upi,other_upi;
    String paymenttype="";

    RadioGroup radiogropPaymetMode;
    RadioButton radioGooglePay, radioPhonePe,radioOther;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_add_funds, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        initViews();
        mutablelivedata();

        return view;
    }

    private void initViews() {
        HomePageActivity.isHomeFragment = false;
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        relativeLayout = view.findViewById(R.id.addMoneytopLayout);
        txtWalletBalance = view.findViewById(R.id.txtWalletBalance);

        progressBar = new ProgressBar(getActivity());
        payButton = view.findViewById(R.id.addmoney);
        fieldAmount = view.findViewById(R.id.wallet_amount_add);
        quick500 = view.findViewById(R.id.quick_500);
        quick1000 = view.findViewById(R.id.quick_1000);
        quick2000 = view.findViewById(R.id.quick_2000);
        quick5000 = view.findViewById(R.id.quick_5000);
        success = view.findViewById(R.id.successAddmoneyCard);
        btnSuccess = view.findViewById(R.id.successAddMoneyBtn);
        btnSuccess.setOnClickListener(this::onClick);
        txt_minamount=view.findViewById(R.id.txt_minamount);
        layout=view.findViewById(R.id.layout_addFunds);
        success.setVisibility(View.GONE);
        payButton.setOnClickListener(this::onClick);
        View.OnClickListener quickFill = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String value = ((TextView) v).getText().toString();
                fieldAmount.setText(value);
            }
        };
        if (quick500 != null) quick500.setOnClickListener(quickFill);
        if (quick1000 != null) quick1000.setOnClickListener(quickFill);
        if (quick2000 != null) quick2000.setOnClickListener(quickFill);
        if (quick5000 != null) quick5000.setOnClickListener(quickFill);
        relativeLayout.setOnClickListener(this);

        radiogropPaymetMode = view.findViewById(R.id.radiogropPaymetMode);
        radioGooglePay = view.findViewById(R.id.radioGooglePay);
        radioPhonePe = view.findViewById(R.id.radioPhonePe);
        radioOther = view.findViewById(R.id.radioOther);

        radiogropPaymetMode.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (group.getCheckedRadioButtonId() == R.id.radioGooglePay) {
                    type=1;
                }
                else if (group.getCheckedRadioButtonId() == R.id.radioPhonePe)  {
                    type=2;
                }
                else if (group.getCheckedRadioButtonId() == R.id.radioOther)  {
                    type=4;
                }
            }
        });

        txt_othernote = view.findViewById(R.id.txt_othernote);
        txt_paytmnote = view.findViewById(R.id.txt_paytmnote);
        txt_phonepenote =view.findViewById(R.id.txt_phonepenote);
        txt_googlepaynote = view.findViewById(R.id.txt_googlepaynote);

        layoutGoogle=view.findViewById(R.id.layoutGoogle);
        layoutGoogle.setOnClickListener(this::onClick);

        layoutPhonepe=view.findViewById(R.id.layoutPhonepe);
        layoutPhonepe.setOnClickListener(this::onClick);

        layoutPaytm=view.findViewById(R.id.layoutPaytm);
        layoutPaytm.setOnClickListener(this::onClick);

        layoutOther=view.findViewById(R.id.layoutOther);
        layoutOther.setOnClickListener(this::onClick);

        payButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                amount = fieldAmount.getText().toString().trim();
                if (!amount.isEmpty()) {
                    if (Integer.parseInt(amount) < minimumdepositamount) {
                        Toast.makeText(getContext(), "Minimum Deposit Amount is \u20B9"+minimumdepositamount, Toast.LENGTH_SHORT).show();
                    }
                    else if (Integer.parseInt(amount) > maximumdepositamount) {
                        Toast.makeText(getContext(), "Maximum Deposit Amount is \u20B9"+maximumdepositamount, Toast.LENGTH_SHORT).show();
                    }
                    else {
                        tranId();
                    }
                } else {
                    fieldAmount.setError("enter amount");
                }
            }
        });
    }

    public void mutablelivedata() {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.getAdminDetailsall().observe(getActivity(), new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels) {
                if(adminDetaisModels!=null) {
                    if(adminDetaisModels.size()>0) {
                        try {
                            minimumdepositamount=Integer.parseInt(adminDetaisModels.get(0).getMin_deposit_rate());
                            maximumdepositamount=Integer.parseInt(adminDetaisModels.get(0).getMax_deposite_rate());
                            paytm_upi=adminDetaisModels.get(0).getPaytm_upiid();
                            phonpe_upi=adminDetaisModels.get(0).getPhonpe_upiid();
                            googlepay_upi=adminDetaisModels.get(0).getGooglepay_upiid();
                            other_upi=adminDetaisModels.get(0).getOtherupi_id();

                            if (txt_googlepaynote != null) {
                                txt_googlepaynote.setText(adminDetaisModels.get(0).getGoogle_paynote());
                            }
                            if (txt_paytmnote != null) {
                                txt_paytmnote.setText(adminDetaisModels.get(0).getPaytm_upinote());
                            }
                            if (txt_phonepenote != null) {
                                txt_phonepenote.setText(adminDetaisModels.get(0).getPhonepe_upinote());
                            }
                            if (txt_othernote != null) {
                                txt_othernote.setText(adminDetaisModels.get(0).getOther_paynote());
                            }

                            txt_minamount.setText("Minimum Deposit Amount \u20B9"+minimumdepositamount);
                            whatsappNumber = adminDetaisModels.get(0).getWhatsappNumber();
                        }
                        catch (Exception e) {
                            // Handle exception
                        }
                    }
                }
            }
        });

        mainViewModel.getwalletbalance().observe(getActivity(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                if (txtWalletBalance != null && s != null) {
                    txtWalletBalance.setText("\u20B9" + s);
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
                        HomePageActivity.wallet_amt = profileDetailListTables.get(0).getProfileDetailsModals().get(0).getMember_wallet_balance();
                        txtWalletBalance.setText("₹" + HomePageActivity.wallet_amt);
                    }
                }
            }
        });
    }

    // New UPI payment method replacing all EasyUpiPayment methods
    private void makeUpiPayment(String upiId, String name, String paymentType) {
        try {
            amount = fieldAmount.getText().toString().trim();
            i = Double.parseDouble(amount);
            String amt = String.valueOf(i);

            this.paymenttype = paymentType;

            Uri uri = Uri.parse("upi://pay").buildUpon()
                    .appendQueryParameter("pa", upiId)
                    .appendQueryParameter("pn", name)
                    .appendQueryParameter("tn", "Add money to wallet")
                    .appendQueryParameter("am", amt)
                    .appendQueryParameter("tid", transactionId)
                    .appendQueryParameter("cu", "INR")
                    .build();

            Intent upiPayIntent = new Intent(Intent.ACTION_VIEW);
            upiPayIntent.setData(uri);

            // Check if UPI app is available
            if (upiPayIntent.resolveActivity(getActivity().getPackageManager()) != null) {
                startActivityForResult(upiPayIntent, 1);
            } else {
                Toast.makeText(getActivity(), "No UPI app found", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getActivity(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // Handle UPI payment result
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1) {
            if (resultCode == RESULT_OK || resultCode == 11) {
                if (data != null) {
                    String response = data.getStringExtra("response");
                    Log.d("UPI Response", "Response: " + response);

                    if (response != null) {
                        if (response.toLowerCase().contains("success") || response.contains("00")) {
                            // Payment successful
                            addMoney();
                        } else if (response.toLowerCase().contains("submitted")) {
                            // Payment pending
                            toast("Payment Pending | Submitted");
                            addMoney(); // You might want to handle this differently
                        } else {
                            // Payment failed
                            toast("Payment Failed");
                        }
                    } else {
                        // Check transaction status from server if needed
                        toast("Payment status unknown. Please check your transaction history.");
                    }
                }
            } else {
                // User cancelled the payment
                toast("Payment Cancelled");
            }
        }
    }

    private void toast(String message) {
        Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
    }

    public void tranId() {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getTransectionId(memberId);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    progressBar.hideDiaolg();
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        transactionId = response.body().getTransection_id();
                        if (type==1) {
                            makeUpiPayment(googlepay_upi, HomePageActivity.adminName, "Google Pay");
                        }
                        else if (type==2) {
                            makeUpiPayment(phonpe_upi, HomePageActivity.adminName, "PhonePe");
                        }
                        else if (type==3) {
                            makeUpiPayment(paytm_upi, HomePageActivity.adminName, "Paytm");
                        }
                        else if (type==4) {
                            makeUpiPayment(other_upi, HomePageActivity.adminName, "Other");
                        }
                    } else {
                        Toast.makeText(getActivity(), "Network Error", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getActivity(), "Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
            }
        });
    }

    public void addMoney() {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.addMoneyInfo(memberId, amount, transactionId, paymenttype);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                progressBar.hideDiaolg();
                if (response.isSuccessful()) {
                    String status = response.body().getStatus();
                    String message = response.body().getMessage();

                    layout.setVisibility(View.GONE);
                    success.setVisibility(View.VISIBLE);

                    btnSuccess.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            success.setVisibility(View.GONE);
                            startActivity(new Intent(getActivity(), HomePageActivity.class));
                        }
                    });

                    if (status.equalsIgnoreCase("success")) {
                        Toast.makeText(getContext(), "Add Money Request has been successfully sent", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
            }
        });
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.successAddMoneyBtn) {
            success.setVisibility(View.GONE);
            startActivity(new Intent(getActivity(), HomePageActivity.class));
        } else if (v.getId() == R.id.addmoney) {
            amount = fieldAmount.getText().toString().trim();
            if (!amount.isEmpty()) {
                if (Integer.parseInt(amount) < minimumdepositamount) {
                    Toast.makeText(getContext(), "Minimum Deposit Amount is \u20B9"+minimumdepositamount, Toast.LENGTH_SHORT).show();
                }
                else if (Integer.parseInt(amount) > maximumdepositamount) {
                    Toast.makeText(getContext(), "Maximum Deposit Amount is \u20B9"+maximumdepositamount, Toast.LENGTH_SHORT).show();
                }
                else {
                    tranId();
                }
            } else {
                fieldAmount.setError("enter amount");
            }
        } else if (v.getId() == R.id.layoutGoogle) {
            type=1;
            amount = fieldAmount.getText().toString().trim();
            if (!amount.isEmpty()) {
                if (Integer.parseInt(amount) < minimumdepositamount) {
                    Toast.makeText(getContext(), "Minimum Deposit Amount is \u20B9"+minimumdepositamount, Toast.LENGTH_SHORT).show();
                }
                else if (Integer.parseInt(amount) > maximumdepositamount) {
                    Toast.makeText(getContext(), "Maximum Deposit Amount is \u20B9"+maximumdepositamount, Toast.LENGTH_SHORT).show();
                }
                else {
                    tranId();
                }
            } else {
                fieldAmount.setError("enter amount");
            }
        } else if (v.getId() == R.id.layoutPhonepe) {
            type=2;
            amount = fieldAmount.getText().toString().trim();
            if (!amount.isEmpty()) {
                if (Integer.parseInt(amount) < minimumdepositamount) {
                    Toast.makeText(getContext(), "Minimum Deposit Amount is \u20B9"+minimumdepositamount, Toast.LENGTH_SHORT).show();
                }
                else if (Integer.parseInt(amount) > maximumdepositamount) {
                    Toast.makeText(getContext(), "Maximum Deposit Amount is \u20B9"+maximumdepositamount, Toast.LENGTH_SHORT).show();
                }
                else {
                    tranId();
                }
            } else {
                fieldAmount.setError("enter amount");
            }
        } else if (v.getId() == R.id.layoutPaytm) {
            type=3;
            amount = fieldAmount.getText().toString().trim();
            if (!amount.isEmpty()) {
                if (Integer.parseInt(amount) < minimumdepositamount) {
                    Toast.makeText(getContext(), "Minimum Deposit Amount is \u20B9"+minimumdepositamount, Toast.LENGTH_SHORT).show();
                }
                else if (Integer.parseInt(amount) > maximumdepositamount) {
                    Toast.makeText(getContext(), "Maximum Deposit Amount is \u20B9"+maximumdepositamount, Toast.LENGTH_SHORT).show();
                }
                else {
                    tranId();
                }
            } else {
                fieldAmount.setError("enter amount");
            }
        } else if (v.getId() == R.id.layoutOther) {
            type=4;
            amount = fieldAmount.getText().toString().trim();
            if (!amount.isEmpty()) {
                if (Integer.parseInt(amount) < minimumdepositamount) {
                    Toast.makeText(getContext(), "Minimum Deposit Amount is \u20B9"+minimumdepositamount, Toast.LENGTH_SHORT).show();
                }
                else if (Integer.parseInt(amount) > maximumdepositamount) {
                    Toast.makeText(getContext(), "Maximum Deposit Amount is \u20B9"+maximumdepositamount, Toast.LENGTH_SHORT).show();
                }
                else {
                    tranId();
                }
            } else {
                fieldAmount.setError("enter amount");
            }
        }
    }
}
