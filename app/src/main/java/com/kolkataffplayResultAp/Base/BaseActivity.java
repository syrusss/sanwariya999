package com.kolkataffplayResultAp.Base;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.kolkataffplayResultAp.Utils.LanguageManager;

public class BaseActivity extends AppCompatActivity {
    
    protected LanguageManager languageManager;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        languageManager = LanguageManager.getInstance(this);
        languageManager.applyLanguage(this);
    }
    
    @Override
    protected void attachBaseContext(Context newBase) {
        languageManager = LanguageManager.getInstance(newBase);
        String currentLanguage = languageManager.getCurrentLanguage();
        languageManager.updateLanguage(newBase, currentLanguage);
        super.attachBaseContext(newBase);
    }
    
    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        languageManager.applyLanguage(this);
    }
    
    protected void changeLanguage(String languageCode) {
        languageManager.setLanguage(this, languageCode);
        recreate();
    }
}
