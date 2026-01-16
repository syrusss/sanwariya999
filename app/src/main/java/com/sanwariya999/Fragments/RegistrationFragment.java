package com.sanwariya999.Fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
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
import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.Activity.LoginActivity;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.R;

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
    ImageView imgLoginWhatsapp;
    public String mobilenumber, whatsappno,telegramid;
 TextView newRegistrationTextView;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_registration);
        init();
        mutablelivedata();
        chat();
    }


    private void init() {
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails",Context.MODE_PRIVATE);
        referid=  sharedPreferences.getString("referid","");
        progressBar = new ProgressBar(this);

        imgLoginWhatsapp = findViewById(R.id.imgLoginWhatsapp);

        nameEdit = findViewById(R.id.nameRegistration);
        // Add 15-word limit to Full NAME textbox
        nameEdit.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No action needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // No action needed
            }

            @Override
            public void afterTextChanged(Editable s) {
                String text = s.toString().trim();
                if (!text.isEmpty()) {
                    // Count words by splitting on whitespace
                    String[] words = text.split("\\s+");
                    if (words.length > 15) {
                        // Remove the last word if limit exceeded
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < 15; i++) {
                            if (i > 0) sb.append(" ");
                            sb.append(words[i]);
                        }
                        nameEdit.setText(sb.toString());
                        nameEdit.setSelection(sb.length());
                        Toast.makeText(getApplicationContext(), "Full Name is limited to 15 words only", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
        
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
        } else if (view.getId() == R.id.newRegistrationTextView) {
            startActivity(new Intent(getApplicationContext(), LoginActivity.class));
        }
    }
    public void chat() {
        SharedPreferences sharedPreferences = this.getSharedPreferences("AppData1", 0);
//        chatWhatsappNumber.setText(whatsappNumber);
        if (imgLoginWhatsapp != null) {
            imgLoginWhatsapp.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        String toNum = "+91" + whatsappno;
//                        String toNum = "+91" + "0000000000";
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setData(Uri.parse(com.sanwariya999.Utils.AppConstants.WHATSAPP_API_URL + toNum));
                        startActivity(intent);
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(getApplicationContext(), "it may be dont have whatsapp application", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }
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
        // DIRECT REGISTRATION - NO VALIDATION, NO LOADING SPINNER
        nameString = nameEdit.getText().toString().trim();
        phoneNumString = phoneNumberEdit.getText().toString().trim();
        passwordString = passwordEdit.getText().toString().trim();
        passcodeString = passcode_registration.getText().toString().trim();

        if (nameString.isEmpty()) {
            nameEdit.setError("Please Enter name");
        } else if (nameString.split("\\s+").length > 15) {
            nameEdit.setError("Full Name is limited to 15 words only");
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
            // DIRECT REGISTRATION - NO PROGRESS BAR, NO LOADING SPINNER
            submitRegistarationDetails();
        }
        
        /* COMMENTED OUT OTP FUNCTIONALITY - WILL BE USED IN FUTURE
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.sendOtp(phoneNumString, s);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                System.out.println("Ã°Å¸â€Â OTP API Response Code: " + response.code());
                System.out.println("Ã°Å¸â€Â OTP API Response Successful: " + response.isSuccessful());
                
                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        status = response.body().getStatus();
                        System.out.println("Ã°Å¸â€Â OTP API Status: " + status);
                        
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
                            Toast.makeText(getApplicationContext(), "Otp Can't Send Server - Status: " + status, Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        System.out.println("Ã¢ÂÅ’ OTP API Response body is null");
                        Toast.makeText(getApplicationContext(), "Server response is empty", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    System.out.println("Ã¢ÂÅ’ OTP API Failed with code: " + response.code());
                    Toast.makeText(getApplicationContext(), "Server error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
                // NO PROGRESS BAR
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                System.out.println("Ã¢ÂÅ’ OTP API Network Failure: " + t.getMessage());
                System.out.println("Ã¢ÂÅ’ OTP API Network Failure Type: " + t.getClass().getSimpleName());
                Toast.makeText(getApplicationContext(), "Network Connection Failure: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                // NO PROGRESS BAR
            }
        });
        */
    }

    private boolean isVerifyingOtp = false;
    
    private void verifyOtp() {
        // OTP VERIFICATION COMMENTED OUT - NOT USED IN CURRENT FLOW
        Toast.makeText(getApplicationContext(), "OTP verification is currently disabled", Toast.LENGTH_SHORT).show();
        
        /* COMMENTED OUT OTP VERIFICATION - WILL BE USED IN FUTURE
        // Prevent multiple submissions
        if (isVerifyingOtp) {
            return; // Already processing
        }
        
        phoneNumString = phoneNumberEdit.getText().toString().trim();
        otpString = otpRegisterPinView.getText().toString().trim();
        if (otpString.isEmpty()) {
            otpRegisterPinView.setError("enter otp");
        } else if (otpString.length() != 4) {
            Toast.makeText(getApplicationContext(), "Enter Valid Otp", Toast.LENGTH_SHORT).show();
        } else {
            isVerifyingOtp = true;
            verifyOtpBtn.setEnabled(false);
            verifyOtpBtn.setAlpha(0.5f); // Visual feedback
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.verifyOtp(phoneNumString, otpString, s1);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    // NO PROGRESS BAR
                    if (response.isSuccessful()) {
                        status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            Toast.makeText(getApplicationContext(), "OTP Verified Successfully!", Toast.LENGTH_LONG).show();
                            // Save user data to database (including passcode) then go to login
                            submitRegistarationDetails();
                        } else if (status.equalsIgnoreCase("Incorrect")) {
                            Toast.makeText(getApplicationContext(), "OTP Incorrect", Toast.LENGTH_LONG).show();
                            resetVerifyButton();
                        } else {
                            Toast.makeText(getApplicationContext(), "OTP verification failed", Toast.LENGTH_LONG).show();
                            resetVerifyButton();
                        }
                    } else {
                        Toast.makeText(getApplicationContext(), "Server error occurred", Toast.LENGTH_SHORT).show();
                        resetVerifyButton();
                    }
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getApplicationContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    // NO PROGRESS BAR
                    resetVerifyButton();
                }
            });
        }
        */
    }
    
    private void resetVerifyButton() {
        isVerifyingOtp = false;
        verifyOtpBtn.setEnabled(true);
        verifyOtpBtn.setAlpha(1.0f);
    }

    private void resendOtp() {
        // OTP RESEND COMMENTED OUT - NOT USED IN CURRENT FLOW
        Toast.makeText(getApplicationContext(), "OTP resend is currently disabled", Toast.LENGTH_SHORT).show();
        
        /* COMMENTED OUT OTP RESEND - WILL BE USED IN FUTURE
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.sendOtp(phoneNumString, s);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                // NO PROGRESS BAR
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
                // NO PROGRESS BAR
                Toast.makeText(getApplicationContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
            }
        });
        */
    }

    private void submitRegistarationDetails()
    {
        // Re-read values from UI to ensure they are current
        nameString = nameEdit.getText().toString().trim();
        phoneNumString = phoneNumberEdit.getText().toString().trim();
        passwordString = passwordEdit.getText().toString().trim();
        passcodeString = passcode_registration.getText().toString().trim();
        
        // Validate that all required fields are filled
        if (nameString.isEmpty() || phoneNumString.isEmpty() || passwordString.isEmpty() || passcodeString.isEmpty()) {
            Toast.makeText(getApplicationContext(), "Registration data is incomplete. Please try again.", Toast.LENGTH_LONG).show();
            resetVerifyButton();
            return;
        }
        
        // NO PROGRESS BAR - DIRECT API CALL
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.userRegistration(nameString, phoneNumString, passwordString, passcodeString,"",referid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                System.out.println("Ã°Å¸â€Â Registration API Response Code: " + response.code());
                System.out.println("Ã°Å¸â€Â Registration API Response Successful: " + response.isSuccessful());
                
                // NO PROGRESS BAR
                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        status = response.body().getStatus();
                        System.out.println("Ã°Å¸â€Â Registration API Status: " + status);
                        
                        if (status.equalsIgnoreCase("success")) {
                            // Auto-login: persist session and go directly to HomePage
                            String member_status = response.body().getMemberStatus();
                            String member_id = response.body().getMemberId();
                            SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails",Context.MODE_PRIVATE);
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putString("CustomerStatus",member_status);
                            editor.putString("CustomerId",member_id);
                            editor.apply();

                            // Show welcome dialog before navigating to dashboard
                            showWelcomeDialog();
                        } else {
                            System.out.println("Ã¢ÂÅ’ Registration failed with status: " + status);
                            // Check if it's a duplicate mobile/email error
                            if (status.equalsIgnoreCase("Failure")) {
                                String message = response.body().getMessage();
                                if (message != null && !message.isEmpty()) {
                                    Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG).show();
                                } else {
                                    Toast.makeText(getApplicationContext(), "Mobile number already exists", Toast.LENGTH_LONG).show();
                                }
                                // NO PROGRESS BAR // Ã°Å¸â€Â§ Fix: Hide progress bar when mobile already exists
                            } else {
                                Toast.makeText(getApplicationContext(), "Registration failed. Please try again.", Toast.LENGTH_LONG).show();
                                // NO PROGRESS BAR // Ã°Å¸â€Â§ Fix: Hide progress bar for other failures too
                            }
                        }
                    } else {
                        System.out.println("Ã¢ÂÅ’ Registration API Response body is null");
                        Toast.makeText(getApplicationContext(), "Server response is empty", Toast.LENGTH_SHORT).show();
                        // NO PROGRESS BAR
                    }
                } else {
                    System.out.println("Ã¢ÂÅ’ Registration API Failed with code: " + response.code());
                    Toast.makeText(getApplicationContext(), "Registration failed. Please try again.", Toast.LENGTH_LONG).show();
                    // NO PROGRESS BAR
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                System.out.println("Ã¢ÂÅ’ Registration API Network Failure: " + t.getMessage());
                System.out.println("Ã¢ÂÅ’ Registration API Network Failure Type: " + t.getClass().getSimpleName());
                Toast.makeText(getApplicationContext(), "Network error. Please check your connection and try again.", Toast.LENGTH_LONG).show();
                // NO PROGRESS BAR
            }
        });
    }

    private void showWelcomeDialog() {
        final Dialog welcomeDialog = new Dialog(this);
        welcomeDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        welcomeDialog.setContentView(R.layout.dialog_welcome);
        welcomeDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        if (welcomeDialog.getWindow() != null) {
            // Stronger dim behind dialog for better focus
            welcomeDialog.getWindow().setDimAmount(0.75f);
        }
        welcomeDialog.setCancelable(false);
        welcomeDialog.setCanceledOnTouchOutside(false);

        // Apply blur/dim on background
        final View rootView = getWindow().getDecorView().findViewById(android.R.id.content);
        final float originalAlpha = rootView.getAlpha();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            // Stronger blur for background
            rootView.setRenderEffect(RenderEffect.createBlurEffect(40f, 40f, Shader.TileMode.CLAMP));
        } else {
            // Heavier dim as fallback
            rootView.setAlpha(0.55f);
        }

        ImageView welcomeIcon = welcomeDialog.findViewById(R.id.welcomeIcon);
        TextView welcomeTitle = welcomeDialog.findViewById(R.id.welcomeTitle);
        TextView welcomeSubtitle = welcomeDialog.findViewById(R.id.welcomeSubtitle);
        Button btnOk = welcomeDialog.findViewById(R.id.btnWelcomeOk);

        // Animate icon with bounce effect
        Animation iconAnimation = AnimationUtils.loadAnimation(this, R.anim.welcome_icon_bounce);
        welcomeIcon.startAnimation(iconAnimation);

        // Animate dialog with fade in
        Animation dialogAnimation = AnimationUtils.loadAnimation(this, R.anim.welcome_fade_in);
        welcomeDialog.getWindow().getDecorView().startAnimation(dialogAnimation);

        // OK button click - navigate to dashboard
        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                welcomeDialog.dismiss();
                // Clear blur/alpha
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    rootView.setRenderEffect(null);
                } else {
                    rootView.setAlpha(originalAlpha);
                }
                Intent intent = new Intent(getApplicationContext(), HomePageActivity.class);
                startActivity(intent);
                finish();
            }
        });

        welcomeDialog.setOnDismissListener(dialog -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                rootView.setRenderEffect(null);
            } else {
                rootView.setAlpha(originalAlpha);
            }
        });

        welcomeDialog.show();
    }

}

