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

public class ManagePhonePayActivity extends AppCompatActivity implements View.OnClickListener {
    EditText phonePeEdit;
    TextView phonePeSaveBtn;
    String phonePayNumString;
    String status = "phonepeNo";
    String status1;
    String memberId;
    ProgressBar progressBar;
    DataViewModel mainViewModel;
    Toolbar toolbar;
    RelativeLayout wallet;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_phone_pay);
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
        ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(getString(R.string.phonepe));
        wallet = toolbar.findViewById(R.id.wallet);
        wallet.setVisibility(View.GONE);

        progressBar = new ProgressBar(ManagePhonePayActivity.this);
        phonePeEdit = findViewById(R.id.phonePeEdit);
        phonePeEdit.setText(HomeFragment.phonePeNumString);
        phonePayNumString = phonePeEdit.getText().toString().trim();
        phonePeSaveBtn = findViewById(R.id.phonePeSaveBtn);
        phonePeSaveBtn.setOnClickListener(this);
        mutablelivedata();
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.phonePeSaveBtn) {
            saveGooglePay();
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
                        HomeFragment.phonePeNumString = paymentDetailsModels.get(0).getPhonePayNum();
                        phonePeEdit.setText(HomeFragment.phonePeNumString);
                    }
                }
            }
        });
    }

    private void saveGooglePay()
    {
        phonePayNumString = phonePeEdit.getText().toString().trim();
        if (phonePayNumString.isEmpty()) {
            phonePeEdit.setError("Please Enter Phone Pay Number");
        } else if (phonePayNumString.length() < 10) {
            Toast.makeText(this, "Enter Valid Phone Pe Number", Toast.LENGTH_LONG).show();
        } else {
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.updatePhonepeDetails(memberId, status, phonePayNumString);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful())
                    {
                        status1 = response.body().getStatus();
                        if (status1.equalsIgnoreCase("Phonepesuccess"))
                        {
                            mutablelivedata();
                            finish();
                            Toast.makeText(ManagePhonePayActivity.this, "Phone Pay Number Updated Successfully", Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(ManagePhonePayActivity.this, "Phone Pay Number Can't Updated", Toast.LENGTH_LONG).show();
                        }
                    }
                    progressBar.hideDiaolg();
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(ManagePhonePayActivity.this, "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                }
            });
        }
    }
}
