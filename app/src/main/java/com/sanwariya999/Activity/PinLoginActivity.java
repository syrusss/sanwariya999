package com.sanwariya999.Activity;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.R;
import com.poovam.pinedittextfield.CirclePinField;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PinLoginActivity extends AppCompatActivity implements View.OnClickListener {
    CirclePinField edtPin;

 String str_passcode;
 TextView txtForgot,txtBackLogin,txtChangeMPIN,btnLogin;
 String memberId;
 ProgressBar progressBar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pin_login);
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â PinLogin - Stored Member ID: " + memberId);
        
        // Conditionally load logo with size cap on low-RAM devices
        try {
            ImageView logo = findViewById(R.id.img_logo);
            if (logo != null) {
                ActivityManager am = (ActivityManager) getSystemService(Activity.ACTIVITY_SERVICE);
                boolean lowRam = android.os.Build.VERSION.SDK_INT >= 19 && am != null && am.isLowRamDevice();
                RequestManager rm = Glide.with(this);
                RequestBuilder<Drawable> rb = rm.load(R.drawable.finalizelogo);
                if (lowRam) {
                    rb = rb.fitCenter().override(512, 512);
                } else {
                    rb = rb.fitCenter();
                }
                rb.into(logo);
            }
        } catch (Exception ignored) {
        }

        // REMOVED: This was causing login failures by forcing member ID to "1"
        // REMOVED: This was causing login failures by forcing member ID to "1"
        // if (!memberId.equals("1")) {
        //     System.out.println("ÃƒÂ°Ã…Â¸Ã¢â‚¬"Ã‚Â§ Fixing Member ID from " + memberId + " to 1");
        //     SharedPreferences.Editor editor = sharedPreferences.edit();
        //     editor.putString("CustomerId", "1");
        //     editor.apply();
        //     memberId = "1";
        // }
        
        init();
    }
    public void init()
    {
        finds();
        progressBar = new ProgressBar(this);
    }
    public void finds()
    {
        edtPin=findViewById(R.id.edtPin);
        txtForgot=findViewById(R.id.txtForgot);
        txtForgot.setOnClickListener(this);
        txtChangeMPIN=findViewById(R.id.txtChangeMPIN);
        txtChangeMPIN.setOnClickListener(this);
        btnLogin=findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(this);
        txtBackLogin=findViewById(R.id.txtBackLogin);
        txtBackLogin.setOnClickListener(this);
        
        // Make "Login" word bold in the text
        String text = "Back to Login? Click Here";
        SpannableString spannableString = new SpannableString(text);
        int startIndex = text.indexOf("Login");
        int endIndex = startIndex + "Login".length();
        spannableString.setSpan(new StyleSpan(android.graphics.Typeface.BOLD), startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        txtBackLogin.setText(spannableString);
        
        edtPin.setFocusable(true);
        edtPin.setFocusableInTouchMode(true);
        str_passcode = edtPin.getText().toString();
        edtPin.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (s.toString().length() == 4)
                {
                    setPasscode();
                    edtPin.getText().clear();

                }
            }
        });
    }
    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.btnLogin) {
            // Login button clicked - submit if PIN is 4 digits
            if (edtPin.getText().toString().length() == 4) {
                setPasscode();
                edtPin.getText().clear();
            } else {
                Toast.makeText(PinLoginActivity.this, "Please enter 4-digit MPIN", Toast.LENGTH_SHORT).show();
            }
        } else if (view.getId() == R.id.txtChangeMPIN) {
            Intent intent1 = new Intent(PinLoginActivity.this,ForgatePasscodeActivity.class);
            startActivity(intent1);
        } else if (view.getId() == R.id.txtForgot) {
            Intent intent1 = new Intent(PinLoginActivity.this,ForgatePasscodeActivity.class);
            startActivity(intent1);
        } else if (view.getId() == R.id.txtBackLogin) {
            Intent intent2 = new Intent(PinLoginActivity.this,LoginActivity.class);
            startActivity(intent2);
        }
    }

    public void setPasscode()
    {
        str_passcode = edtPin.getText().toString();
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getPasscode(memberId,str_passcode);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()){
                    progressBar.hideDiaolg();
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success"))
                    {
                        // Mark user as Online after successful PIN login
                        try {
                            com.sanwariya999.Connection.ApiConfig api = com.sanwariya999.Connection.AppConfig.getRetrofit().create(com.sanwariya999.Connection.ApiConfig.class);
                            api.setLoginStatus(memberId, "Online").enqueue(new retrofit2.Callback<com.sanwariya999.Models.UpdateStatusResponse>(){
                                @Override 
                                public void onResponse(retrofit2.Call<com.sanwariya999.Models.UpdateStatusResponse> call, retrofit2.Response<com.sanwariya999.Models.UpdateStatusResponse> response) {
                                    if (response.isSuccessful() && response.body() != null) {
                                        if (response.body().isSuccess()) {
                                            android.util.Log.d("LoginStatus", "âœ… User marked as Online successfully (PIN Login): " + response.body().getMessage());
                                        } else {
                                            android.util.Log.w("LoginStatus", "âš ï¸ Login status update failed (PIN Login): " + response.body().getMessage());
                                        }
                                    } else {
                                        android.util.Log.e("LoginStatus", "âŒ HTTP error marking user as Online (PIN Login): " + (response.isSuccessful() ? "Response body null" : response.code()));
                                    }
                                }
                                @Override 
                                public void onFailure(retrofit2.Call<com.sanwariya999.Models.UpdateStatusResponse> call, Throwable t) {
                                    android.util.Log.e("LoginStatus", "âŒ Network error marking user as Online (PIN Login): " + t.getMessage());
                                }
                            });
                        } catch (Exception e) {
                            android.util.Log.e("LoginStatus", "âŒ Exception marking user as Online (PIN Login): " + e.getMessage());
                        }
                        
                        startActivity(new Intent(PinLoginActivity.this,HomePageActivity.class));
                    }
                    else {
                        Toast.makeText(PinLoginActivity.this, "Enter Valid Passcode", Toast.LENGTH_SHORT).show();
                    }

                }
            }
            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(PinLoginActivity.this, "Network Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
            }
        });

    }

    @Override
    public void onBackPressed() {
        final AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.AlertDialogTheme);

        builder.setCancelable(false);
        builder.setMessage("Are you sure you want exist in App");
        builder.setTitle("Alert");
        builder.setIcon(R.drawable.warning_icon);
        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        builder.setPositiveButton("Confirm", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent(Intent.ACTION_MAIN);
                intent.addCategory(Intent.CATEGORY_HOME);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finishAffinity();
            }
        });
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }

}


