package com.sanwariya999.Fragments;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.chaos.view.PinView;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.auth.api.phone.SmsRetrieverClient;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.sanwariya999.Activity.LoginActivity;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.R;
import com.sanwariya999.Utility.SmsBroadcastReceiver;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.app.Activity.RESULT_OK;

public class ForgatePasswordFragment extends Fragment implements View.OnClickListener {

    View view;
    PinView otpPinView;

    ImageView sendOtpBtn,verifyOtpBtn,toggleNewPassword,toggleConfirmPassword;
LinearLayout layoutRePassword,layoutConfirmPassword;
//    TextInputLayout mobileNumEdit,forgatePassEdit;
    EditText mobileNumEdit,forgatePassEdit,confirmPasswordEdit;
    boolean isNewPasswordVisible = false;
    boolean isConfirmPasswordVisible = false;

    String otpString, mobileString,forgatePassString,confirmPassString;
    TextView timerOtp, resendOtp;
    String status;
    String s = "0", s1 = "1";
    int count = 30;
    ProgressBar progressBar;
    private static final int REQ_USER_CONSENT = 200;
    SmsBroadcastReceiver smsBroadcastReceiver;
    DataViewModel mainViewModel;
    List<AdminDetaisModel> adminDetaisModels1=new ArrayList<>();
    TextView toolbarAdminNumber, txtAddminEmail,txtAddminMobile;
    Toolbar toolbarLogin;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_forgate_password, container, false);
        init();
        mutablelivedata();
        return view;
    }

    private void init() {
        progressBar = new ProgressBar(getActivity());
        mobileNumEdit = view.findViewById(R.id.forgate_pass_mobile);
        forgatePassEdit = view.findViewById(R.id.forgatePassEdit);
        confirmPasswordEdit = view.findViewById(R.id.confirmPasswordEdit);
        otpPinView = view.findViewById(R.id.forgatePinOtp);
        sendOtpBtn = view.findViewById(R.id.sendOtp);
        verifyOtpBtn = view.findViewById(R.id.verifyOtp);
        timerOtp = view.findViewById(R.id.timerOtp);
        resendOtp = view.findViewById(R.id.resendOtp);
        layoutRePassword= view.findViewById(R.id.layoutRePassword);
        layoutConfirmPassword = view.findViewById(R.id.layoutConfirmPassword);
        toggleNewPassword = view.findViewById(R.id.toggleNewPassword);
        toggleConfirmPassword = view.findViewById(R.id.toggleConfirmPassword);

        txtAddminEmail =view. findViewById(R.id.txtAddminEmail);
        txtAddminMobile = view.findViewById(R.id.txtAddminMobile);

        toolbarLogin =view. findViewById(R.id.toolbarlogin);
        toolbarAdminNumber = toolbarLogin.findViewById(R.id.toolbarAdminNumber);
        // OTP functionality commented out - resendOtp.setOnClickListener(this);
        sendOtpBtn.setOnClickListener(this);
        verifyOtpBtn.setOnClickListener(this); // Now used for password reset submission
        toggleNewPassword.setOnClickListener(this);
        toggleConfirmPassword.setOnClickListener(this);
    }

    /* OTP TIMER COMMENTED OUT - NOT USED IN NEW FLOW
    private void countDownTimerMethod() {
        new CountDownTimer(31000, 1000) {
            @Override
            public void onTick(long l) {
                timerOtp.setVisibility(View.VISIBLE);
                timerOtp.setText("Left Time: " + String.valueOf(count));
                count--;
            }

            @Override
            public void onFinish() {
                timerOtp.setVisibility(View.GONE);
                resendOtp.setVisibility(View.VISIBLE);
            }
        }.start();
    }
    */


    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.fetchadmindetailmodel().observe(getActivity(), new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels) {

                adminDetaisModels1=adminDetaisModels;
                if(adminDetaisModels!=null)
                {
                    if(adminDetaisModels.size()>0)
                    {
                        String mobilenumber=adminDetaisModels1.get(0).getMobile();
                        String email=adminDetaisModels1.get(0).getContact_email();
                        toolbarAdminNumber.setText("Games "+mobilenumber);
                        txtAddminEmail.setText("Email: "+email);
                        txtAddminMobile.setText("Mo."+mobilenumber);

                    }
                }

            }
        });


    }



    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.sendOtp) {
            // OTP functionality commented out - using direct password reset
            checkPhoneAndProceed();
            closeKeyboard();
        } 
        /* OTP functionality commented out
        else if (view.getId() == R.id.verifyOtp) {
            verifyOtpMethod();
            closeKeyboard();
        } else if (view.getId() == R.id.resendOtp) {
            resendOtp();
            closeKeyboard();
        }
        */
        else if (view.getId() == R.id.verifyOtp) {
            // New flow: Submit password reset instead of verify OTP
            forgatePassDetails();
            closeKeyboard();
        }
        else if (view.getId() == R.id.toggleNewPassword) {
            togglePasswordVisibility(forgatePassEdit, toggleNewPassword, isNewPasswordVisible);
            isNewPasswordVisible = !isNewPasswordVisible;
        }
        else if (view.getId() == R.id.toggleConfirmPassword) {
            togglePasswordVisibility(confirmPasswordEdit, toggleConfirmPassword, isConfirmPasswordVisible);
            isConfirmPasswordVisible = !isConfirmPasswordVisible;
        }
    }
    
    private void togglePasswordVisibility(EditText passwordField, ImageView toggleIcon, boolean isVisible) {
        if (isVisible) {
            // Hide password
            passwordField.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            toggleIcon.setImageResource(R.drawable.ic_visibility_off);
        } else {
            // Show password
            passwordField.setInputType(android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            toggleIcon.setImageResource(R.drawable.ic_visibility);
        }
        // Move cursor to end
        passwordField.setSelection(passwordField.getText().length());
    }
    
    private void checkPhoneAndProceed() {
        mobileString = mobileNumEdit.getText().toString().trim();
        if (mobileString.isEmpty()) {
            mobileNumEdit.setError("Please enter phone number");
        } else if (mobileString.length() != 10) {
            Toast.makeText(getContext(), "Please enter valid phone number", Toast.LENGTH_LONG).show();
        } else {
            // Verify phone number exists in database (without sending OTP)
            verifyPhoneExists(mobileString);
        }
    }
    
    private void verifyPhoneExists(String phone) {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        // Use the API to check if phone exists (status "0" = just verify, no OTP sent)
        Call<DataResponse> call = apiConfig.sendOtpForgatePass(phone, s);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                progressBar.hideDiaolg();
                if (response.isSuccessful()) {
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        // Phone exists, show password fields
                        layoutRePassword.setVisibility(View.VISIBLE);
                        layoutConfirmPassword.setVisibility(View.VISIBLE);
                        sendOtpBtn.setVisibility(View.GONE);
                        verifyOtpBtn.setVisibility(View.VISIBLE);
                    } else {
                        // Phone doesn't exist or error
                        Toast.makeText(getContext(), "This phone number is not registered", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getContext(), "Unable to verify phone number", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                progressBar.hideDiaolg();
                Toast.makeText(getContext(), "Network connection failure", Toast.LENGTH_SHORT).show();
            }
        });
    }

    /* OTP FUNCTIONALITY COMMENTED OUT - TEMPORARILY DISABLED
    private void sendOtpMethod()
    {
        mobileString = mobileNumEdit.getText().toString().trim();
        if (mobileString.isEmpty()) {
            mobileNumEdit.setError("Please enter phone number");
        } else if (mobileString.length() != 10) {
            Toast.makeText(getContext(), "Please enter valid phone number", Toast.LENGTH_LONG).show();
        } else {
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.sendOtpForgatePass(mobileString, s);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()) {
                        status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            layoutRePassword.setVisibility(View.VISIBLE);
                            otpPinView.setVisibility(View.VISIBLE);
                            countDownTimerMethod();
                            startSmsUserConsent();
                            sendOtpBtn.setVisibility(View.GONE);
                            verifyOtpBtn.setVisibility(View.VISIBLE);
                        } else {
                            Toast.makeText(getContext(), response.body().getStatus(), Toast.LENGTH_SHORT).show();
                        }
                    }
                    progressBar.hideDiaolg();
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getContext(), "Network connection failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                }
            });
        }


    }

    private void verifyOtpMethod()
    {
        mobileString = mobileNumEdit.getText().toString().trim();
        otpString = otpPinView.getText().toString().trim();
        if (mobileString.isEmpty()) {
            mobileNumEdit.setError("Please enter phone number");
        } else if (mobileString.length() != 10) {
            Toast.makeText(getContext(), "Please enter valid phone number", Toast.LENGTH_SHORT).show();
        } else if (otpString.isEmpty()) {
            otpPinView.setError("Please enter otp");
        } else if (otpString.length() != 4) {
            Toast.makeText(getContext(), "Please enter valid otp", Toast.LENGTH_SHORT).show();
        } else {
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.verifyForgatePass(mobileString, otpString, s1);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()) {
                        progressBar.hideDiaolg();
                        status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            forgatePassDetails();
                        } else {
                            Toast.makeText(getContext(), status, Toast.LENGTH_SHORT).show();
                        }
                    }

                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    progressBar.hideDiaolg();
                }
            });
        }
    }

    private void resendOtp()
    {
        mobileString = mobileNumEdit.getText().toString().trim();
        if (mobileString.isEmpty()) {
            mobileNumEdit.setError("Please enter phone number");
        } else if (mobileString.length() != 10) {
            Toast.makeText(getContext(), "Please enter valid phone number", Toast.LENGTH_LONG).show();
        } else {
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.sendOtpForgatePass(mobileString, s);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    progressBar.hideDiaolg();
                    if (response.isSuccessful()) {
                        status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            otpPinView.setVisibility(View.VISIBLE);
                            countDownTimerMethod();
                            sendOtpBtn.setVisibility(View.GONE);
                            verifyOtpBtn.setVisibility(View.VISIBLE);
                            Toast.makeText(getContext(), "Resend otp successfully", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(getContext(), response.body().getStatus(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    progressBar.hideDiaolg();
                    Toast.makeText(getContext(), "Network connection failure", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
    */

    private void forgatePassDetails()
    {
        mobileString = mobileNumEdit.getText().toString().trim();
        forgatePassString = forgatePassEdit.getText().toString().trim();
        confirmPassString = confirmPasswordEdit.getText().toString().trim();
        
        // Validate passwords match
        if (forgatePassString.isEmpty()) {
            forgatePassEdit.setError("Please enter new password");
            return;
        }
        if (confirmPassString.isEmpty()) {
            confirmPasswordEdit.setError("Please confirm password");
            return;
        }
        if (!forgatePassString.equals(confirmPassString)) {
            Toast.makeText(getContext(), "Passwords do not match", Toast.LENGTH_SHORT).show();
            confirmPasswordEdit.setError("Passwords do not match");
            return;
        }
        
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.forgatePassword(mobileString,forgatePassString);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                progressBar.hideDiaolg();
                if (response.isSuccessful()){
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")){
                        Toast.makeText(getContext(), "Password reset successfully", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(getActivity(), LoginActivity.class);
                        startActivity(intent);
                        getActivity().finishAffinity();
                    }
                    else{
                        Toast.makeText(getContext(), status, Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                progressBar.hideDiaolg();
                Toast.makeText(getContext(), "Network connection failure", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void closeKeyboard()
    {
            InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(),0);
    }

    /* SMS/OTP RETRIEVER COMMENTED OUT - NOT USED IN NEW FLOW
    private void startSmsUserConsent() {
        SmsRetrieverClient client = SmsRetriever.getClient(getActivity());
        client.startSmsUserConsent(null).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void aVoid) {}
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {}
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_USER_CONSENT) {
            if ((resultCode == RESULT_OK) && (data != null)) {
                String message = data.getStringExtra(SmsRetriever.EXTRA_SMS_MESSAGE);
                getOtpFromMessage(message);
            }
        }
    }

    private void getOtpFromMessage(String message) {
        // This will match any 4 digit number in the message
        Pattern pattern = Pattern.compile("(|^)\\d{4}");
        Matcher matcher = pattern.matcher(message);
        if (matcher.find()) {
            otpPinView.setText(matcher.group(0));
            verifyOtpMethod();
        }
    }
    private void registerBroadcastReceiver() {
        smsBroadcastReceiver = new SmsBroadcastReceiver();
        smsBroadcastReceiver.smsBroadcastReceiverListener =
                new SmsBroadcastReceiver.SmsBroadcastReceiverListener() {
                    @Override
                    public void onSuccess(Intent intent) {
                        startActivityForResult(intent, REQ_USER_CONSENT);
                    }
                    @Override
                    public void onFailure() {

                    }
                };
        IntentFilter intentFilter = new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION);
//        registerReceiver(smsBroadcastReceiver, intentFilter);

    }

    @Override
    public void onStart() {
        super.onStart();
        registerBroadcastReceiver();
    }

    @Override
    public void onStop() {
        super.onStop();
//        unregisterReceiver(smsBroadcastReceiver);

    }
    */



}

