package com.kolkataffplayResultAp.ManagePaymentActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.PaymentDetailsModel;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.NavigationPackage.HomeFragment;
import com.kolkataffplayResultAp.R;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ManageGooglePayActivity extends AppCompatActivity implements View.OnClickListener {
    EditText googlePayEdit;
    TextView googlePaySaveBtn;
    String googlePayNumString;
    String status = "googlePay";
    String status1;
    String memberId;
    ProgressBar progressBar;
    Toolbar toolbar;
    DataViewModel mainViewModel;
    RelativeLayout wallet;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_google_pay);
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        init();
    }

    private void init() {


        toolbar =  findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(getString(R.string.googlepay));
        wallet = toolbar.findViewById(R.id.wallet);
        wallet.setVisibility(View.GONE);


        progressBar = new ProgressBar(ManageGooglePayActivity.this);
        googlePayEdit = findViewById(R.id.googlePayEdit);
        googlePayEdit.setText(HomeFragment.googlePayNumString);
        googlePayNumString = googlePayEdit.getText().toString().trim();
        googlePaySaveBtn = findViewById(R.id.googlePaySaveBtn);
        googlePaySaveBtn.setOnClickListener(this);
        mutablelivedata();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.googlePaySaveBtn) {
            savePhonePe();
        }
    }
    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.fetchSavePaymentList().observe(this, new Observer<List<PaymentDetailsModel>>() {
            @Override
            public void onChanged(List<PaymentDetailsModel> paymentDetailsModels) {
                if (paymentDetailsModels != null) {
                    if (paymentDetailsModels.size() > 0)
                    {
                        HomeFragment.googlePayNumString = paymentDetailsModels.get(0).getGooglePayNum();
                        googlePayEdit.setText(HomeFragment.googlePayNumString);
                    }
                }
            }
        });
    }


    private void savePhonePe()
    {
        googlePayNumString = googlePayEdit.getText().toString().trim();
        if (googlePayNumString.isEmpty()) {
            googlePayEdit.setError("Please Enter GooglePay Number");
        } else if (googlePayNumString.length() < 10) {
            Toast.makeText(this, "Enter Valid GooglePay Number", Toast.LENGTH_LONG).show();
        } else {
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.updateGooglePayDetails(memberId, status, googlePayNumString);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    progressBar.hideDiaolg();
                    if (response.isSuccessful()) {
                        status1 = response.body().getStatus();
                        if (status1.equalsIgnoreCase("GooglePaysuccess")) {
                            mutablelivedata();
                            finish();
                            Toast.makeText(ManageGooglePayActivity.this, "Google Pay Number Updated Successfully", Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(ManageGooglePayActivity.this, "Google Pay Number Can't Updated", Toast.LENGTH_LONG).show();
                        }
                    }

                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(ManageGooglePayActivity.this, "Network Connection Failure", Toast.LENGTH_LONG).show();
                    progressBar.hideDiaolg();
                }
            });
        }

    }
}
