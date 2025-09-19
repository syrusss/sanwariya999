package com.kolkataffplayResultAp.Utils;

import android.content.Context;
import android.text.TextUtils;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.nl.translate.Translator;
import com.google.mlkit.nl.translate.TranslatorOptions;
import com.google.mlkit.nl.translate.TranslateLanguage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class TranslationManager {

	public interface TranslationCallback {
		void onTranslated(String translatedText);
	}

	private static TranslationManager instance;
	private final Context appContext;
	private final Map<String, Translator> translatorsCache = new HashMap<>();

	private TranslationManager(Context context) {
		this.appContext = context.getApplicationContext();
	}

	public static synchronized TranslationManager getInstance(Context context) {
		if (instance == null) {
			instance = new TranslationManager(context);
		}
		return instance;
	}

	private String normalizeLang(String langCode) {
		if (TextUtils.isEmpty(langCode)) return Locale.ENGLISH.getLanguage();
		// Map app language codes to MLKit codes where necessary
		// ML Kit expects ISO 639-1 codes. Most of our codes already match.
		return langCode;
	}

	private Translator getOrCreateTranslator(String targetLangCode) {
		String normalizedTarget = normalizeLang(targetLangCode);
		String key = "en->" + normalizedTarget;
		Translator translator = translatorsCache.get(key);
		if (translator != null) return translator;

		TranslatorOptions options = new TranslatorOptions.Builder()
				.setSourceLanguage(TranslateLanguage.ENGLISH)
				.setTargetLanguage(normalizedTarget)
				.build();
		translator = com.google.mlkit.nl.translate.Translation.getClient(options);
		translatorsCache.put(key, translator);
		return translator;
	}

	public void translateToAppLanguage(String text, TranslationCallback callback) {
		if (TextUtils.isEmpty(text)) {
			callback.onTranslated(text);
			return;
		}
		String targetLang = LanguageManager.getInstance(appContext).getCurrentLanguage();
		translate(text, targetLang, callback);
	}

	public void translate(String text, String targetLangCode, TranslationCallback callback) {
		if (TextUtils.isEmpty(text)) {
			callback.onTranslated(text);
			return;
		}
		Translator translator = getOrCreateTranslator(targetLangCode);
		DownloadConditions conditions = new DownloadConditions.Builder().requireWifi().build();
		translator.downloadModelIfNeeded(conditions)
				.addOnSuccessListener(new OnSuccessListener<Void>() {
					@Override
					public void onSuccess(Void unused) {
						Task<String> task = translator.translate(text)
								.addOnSuccessListener(new OnSuccessListener<String>() {
									@Override
									public void onSuccess(String s) {
										callback.onTranslated(s);
									}
								})
								.addOnFailureListener(new OnFailureListener() {
									@Override
									public void onFailure(@NonNull Exception e) {
										callback.onTranslated(text);
									}
								});
					}
				})
				.addOnFailureListener(new OnFailureListener() {
					@Override
					public void onFailure(@NonNull Exception e) {
						callback.onTranslated(text);
					}
				});
	}
}


