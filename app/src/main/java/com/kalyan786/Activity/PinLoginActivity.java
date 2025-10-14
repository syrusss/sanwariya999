package com.kalyan786.Activity;

import android.Manifest;
import android.annotation.TargetApi;
import android.app.KeyguardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.security.keystore.KeyProperties;
import android.text.Editable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;


import com.kalyan786.Classes.ProgressBar;
import com.kalyan786.Connection.ApiConfig;
import com.kalyan786.Connection.AppConfig;
import com.kalyan786.Models.DataResponse;
import com.kalyan786.R;
import com.kalyan786.Utility.FingerprintHandler;
import com.poovam.pinedittextfield.CirclePinField;

import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PinLoginActivity extends AppCompatActivity implements View.OnClickListener {
 TextView button1,button2,button3,button4,button5,button6,button7,button8,button9,button0,btn_clr;
//    PinView edtPin;
    CirclePinField edtPin;

 String str_passcode;
 TextView txtForgot,txtBackLogin;
 String memberId;
 ImageView btn_bakcpress;
 ProgressBar progressBar;

    private TextView mHeadingLabel;
    private ImageView mFingerprintImage;
    private TextView mParaLabel;

    private FingerprintManager fingerprintManager;
    private KeyguardManager keyguardManager;

    private KeyStore keyStore;
    private Cipher cipher;
    private String KEY_NAME = "AndroidKey";
    RelativeLayout layoutFingerPrint;
    TextView txtwhatspno,txtCancel;
    boolean isbioenabled=true;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pin_login);
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        System.out.println("Ã°Å¸â€Â PinLogin - Stored Member ID: " + memberId);
        
        // REMOVED: This was causing login failures by forcing member ID to "1"
        // REMOVED: This was causing login failures by forcing member ID to "1"
        // if (!memberId.equals("1")) {
        //     System.out.println("Ã°Å¸â€"Â§ Fixing Member ID from " + memberId + " to 1");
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
//        biometricx();
        progressBar = new ProgressBar(this);
    }
    public void finds()
    {
        button1=findViewById(R.id.button1);
        button2=findViewById(R.id.button2);
        button3=findViewById(R.id.button3);
        button4=findViewById(R.id.button4);
        button5=findViewById(R.id.button5);
        button6=findViewById(R.id.button6);
        button7=findViewById(R.id.button7);
        button8=findViewById(R.id.button8);
        button9=findViewById(R.id.button9);
        button0=findViewById(R.id.button0);
        btn_bakcpress=findViewById(R.id.btn_bakcpress);
        btn_clr=findViewById(R.id.btn_clr);

        txtCancel= findViewById(R.id.txtCancel);
        txtCancel.setOnClickListener(this);
        txtBackLogin=findViewById(R.id.txtBackLogin);
        txtBackLogin.setOnClickListener(this);
        
        // Make "Login" word bold in the text
        String text = "Back to Login? Click Here";
        SpannableString spannableString = new SpannableString(text);
        int startIndex = text.indexOf("Login");
        int endIndex = startIndex + "Login".length();
        spannableString.setSpan(new StyleSpan(android.graphics.Typeface.BOLD), startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        txtBackLogin.setText(spannableString);
        button1.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        button4.setOnClickListener(this);
        button5.setOnClickListener(this);
        button6.setOnClickListener(this);
        button7.setOnClickListener(this);
        button8.setOnClickListener(this);
        button9.setOnClickListener(this);
        button0.setOnClickListener(this);
        btn_clr.setOnClickListener(this);
        btn_bakcpress.setOnClickListener(this);
        layoutFingerPrint=findViewById(R.id.layoutFingerPrint);
        layoutFingerPrint.setOnClickListener(this);
        edtPin=findViewById(R.id.edtPin);
//        btnNext=findViewById(R.id.btnNext);
//        btnNext.setOnClickListener(this);
        txtForgot=findViewById(R.id.txtForgot);
        txtForgot.setOnClickListener(this);
        edtPin.setFocusable(false);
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
    public void biometricx()
    {
        if(isbioenabled)
        {
            mHeadingLabel = (TextView) findViewById(R.id.headingLabel);
            mFingerprintImage = (ImageView) findViewById(R.id.fingerprintImage);
            mParaLabel = (TextView) findViewById(R.id.paraLabel);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {

                fingerprintManager = (FingerprintManager) getSystemService(FINGERPRINT_SERVICE);
                keyguardManager = (KeyguardManager) getSystemService(KEYGUARD_SERVICE);

                if (!fingerprintManager.isHardwareDetected()) {

                    mParaLabel.setText("Fingerprint Scanner not detected in Device");

                } else if (ContextCompat.checkSelfPermission(this, Manifest.permission.USE_FINGERPRINT) != PackageManager.PERMISSION_GRANTED) {

                    mParaLabel.setText("Permission not granted to use Fingerprint Scanner");

                } else if (!keyguardManager.isKeyguardSecure()) {

                    mParaLabel.setText("Add Lock to your Phone in Settings");

                } else if (!fingerprintManager.hasEnrolledFingerprints()) {

                    mParaLabel.setText("You should add atleast 1 Fingerprint to use this Feature");

                } else {

                    mParaLabel.setText("Touch the fingerprint sensor");
                    generateKey();
                    if (cipherInit()) {
                        FingerprintManager.CryptoObject cryptoObject = new FingerprintManager.CryptoObject(cipher);
                        FingerprintHandler fingerprintHandler = new FingerprintHandler(this);
                        fingerprintHandler.startAuth(fingerprintManager, cryptoObject);
                    }
                }

            }
        }

    }

    @TargetApi(Build.VERSION_CODES.M)
    private void generateKey() {

        try {

            keyStore = KeyStore.getInstance("AndroidKeyStore");
            KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore");
            keyStore.load(null);
            keyGenerator.init(new
                    KeyGenParameterSpec.Builder(KEY_NAME,
                    KeyProperties.PURPOSE_ENCRYPT |
                            KeyProperties.PURPOSE_DECRYPT)
                    .setBlockModes(KeyProperties.BLOCK_MODE_CBC)
                    .setUserAuthenticationRequired(true)
                    .setEncryptionPaddings(
                            KeyProperties.ENCRYPTION_PADDING_PKCS7)
                    .build());
            keyGenerator.generateKey();

        }
        catch (KeyStoreException | IOException | CertificateException
                | NoSuchAlgorithmException | InvalidAlgorithmParameterException
                | NoSuchProviderException e)
        {
            e.printStackTrace();
        }

    }

    @TargetApi(Build.VERSION_CODES.M)
    public boolean cipherInit()
    {
        try
        {
            cipher = Cipher.getInstance(KeyProperties.KEY_ALGORITHM_AES + "/" + KeyProperties.BLOCK_MODE_CBC + "/" + KeyProperties.ENCRYPTION_PADDING_PKCS7);
        }
        catch (NoSuchAlgorithmException | NoSuchPaddingException e)
        {
            throw new RuntimeException("Failed to get Cipher", e);
        }


        try
        {
            keyStore.load(null);
            SecretKey key = (SecretKey) keyStore.getKey(KEY_NAME, null);
            cipher.init(Cipher.ENCRYPT_MODE, key);
            return true;

        } catch (KeyPermanentlyInvalidatedException e) {
            return false;
        } catch (KeyStoreException | CertificateException | UnrecoverableKeyException | IOException | NoSuchAlgorithmException | InvalidKeyException e) {
            throw new RuntimeException("Failed to init Cipher", e);
        }

    }
    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.button1) {
            edtPin.setText(edtPin.getText() + "1");
        } else if (view.getId() == R.id.button2) {
            edtPin.setText(edtPin.getText() + "2");
        } else if (view.getId() == R.id.button3) {
            edtPin.setText(edtPin.getText() + "3");
        } else if (view.getId() == R.id.button4) {
            edtPin.setText(edtPin.getText() + "4");
        } else if (view.getId() == R.id.button5) {
            edtPin.setText(edtPin.getText() + "5");
        } else if (view.getId() == R.id.button6) {
            edtPin.setText(edtPin.getText() + "6");
        } else if (view.getId() == R.id.button7) {
            edtPin.setText(edtPin.getText() + "7");
        } else if (view.getId() == R.id.button8) {
            edtPin.setText(edtPin.getText() + "8");
        } else if (view.getId() == R.id.button9) {
            edtPin.setText(edtPin.getText() + "9");
        } else if (view.getId() == R.id.button0) {
            edtPin.setText(edtPin.getText() + "0");
        } else if (view.getId() == R.id.btn_bakcpress) {
            if (!edtPin.getText().toString().isEmpty())
            {
                edtPin.setText(edtPin.getText().toString().trim().substring(0, edtPin.getText().toString().length() - 1));
            }
        } else if (view.getId() == R.id.btn_clr) {
            edtPin.getText().clear();
        } else if (view.getId() == R.id.txtCancel) {
            layoutFingerPrint.setVisibility(View.GONE);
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
                            com.kalyan786.Connection.ApiConfig api = com.kalyan786.Connection.AppConfig.getRetrofit().create(com.kalyan786.Connection.ApiConfig.class);
                            api.setLoginStatus(memberId, "Online").enqueue(new retrofit2.Callback<com.kalyan786.Models.DataResponse>(){
                                @Override 
                                public void onResponse(retrofit2.Call<com.kalyan786.Models.DataResponse> call, retrofit2.Response<com.kalyan786.Models.DataResponse> response) {
                                    if (response.isSuccessful() && response.body() != null) {
                                        if (response.body().isSuccess()) {
                                            android.util.Log.d("LoginStatus", "✅ User marked as Online successfully (PIN Login): " + response.body().getApiMessage());
                                        } else {
                                            android.util.Log.w("LoginStatus", "⚠️ Login status update failed (PIN Login): " + response.body().getApiMessage());
                                        }
                                    } else {
                                        android.util.Log.e("LoginStatus", "❌ HTTP error marking user as Online (PIN Login): " + (response.isSuccessful() ? "Response body null" : response.code()));
                                    }
                                }
                                @Override 
                                public void onFailure(retrofit2.Call<com.kalyan786.Models.DataResponse> call, Throwable t) {
                                    android.util.Log.e("LoginStatus", "❌ Network error marking user as Online (PIN Login): " + t.getMessage());
                                }
                            });
                        } catch (Exception e) {
                            android.util.Log.e("LoginStatus", "❌ Exception marking user as Online (PIN Login): " + e.getMessage());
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


