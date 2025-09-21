package com.kolkataffplayResultAp.Utils;

import android.content.Context;
import android.text.TextUtils;

// ML Kit imports removed to reduce APK size
// import androidx.annotation.NonNull;
// import com.google.android.gms.tasks.OnFailureListener;
// import com.google.android.gms.tasks.OnSuccessListener;
// import com.google.android.gms.tasks.Task;
// import com.google.mlkit.common.model.DownloadConditions;
// import com.google.mlkit.nl.translate.Translator;
// import com.google.mlkit.nl.translate.TranslatorOptions;
// import com.google.mlkit.nl.translate.TranslateLanguage;

// Unused imports removed
// import java.util.HashMap;
// import java.util.Locale;
// import java.util.Map;

public class TranslationManager {

	public interface TranslationCallback {
		void onTranslated(String translatedText);
	}

	private static TranslationManager instance;
	private final Context appContext;
	// ML Kit cache removed - no longer needed
	// private final Map<String, Translator> translatorsCache = new HashMap<>();

	private TranslationManager(Context context) {
		this.appContext = context.getApplicationContext();
	}

	public static synchronized TranslationManager getInstance(Context context) {
		if (instance == null) {
			instance = new TranslationManager(context);
		}
		return instance;
	}

	// ML Kit methods removed - now just returns original text
	// private String normalizeLang(String langCode) { ... }
	// private Translator getOrCreateTranslator(String targetLangCode) { ... }

	public void translateToAppLanguage(String text, TranslationCallback callback) {
		// ML Kit removed - just return original text
		callback.onTranslated(text);
	}

	public void translate(String text, String targetLangCode, TranslationCallback callback) {
		// ML Kit removed - just return original text
		callback.onTranslated(text);
	}
}


