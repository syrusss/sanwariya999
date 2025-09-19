package com.kolkataffplayResultAp.Fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;


import com.chaos.view.PinView;
import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.Activity.LoginActivity;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.AdminDetaisModel;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegistrationFragment extends AppCompatActivity implements View.OnClickListener {


    View view;
    //    TextInputLayout nameEdit, phoneNumberEdit, passwordEdit;
    EditText nameEdit, phoneNumberEdit, passwordEdit;

    PinView otpRegisterPinView;
    TextView timeTxt, resendOtpTxtView;
    TextView   txtPasscode;
    TextView sendOtpBtn;
    ImageView verifyOtpBtn;
    int count = 30;
    String status;
    ProgressBar progressBar;
    EditText passcode_registration;
    String s = "0", s1 = "1";
    String nameString, phoneNumString, passwordString, otpString, passcodeString,referid="";
    DataViewModel mainViewModel;
    List<AdminDetaisModel> adminDetaisModels1=new ArrayList<>();
    TextView toolbarAdminNumber, txtAddminEmail,txtAddminMobile,adminWhatsapp;
    Toolbar toolbarLogin;
    LinearLayout layout_otp;
    RelativeLayout layout_registration;
    RelativeLayout layout_click;
    ImageView imgLoginCall,imgLoginWhatsapp,imgLoginTelegram;
    public String mobilenumber, whatsappno,telegramid;
 TextView newRegistrationTextView;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_registration);
        init();
        mutablelivedata();
        dail();
        chat();
    }


    private void init() {
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails",Context.MODE_PRIVATE);
        referid=  sharedPreferences.getString("referid","");
        progressBar = new ProgressBar(this);

        imgLoginCall = findViewById(R.id.imgLoginCall);
        imgLoginWhatsapp = findViewById(R.id.imgLoginWhatsapp);
        imgLoginTelegram = findViewById(R.id.imgLoginTelegram);
        imgLoginTelegram.setOnClickListener(this);

        nameEdit = findViewById(R.id.nameRegistration);
        layout_click = findViewById(R.id.layout_click);
        phoneNumberEdit = findViewById(R.id.phone_num_registration);
        passwordEdit = findViewById(R.id.pass_registration);
        otpRegisterPinView = findViewById(R.id.registerPinOtp);
        timeTxt = findViewById(R.id.timerOtpRegistration);
        resendOtpTxtView = findViewById(R.id.resendOtpRegistration);
        sendOtpBtn = findViewById(R.id.sendOtpRegistration);
        verifyOtpBtn = findViewById(R.id.verifyotpRegistration);
        passcode_registration = findViewById(R.id.passcode_registration);
        txtPasscode = findViewById(R.id.txtPasscode);
        newRegistrationTextView = findViewById(R.id.newRegistrationTextView);
        newRegistrationTextView.setOnClickListener(this);
        
        // Set "Back to Login ? Click Here" text with "Login" and "Click Here" parts bold
        String text = "Back to Login ? Click Here";
        SpannableString spannableString = new SpannableString(text);
        
        // Make "Login" bold
        int loginStartIndex = text.indexOf("Login");
        int loginEndIndex = loginStartIndex + "Login".length();
        spannableString.setSpan(new StyleSpan(Typeface.BOLD), loginStartIndex, loginEndIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        
        // Make "Click Here" bold
        int clickHereStartIndex = text.indexOf("Click Here");
        int clickHereEndIndex = clickHereStartIndex + "Click Here".length();
        spannableString.setSpan(new StyleSpan(Typeface.BOLD), clickHereStartIndex, clickHereEndIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        
        newRegistrationTextView.setText(spannableString);
        txtAddminEmail =findViewById(R.id.txtAddminEmail);
        txtAddminMobile = findViewById(R.id.txtAddminMobile);
        adminWhatsapp= findViewById(R.id.adminWhatsapp);

        layout_otp =findViewById(R.id.layout_otp);
        layout_registration = findViewById(R.id.layout_registration);

        toolbarLogin = (Toolbar) findViewById(R.id.toolbarlogin);
        toolbarAdminNumber = toolbarLogin.findViewById(R.id.toolbarAdminNumber);

        sendOtpBtn.setOnClickListener(this);
        verifyOtpBtn.setOnClickListener(this);
        resendOtpTxtView.setOnClickListener(this);
        layout_click.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.sendOtpRegistration) {
            sendOtp();
        } else if (view.getId() == R.id.verifyotpRegistration) {
            verifyOtp();
        } else if (view.getId() == R.id.resendOtpRegistration) {
            resendOtp();
        } else if (view.getId() == R.id.layout_click) {
            // Do nothing
        } else if (view.getId() == R.id.imgLoginTelegram) {
            getTelegram();
        } else if (view.getId() == R.id.newRegistrationTextView) {
            startActivity(new Intent(getApplicationContext(), LoginActivity.class));
        }
    }
    void getTelegram(){

        try {
            Intent telegramIntent = new Intent(Intent.ACTION_VIEW);
            telegramIntent.setData(Uri.parse("https://telegram.me/"+telegramid));
            startActivity(telegramIntent);
        }
        catch (Exception e)
        {
            Toast.makeText(getApplicationContext(), "Telegram not Installed", Toast.LENGTH_SHORT).show();
        }
    }


    public void dail() {
        SharedPreferences sharedPreferences = this.getSharedPreferences("AppData", 0);

        imgLoginCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final String mobileNumber = "tel:" + mobilenumber;
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse(mobileNumber));
                startActivity(intent);
            }
        });
    }
    public void chat() {
        SharedPreferences sharedPreferences = this.getSharedPreferences("AppData1", 0);
//        chatWhatsappNumber.setText(whatsappNumber);
        imgLoginWhatsapp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String toNum = "+91" + whatsappno;
//                    String toNum = "+91" + "0000000000";
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse("http://api.whatsapp.com/send?phone=" + toNum));
                    startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(), "it may be dont have whatsapp application", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void countDownTimerMethod() {
        count=30;
        new CountDownTimer(31000, 1000) {
            @Override
            public void onTick(long l) {
                timeTxt.setVisibility(View.VISIBLE);
                timeTxt.setText("Left Time: " + String.valueOf(count));
                count--;
            }

            @Override
            public void onFinish() {
                timeTxt.setVisibility(View.GONE);
                resendOtpTxtView.setVisibility(View.VISIBLE);
            }
        }.start();
    }

    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.fetchadmindetailmodel().observe(this, new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels) {

                adminDetaisModels1=adminDetaisModels;
                if(adminDetaisModels!=null)
                {
                    if(adminDetaisModels.size()>0)
                    {
                        mobilenumber=adminDetaisModels1.get(0).getMobile();
                        whatsappno=adminDetaisModels1.get(0).getWhatsappNumber();
                        String email=adminDetaisModels1.get(0).getContact_email();
                        telegramid=adminDetaisModels.get(0).getTelegram_id();
                        toolbarAdminNumber.setText("Games "+mobilenumber);
                        txtAddminEmail.setText("Email: "+email);
                        txtAddminMobile.setText(mobilenumber);
                        adminWhatsapp.setText(whatsappno);
//                        txtAddminMobile.setText("Mo.0000000000");
                    }
                }

            }
        });


    }

    private void sendOtp() {
        nameString = nameEdit.getText().toString().trim();
        phoneNumString = phoneNumberEdit.getText().toString().trim();
        passwordString = passwordEdit.getText().toString().trim();
        passcodeString = passcode_registration.getText().toString().trim();

        if (nameString.isEmpty()) {
            nameEdit.setError("Please Enter name");
        } else if (phoneNumString.isEmpty())
        {
            phoneNumberEdit.setError("Please enter phone number");
        }
        else if (phoneNumString.length() != 10)
        {
            Toast.makeText(getApplicationContext(), "Please enter valide phone number", Toast.LENGTH_SHORT).show();
        }

        else if (passwordString.length() <6) {

            passwordEdit.setError("Please enter minimum 6 digit password");
            passwordEdit.requestFocus();
        }

        else if (passwordString.isEmpty())
        {
            passwordEdit.setError("Please enter Password");
        }
        else if (passcodeString.isEmpty())
        {
            passcode_registration.setError("Please enter Passcode 4 Digite");

        }
        else if (passcodeString.length() != 4)
        {
            Toast.makeText(getApplicationContext(), "Enter Valid Passcode 4 digite", Toast.LENGTH_SHORT).show();

        } else {
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.sendOtp(phoneNumString, s);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()) {
                        status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            Toast.makeText(getApplicationContext(), "Otp Send Successfully", Toast.LENGTH_LONG).show();
                            countDownTimerMethod();
                            layout_otp.setVisibility(View.VISIBLE);
                            layout_registration.setVisibility(View.GONE);
                            newRegistrationTextView.setVisibility(View.GONE);
                        }
                        else if (status.equalsIgnoreCase("allReadyExist"))
                        {
                            Toast.makeText(getApplicationContext(), "Mobile Number Allready Register", Toast.LENGTH_LONG).show();
                        }
                        else
                         {
                            Toast.makeText(getApplicationContext(), "Otp Can't Send Server", Toast.LENGTH_SHORT).show();
                        }
                    }
                    progressBar.hideDiaolg();
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getApplicationContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                }
            });
        }
    }

    private void verifyOtp() {
        phoneNumString = phoneNumberEdit.getText().toString().trim();
        otpString = otpRegisterPinView.getText().toString().trim();
        if (otpString.isEmpty()) {
            otpRegisterPinView.setError("enter otp");
        } else if (otpString.length() != 4) {
            Toast.makeText(getApplicationContext(), "Enter Valid Otp", Toast.LENGTH_SHORT).show();
        } else {
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.verifyOtp(phoneNumString, otpString, s1);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()) {
                        progressBar.hideDiaolg();
                        status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
//                            Toast.makeText(getContext(), "User Registration Successfully", Toast.LENGTH_LONG).show();
                            submitRegistarationDetails();
                        } else if (status.equalsIgnoreCase("Incorrect")) {
                            Toast.makeText(getApplicationContext(), "Otp Incorrect", Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(getApplicationContext(), "verify failure", Toast.LENGTH_LONG).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getApplicationContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                }
            });
        }
    }

    private void resendOtp() {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.sendOtp(phoneNumString, s);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                progressBar.hideDiaolg();
                if (response.isSuccessful()) {
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {

                        timeTxt.setVisibility(View.VISIBLE);
                        resendOtpTxtView.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "Otp Resend Successfully", Toast.LENGTH_LONG).show();
                        countDownTimerMethod();
                    } else {
                        Toast.makeText(getApplicationContext(), "Otp Can't Send Server", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                progressBar.hideDiaolg();
                Toast.makeText(getApplicationContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void submitRegistarationDetails()
    {
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.userRegistration(nameString, phoneNumString, passwordString, passcodeString,"",referid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {

                        Toast.makeText(getApplicationContext(), "User Registration Successfully", Toast.LENGTH_SHORT).show();
                        String member_status =response.body().getMemberStatus();
                        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails",Context.MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("CustomerStatus",member_status);
                        editor.putString("CustomerId",response.body().getMemberId());
                        editor.commit();


                        Intent intent = new Intent(getApplicationContext(), HomePageActivity.class);
                        startActivity(intent);
                        finishAffinity();
                    } else {
                        Toast.makeText(getApplicationContext(), "Registration Unsuccessfully", Toast.LENGTH_SHORT).show();
                    }
                }

            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getApplicationContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
            }
        });
    }

}
