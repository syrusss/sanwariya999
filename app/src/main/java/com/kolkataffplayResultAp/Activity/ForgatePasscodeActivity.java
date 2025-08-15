package com.kolkataffplayResultAp.Activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.R;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ForgatePasscodeActivity extends AppCompatActivity implements View.OnClickListener {

    EditText passwordForgatePasscode, newPasscode;
    TextView forgatePasscodeBtn, forgatePasswordTextViewPasscode;
    String passwordString, newPasscodeString;
    String memberId;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgate_passcode);
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        init();
    }

    private void init() {
        progressBar = new ProgressBar(this);

        passwordForgatePasscode = findViewById(R.id.passwordForgatePasscode);
        newPasscode = findViewById(R.id.newPasscode);

        forgatePasscodeBtn = findViewById(R.id.forgatePasscodeBtn);
        forgatePasswordTextViewPasscode = findViewById(R.id.forgatePasswordTextViewPasscode);
        forgatePasscodeBtn.setOnClickListener(this);
        forgatePasswordTextViewPasscode.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.forgatePasscodeBtn) {
            forgatePasscodeMethod();

        } else if (v.getId() == R.id.forgatePasswordTextViewPasscode) {
            Intent intent1 = new Intent(this, ReplaceActivity.class);
            intent1.putExtra("typeId", "2");
            startActivity(intent1);
        }
    }

    private void forgatePasscodeMethod()
    {
        passwordString = passwordForgatePasscode.getText().toString().trim();
        newPasscodeString = newPasscode.getText().toString().trim();
        if (passwordString.isEmpty()) {
            passwordForgatePasscode.setError("Enter Password");
        } else if (newPasscodeString.isEmpty()) {
            newPasscode.setError("Enter Passcode");

        } else if (newPasscodeString.length() != 4) {
            Toast.makeText(this, "enter valid passcode", Toast.LENGTH_SHORT).show();
        } else {
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.forgatePasscode(memberId, passwordString, newPasscodeString);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()) {
                        progressBar.hideDiaolg();
                        String status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            startActivity(new Intent(ForgatePasscodeActivity.this, PinLoginActivity.class));
                            Toast.makeText(ForgatePasscodeActivity.this, "Passcode Forgot Successfully", Toast.LENGTH_SHORT).show();

                        } else {
                            Toast.makeText(ForgatePasscodeActivity.this, "Enter Valid Password", Toast.LENGTH_SHORT).show();
                        }

                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    progressBar.hideDiaolg();
                    Toast.makeText(ForgatePasscodeActivity.this, "Network Connection Failure", Toast.LENGTH_SHORT).show();
                }
            });
        }


    }

}
