package com.kolkataffplayResultAp.Utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.preference.PreferenceManager;

import java.util.Locale;

public class LanguageManager {
    
    private static final String SELECTED_LANGUAGE = "selected_language";
    private static final String DEFAULT_LANGUAGE = "en";
    
    // Language codes for all supported languages
    public static final String ENGLISH = "en";
    public static final String HINDI = "hi";
    public static final String BENGALI = "bn";
    public static final String TELUGU = "te";
    public static final String MARATHI = "mr";
    public static final String TAMIL = "ta";
    public static final String GUJARATI = "gu";
    public static final String URDU = "ur";
    public static final String KANNADA = "kn";
    public static final String ODIA = "or";
    public static final String PUNJABI = "pa";
    public static final String MALAYALAM = "ml";
    public static final String ASSAMESE = "as";
    
    private static LanguageManager instance;
    private SharedPreferences preferences;
    
    private LanguageManager(Context context) {
        preferences = PreferenceManager.getDefaultSharedPreferences(context);
    }
    
    public static LanguageManager getInstance(Context context) {
        if (instance == null) {
            instance = new LanguageManager(context);
        }
        return instance;
    }
    
    public void setLanguage(Context context, String languageCode) {
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(SELECTED_LANGUAGE, languageCode);
        editor.apply();
        
        updateLanguage(context, languageCode);
    }
    
    public String getCurrentLanguage() {
        return preferences.getString(SELECTED_LANGUAGE, DEFAULT_LANGUAGE);
    }
    
    public void updateLanguage(Context context, String languageCode) {
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);
        
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            configuration.setLocale(locale);
        } else {
            configuration.locale = locale;
        }
        
        // Force update the configuration
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        
        // Also update the context's configuration
        if (context instanceof android.content.ContextWrapper) {
            android.content.Context baseContext = ((android.content.ContextWrapper) context).getBaseContext();
            if (baseContext != null) {
                Resources baseResources = baseContext.getResources();
                baseResources.updateConfiguration(configuration, baseResources.getDisplayMetrics());
            }
        }
    }
    
    public void applyLanguage(Context context) {
        String languageCode = getCurrentLanguage();
        updateLanguage(context, languageCode);
    }
    
    public static String getLanguageDisplayName(String languageCode) {
        switch (languageCode) {
            case ENGLISH:
                return "English";
            case HINDI:
                return "हिन्दी";
            case BENGALI:
                return "বাংলা";
            case TELUGU:
                return "తెలుగు";
            case MARATHI:
                return "मराठी";
            case TAMIL:
                return "தமிழ்";
            case GUJARATI:
                return "ગુજરાતી";
            case URDU:
                return "اردو";
            case KANNADA:
                return "ಕನ್ನಡ";
            case ODIA:
                return "ଓଡ଼ିଆ";
            case PUNJABI:
                return "ਪੰਜਾਬੀ";
            case MALAYALAM:
                return "മലയാളം";
            case ASSAMESE:
                return "অসমীয়া";
            default:
                return "English";
        }
    }
    
    public static String[] getAllLanguageCodes() {
        return new String[]{
            ENGLISH, HINDI, BENGALI, TELUGU, MARATHI, TAMIL, GUJARATI,
            URDU, KANNADA, ODIA, PUNJABI, MALAYALAM, ASSAMESE
        };
    }
    
    public static String[] getAllLanguageNames() {
        return new String[]{
            getLanguageDisplayName(ENGLISH),
            getLanguageDisplayName(HINDI),
            getLanguageDisplayName(BENGALI),
            getLanguageDisplayName(TELUGU),
            getLanguageDisplayName(MARATHI),
            getLanguageDisplayName(TAMIL),
            getLanguageDisplayName(GUJARATI),
            getLanguageDisplayName(URDU),
            getLanguageDisplayName(KANNADA),
            getLanguageDisplayName(ODIA),
            getLanguageDisplayName(PUNJABI),
            getLanguageDisplayName(MALAYALAM),
            getLanguageDisplayName(ASSAMESE)
        };
    }
}
