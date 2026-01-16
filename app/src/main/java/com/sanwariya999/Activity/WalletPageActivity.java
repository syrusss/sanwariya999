package com.sanwariya999.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.sanwariya999.AdapterClasses.TransectionHistoryAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.PaymentDetailsModel;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.Models.TransectionHistoryModel;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.NavigationPackage.HomeFragment;
import com.sanwariya999.R;
import com.sanwariya999.RoomDatabase.ProfileDetailListTable;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WalletPageActivity extends AppCompatActivity implements View.OnClickListener {

 LinearLayout layout_addFunds,layout_wallethistory,layout_bank
              ;
TextView layout_transfer,layout_withdraw;
LinearLayout layout_phonepe,layout_paytm,layout_googlepay;
    TextView wallet_balanceToolbar;
    Toolbar toolbar;
    String status1;
    DataViewModel mainViewModel;
    RecyclerView recyclerView;
    TransectionHistoryAdapter adapter;
    LinearLayoutManager llm;
    List<TransectionHistoryModel> list = new ArrayList<>();
    ProgressBar progressBar;
    String status;
    String memberId;
    View view;
    Dialog dialogPhonePe;
    RelativeLayout wallet;
    TextView txt,txtWalletBlnc,btnCancel,phonePeSaveBtn;
    EditText phonePeEdit;
    String phonePayNumString;
    int Type =0;

    String paytm="",phonepe="",googlepay="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallet_page);
        SharedPreferences sharedPreferences = this.getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        
        // Enable screenshot restriction for wallet security
        enableScreenshotRestriction();
        
        init();
    }
    public void init()
    {
        progressBar = new ProgressBar(this);
        recyclerView = findViewById(R.id.transectionHistoryRecycler);
        txtWalletBlnc=findViewById(R.id.txtWalletBlnc);
        txt = findViewById(R.id.txt_history); // Initialize txt variable
        
        // Initialize visibility states
        if (recyclerView != null) {
            recyclerView.setVisibility(View.GONE);
        }
        if (txt != null) {
            txt.setVisibility(View.GONE);
        }
        
        getListWinningHistory();
        finds();
        mutablelivedata();
    }
    private void getListWinningHistory()
    {
        if (memberId == null || memberId.isEmpty()) {
            Toast.makeText(this, "User not logged in properly", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.GetTransactionHistory(memberId);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()){
                    progressBar.hideDiaolg();
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")){
                        list = response.body().getTransectionHistoryList();
                        // Check if list is null or empty
                        if (list != null && !list.isEmpty()) {
                            llm = new LinearLayoutManager(WalletPageActivity.this);
                            recyclerView.setLayoutManager(llm);
                            adapter = new TransectionHistoryAdapter(getApplicationContext(),list);
                            recyclerView.setAdapter(adapter);
                            adapter.notifyDataSetChanged();
                            recyclerView.setVisibility(View.VISIBLE);
                            if (txt != null) {
                                txt.setVisibility(View.GONE);
                            }
                        } else {
                            // Show "no transactions" message when list is empty
                            if (txt != null) {
                                txt.setText(getString(R.string.msg_no_any_transactions));
                                txt.setVisibility(View.VISIBLE);
                            }
                            recyclerView.setVisibility(View.GONE);
                        }
                    }
                    else {
                        if (txt != null) {
                            txt.setText(getString(R.string.msg_no_any_transactions));
                            txt.setVisibility(View.VISIBLE);
                        }
                        recyclerView.setVisibility(View.GONE);
                    }
                } else {
                    progressBar.hideDiaolg();
                    if (txt != null) {
                        txt.setText(getString(R.string.msg_no_any_transactions));
                        txt.setVisibility(View.VISIBLE);
                    }
                    recyclerView.setVisibility(View.GONE);
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(WalletPageActivity.this, "Network Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
                if (txt != null) {
                    txt.setText(getString(R.string.msg_no_any_transactions));
                    txt.setVisibility(View.VISIBLE);
                }
                recyclerView.setVisibility(View.GONE);
            }
        });
    }
    public void finds()
    {
        layout_addFunds=findViewById(R.id.layout_addFunds);
        layout_withdraw=findViewById(R.id.layout_withdraw);
        layout_transfer=findViewById(R.id.layout_transfer);
        layout_wallethistory=findViewById(R.id.layout_wallethistory);
        layout_bank=findViewById(R.id.layout_bank);
        layout_paytm=findViewById(R.id.layout_paytm);
        layout_phonepe=findViewById(R.id.layout_phonepe);
        layout_googlepay=findViewById(R.id.layout_googlepay);

        layout_addFunds.setOnClickListener(this);
        layout_withdraw.setOnClickListener(this);
        layout_transfer.setOnClickListener(this);
        layout_wallethistory.setOnClickListener(this);
        layout_bank.setOnClickListener(this);
        layout_paytm.setOnClickListener(this);
        layout_phonepe.setOnClickListener(this);
        layout_googlepay.setOnClickListener(this);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        wallet= toolbar.findViewById(R.id.wallet);
        wallet.setOnClickListener(this);
        wallet.setVisibility(View.VISIBLE);
        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Wallet Details");
    }

    public void mutablelivedata() {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.profileDetails().observe(this, new Observer<List<ProfileDetailsModal>>() {
            @Override
            public void onChanged(List<ProfileDetailsModal> profileDetailsModals) {
                if (profileDetailsModals != null) {
                    if (profileDetailsModals.size() > 0) {
                        ProfileDetailListTable profileDetailListTable = new ProfileDetailListTable(profileDetailsModals);
//                        wallet_balanceToolbar.setText(profileDetailListTable.getProfileDetailsModals().get(0).getMember_wallet_balance());
                        txtWalletBlnc.setText("\u20B9" + profileDetailListTable.getProfileDetailsModals().get(0).getMember_wallet_balance());
                    }
                }
            }
        });
        mainViewModel.fetchSavePaymentList().observe(this, new Observer<List<PaymentDetailsModel>>() {
            @Override
            public void onChanged(List<PaymentDetailsModel> paymentDetailsModels) {
                if (paymentDetailsModels != null) {
                    if (paymentDetailsModels.size() > 0)
                    {
                        HomeFragment.paytmNumberString = paymentDetailsModels.get(0).getPaytmNum();
                        HomeFragment.phonePeNumString = paymentDetailsModels.get(0).getPhonePayNum();
                        HomeFragment.googlePayNumString = paymentDetailsModels.get(0).getGooglePayNum();
                    }
                }
            }
        });
    }


    public void showDialog()
    {

        dialogPhonePe = new Dialog(this);
        dialogPhonePe.setContentView(R.layout.add_payment_number);
        dialogPhonePe.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialogPhonePe.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialogPhonePe.getWindow().setGravity(Gravity.CENTER);
//        dialog.setCancelable(false);
        dialogPhonePe.show();
         phonePeEdit = dialogPhonePe.findViewById(R.id.phonePeEdit);
        if(Type== 1)
        {
            phonePeEdit.setText(HomeFragment.phonePeNumString);
        }
        else if(Type== 2)
        {
            phonePeEdit.setText(HomeFragment.paytmNumberString);
        }
        else if(Type== 3)
        {
            phonePeEdit.setText(HomeFragment.googlePayNumString);
        }
        btnCancel=dialogPhonePe.findViewById(R.id.btnCancel);
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogPhonePe.dismiss();
            }
        });

        phonePeSaveBtn = dialogPhonePe.findViewById(R.id.phonePeSaveBtn);
        phonePeSaveBtn.setOnClickListener(this);
    }
    private void updateno(String status,String mobileno) {
            if (memberId == null || memberId.isEmpty()) {
                Toast.makeText(this, "User not logged in properly", Toast.LENGTH_SHORT).show();
                return;
            }
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.updatePaytmDetails(memberId, status, mobileno);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful())
                    {
                        dialogPhonePe.dismiss();
                        status1 = response.body().getStatus();
                        String message = response.body().getMessage();
                        if (status1.equalsIgnoreCase("success")) {
                            mutablelivedata();
                            finish();
                            Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG).show();
                        }
                    }
                    progressBar.hideDiaolg();
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getApplicationContext(), "Network Connection Failure", Toast.LENGTH_LONG).show();
                    progressBar.hideDiaolg();
                }
            });


    }




    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.wallet) {
            Intent intentt  = new Intent(this,WalletReplaceActivity.class);
            intentt.putExtra("typeId","1");
            startActivity(intentt);
        } else if (v.getId() == R.id.layout_addFunds) {
            Intent intent  = new Intent(this,WalletReplaceActivity.class);
            intent.putExtra("typeId","1");
            startActivity(intent);
        } else if (v.getId() == R.id.layout_withdraw) {
            Intent intent2  = new Intent(this,WalletReplaceActivity.class);
            intent2.putExtra("typeId","2");
            startActivity(intent2);
        } else if (v.getId() == R.id.layout_transfer) {
            Intent intent3  = new Intent(this,WalletReplaceActivity.class);
            intent3.putExtra("typeId","3");
            startActivity(intent3);
        } else if (v.getId() == R.id.layout_wallethistory) {
            Intent intent4  = new Intent(this,WalletReplaceActivity.class);
            intent4.putExtra("typeId","4");
            startActivity(intent4);
        } else if (v.getId() == R.id.layout_bank) {
            Intent intent5  = new Intent(this,WalletReplaceActivity.class);
            intent5.putExtra("typeId","5");
            startActivity(intent5);
        } else if (v.getId() == R.id.layout_paytm) {
            Type=2;
            showDialog();
//                Intent intent6  = new Intent(this, ManagePaytmActivity.class);
//                intent6.putExtra("typeId","6");
//                startActivity(intent6);
        } else if (v.getId() == R.id.layout_phonepe) {
            Type =1;
            showDialog();
//                Intent intent7  = new Intent(this, ManagePhonePayActivity.class);
//                intent7.putExtra("typeId","7");
//                startActivity(intent7);
        } else if (v.getId() == R.id.layout_googlepay) {
            Type=3;
            showDialog();
//                Intent intent8  = new Intent(this, ManageGooglePayActivity.class);
//                intent8.putExtra("typeId","8");
//                startActivity(intent8);
        } else if (v.getId() == R.id.phonePeSaveBtn) {
            String mobileNumber = phonePeEdit.getText().toString().trim();
            if (mobileNumber.isEmpty()) {
                phonePeEdit.setError("Please Enter Phone Number");
            } else if (mobileNumber.length() < 10) {
                Toast.makeText(this, "Enter Valid Phone Number", Toast.LENGTH_LONG).show();
            } else
                if(Type== 1)
                {
                    updateno("phonepeNo",mobileNumber);
                }
                else if(Type== 2)
                {
                    updateno("paytmNo",mobileNumber);
                }
                else if(Type== 3)
                {
                    updateno("googlePay",mobileNumber);
                }
        }
    }
    
    /**
     * Enable screenshot restriction for wallet security
     */
    private void enableScreenshotRestriction() {
        getWindow().setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        );
    }
    
    /**
     * Disable screenshot restriction when activity is destroyed
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();
        disableScreenshotRestriction();
    }
    
    /**
     * Disable screenshot restriction
     */
    private void disableScreenshotRestriction() {
        getWindow().clearFlags(
            WindowManager.LayoutParams.FLAG_SECURE
        );
    }
}

