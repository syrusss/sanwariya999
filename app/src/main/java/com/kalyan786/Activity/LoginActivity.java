package com.kalyan786.Activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.kalyan786.Classes.ProgressBar;
import com.kalyan786.Connection.ApiConfig;
import com.kalyan786.Connection.AppConfig;
import com.kalyan786.Fragments.RegistrationFragment;
import com.kalyan786.Models.AdminDetaisModel;
import com.kalyan786.Models.DataResponse;
import com.kalyan786.Mvvm.DataViewModel;
import com.kalyan786.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity implements View.OnClickListener {
    EditText mobileEdit,passwordEdit;
    TextView loginBtn;
    TextView registration,forgatePassword,txtwhatspno;
    String mobileNumString,passwordString;
    String status;
    ProgressBar progressBar;
    public static String name,mobileNumber;
    TextView toolbarAdminNumber, txtAddminEmail,txtAddminMobile,adminWhatsapp;
    DataViewModel mainViewModel;
    List<AdminDetaisModel> adminDetaisModels1=new ArrayList<>();
    Toolbar toolbarLogin;
    AppCompatCheckBox checkPassowrdShow;
    ImageView imgLoginWhatsapp;
    public String mobilenumber, whatsappno,telegramid;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);
        View view = this.getCurrentFocus();

        init();
        mutablelivedata();
        dail();
        chat();
        if (view!=null){
            InputMethodManager imm = (InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(),0);
        }


    }




    private void init(){
        progressBar = new ProgressBar(this);


        imgLoginWhatsapp = findViewById(R.id.imgLoginWhatsapp);

        mobileEdit = findViewById(R.id.phone_num_login);
        passwordEdit = findViewById(R.id.password_login);
        loginBtn = findViewById(R.id.loginBtn);
        txtAddminEmail = findViewById(R.id.txtAddminEmail);
        txtAddminMobile = findViewById(R.id.txtAddminMobile);
        adminWhatsapp= findViewById(R.id.adminWhatsapp);
        toolbarLogin = (Toolbar) findViewById(R.id.toolbarlogin);
        toolbarAdminNumber = toolbarLogin.findViewById(R.id.toolbarAdminNumber);
        registration = findViewById(R.id.newRegistrationTextView);
        forgatePassword = findViewById(R.id.forgatePasswordTextView);
        
        // Make "SignUp" bold in the registration text
        String fullText = "Don't have an account? SignUp Here";
        SpannableString spannableString = new SpannableString(fullText);
        int signUpStart = fullText.indexOf("SignUp");
        int signUpEnd = signUpStart + "SignUp".length();
        spannableString.setSpan(new StyleSpan(Typeface.BOLD), signUpStart, signUpEnd, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        registration.setText(spannableString);
        //getTextValue edit text
        checkPassowrdShow = findViewById(R.id.checkPassowrd);
        checkPassowrdShow.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if (!isChecked) {

                    passwordEdit.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    passwordEdit.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
            }
        });
        loginBtn.setOnClickListener(this);
        registration.setOnClickListener(this);
        forgatePassword.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.loginBtn) {
            login();
            closeKeyboard();
        } else if (view.getId() == R.id.newRegistrationTextView) {
            Intent intent = new Intent(LoginActivity.this, RegistrationFragment.class);
            intent.putExtra("typeId","1");
            startActivity(intent);
        } else if (view.getId() == R.id.forgatePasswordTextView) {
            Intent intent1 = new Intent(LoginActivity.this,ReplaceActivity.class);
            intent1.putExtra("typeId","2");
            startActivity(intent1);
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
        // Phone call functionality removed - no UI element available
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




    private void login(){
        mobileNumString = mobileEdit.getText().toString().trim();
        passwordString = passwordEdit.getText().toString().trim();
        if (mobileNumString.isEmpty()){mobileEdit.setError("Please enter mobile number");}
        else if(mobileNumString.length()!=10){ Toast.makeText(this, "Enter valid mobile number", Toast.LENGTH_SHORT).show(); }
        else if (passwordString.isEmpty()){passwordEdit.setError("Please enter password");}
        else{
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.getLoginDetails(mobileNumString,passwordString);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()){

                        status = response.body().getStatus();
                        name = response.body().getName();
                        mobileNumber = response.body().getMobile();
                        if (status.equalsIgnoreCase("success")){
                            SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails",MODE_PRIVATE);
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putString("CustomerId",response.body().getMemberId());
                            editor.commit();

                            // Immediately mark Online after successful login
                            try {
                                String memberId = response.body().getMemberId();
                                com.kalyan786.Connection.ApiConfig api = com.kalyan786.Connection.AppConfig.getRetrofit().create(com.kalyan786.Connection.ApiConfig.class);
                                api.setLoginStatus(memberId, "Online").enqueue(new retrofit2.Callback<com.kalyan786.Models.DataResponse>(){
                                    @Override 
                                    public void onResponse(retrofit2.Call<com.kalyan786.Models.DataResponse> call, retrofit2.Response<com.kalyan786.Models.DataResponse> response) {
                                        if (response.isSuccessful()) {
                                            android.util.Log.d("LoginStatus", "✅ User marked as Online successfully");
                                            if (response.body() != null) {
                                                android.util.Log.d("LoginStatus", "📊 Response: " + response.body().getMessage());
                                            }
                                        } else {
                                            android.util.Log.e("LoginStatus", "❌ Failed to mark user as Online - HTTP " + response.code() + ": " + response.message());
                                        }
                                    }
                                    @Override 
                                    public void onFailure(retrofit2.Call<com.kalyan786.Models.DataResponse> call, Throwable t) {
                                        android.util.Log.e("LoginStatus", "❌ Network error marking user as Online: " + t.getMessage());
                                    }
                                });
                            } catch (Exception e) {
                                android.util.Log.e("LoginStatus", "❌ Exception marking user as Online: " + e.getMessage());
                            }
                            Toast.makeText(LoginActivity.this, "Login Successfully", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(LoginActivity.this, HomePageActivity.class));
                            finish();
                        }
                        else if (status.equalsIgnoreCase("suspended"))
                        {
                            Toast.makeText(LoginActivity.this, "Account has been suspended by admin", Toast.LENGTH_SHORT).show();
                        }
                        else
                        {
                            Toast.makeText(LoginActivity.this, "Please Enter Valid Details!", Toast.LENGTH_SHORT).show();
                        }
                    }progressBar.hideDiaolg();
                }
                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(LoginActivity.this, "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                }
            });
        }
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
                        String email=adminDetaisModels1.get(0).getContact_email();
                        whatsappno=adminDetaisModels1.get(0).getWhatsappNumber();
                        telegramid=adminDetaisModels.get(0).getTelegram_id();
                        toolbarAdminNumber.setText("Games "+mobilenumber);
                        txtAddminEmail.setText("Email: "+email);
                        txtAddminMobile.setText(mobilenumber);
                        adminWhatsapp.setText(whatsappno);

                    }
                }

            }
        });


    }

    @Override
    public void onBackPressed() {
        final AlertDialog.Builder builder = new AlertDialog.Builder(this);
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
            }
        });
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }










    private void closeKeyboard(){
        View view = this.getCurrentFocus();
        if (view != null){
            InputMethodManager imm = (InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(),0);
        }
    }


}


