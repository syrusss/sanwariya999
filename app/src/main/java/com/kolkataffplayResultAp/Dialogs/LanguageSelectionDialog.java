package com.kolkataffplayResultAp.Dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.Utils.LanguageManager;

import java.util.ArrayList;
import java.util.List;

public class LanguageSelectionDialog extends Dialog {
    
    private Context context;
    private LanguageManager languageManager;
    private OnLanguageSelectedListener listener;
    private String selectedLanguage;
    private LanguageAdapter adapter;
    
    public interface OnLanguageSelectedListener {
        void onLanguageSelected(String languageCode);
    }
    
    public LanguageSelectionDialog(@NonNull Context context, OnLanguageSelectedListener listener) {
        super(context);
        this.context = context;
        this.listener = listener;
        this.languageManager = LanguageManager.getInstance(context);
        this.selectedLanguage = languageManager.getCurrentLanguage();
    }
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_language_selection);
        
        initViews();
        setupRecyclerView();
    }
    
    private void initViews() {
        RecyclerView rvLanguages = findViewById(R.id.rv_languages);
        Button btnCancel = findViewById(R.id.btn_cancel);
        Button btnApply = findViewById(R.id.btn_apply);
        
        btnCancel.setOnClickListener(v -> dismiss());
        
        btnApply.setOnClickListener(v -> {
            if (listener != null) {
                listener.onLanguageSelected(selectedLanguage);
            }
            dismiss();
        });
    }
    
    private void setupRecyclerView() {
        RecyclerView rvLanguages = findViewById(R.id.rv_languages);
        rvLanguages.setLayoutManager(new LinearLayoutManager(context));
        
        String[] languageCodes = LanguageManager.getAllLanguageCodes();
        String[] languageNames = LanguageManager.getAllLanguageNames();
        
        List<LanguageItem> languageItems = new ArrayList<>();
        for (int i = 0; i < languageCodes.length; i++) {
            languageItems.add(new LanguageItem(languageCodes[i], languageNames[i]));
        }
        
        adapter = new LanguageAdapter(languageItems);
        rvLanguages.setAdapter(adapter);
    }
    
    private class LanguageItem {
        String code;
        String name;
        
        LanguageItem(String code, String name) {
            this.code = code;
            this.name = name;
        }
    }
    
    private class LanguageAdapter extends RecyclerView.Adapter<LanguageAdapter.LanguageViewHolder> {
        private List<LanguageItem> languageItems;
        
        LanguageAdapter(List<LanguageItem> languageItems) {
            this.languageItems = languageItems;
        }
        
        @NonNull
        @Override
        public LanguageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_language_selection, parent, false);
            return new LanguageViewHolder(view);
        }
        
        @Override
        public void onBindViewHolder(@NonNull LanguageViewHolder holder, int position) {
            LanguageItem item = languageItems.get(position);
            holder.tvLanguageName.setText(item.name);
            holder.tvLanguageCode.setText(item.code.toUpperCase());
            
            // Set flag icon based on language code
            int flagResource = getFlagResource(item.code);
            holder.ivLanguageFlag.setImageResource(flagResource);
            
            boolean isSelected = item.code.equals(selectedLanguage);
            holder.itemView.setSelected(isSelected);
            
            if (isSelected) {
                holder.itemView.setBackgroundColor(context.getResources().getColor(R.color.chartt));
            } else {
                holder.itemView.setBackgroundColor(context.getResources().getColor(R.color.white));
            }
            
            holder.itemView.setOnClickListener(v -> {
                android.util.Log.d("LanguageDialog", "Language clicked: " + item.name + " (" + item.code + ")");
                selectedLanguage = item.code;
                notifyDataSetChanged();
                
                // Apply language change immediately
                if (listener != null) {
                    android.util.Log.d("LanguageDialog", "Calling listener with language: " + selectedLanguage);
                    listener.onLanguageSelected(selectedLanguage);
                    dismiss(); // Close dialog after selection
                }
            });
        }
        
        private int getFlagResource(String languageCode) {
            switch (languageCode) {
                case LanguageManager.ENGLISH:
                    return R.drawable.flag_english;
                case LanguageManager.HINDI:
                    return R.drawable.flag_hindi;
                case LanguageManager.BENGALI:
                    return R.drawable.flag_bengali;
                case LanguageManager.TELUGU:
                    return R.drawable.flag_telugu;
                case LanguageManager.MARATHI:
                    return R.drawable.flag_marathi;
                case LanguageManager.TAMIL:
                    return R.drawable.flag_tamil;
                case LanguageManager.GUJARATI:
                    return R.drawable.flag_gujarati;
                case LanguageManager.URDU:
                    return R.drawable.flag_urdu;
                case LanguageManager.KANNADA:
                    return R.drawable.flag_kannada;
                case LanguageManager.ODIA:
                    return R.drawable.flag_odia;
                case LanguageManager.PUNJABI:
                    return R.drawable.flag_punjabi;
                case LanguageManager.MALAYALAM:
                    return R.drawable.flag_malayalam;
                case LanguageManager.ASSAMESE:
                    return R.drawable.flag_assamese;
                default:
                    return R.drawable.flag_english;
            }
        }
        
        @Override
        public int getItemCount() {
            return languageItems.size();
        }
        
        class LanguageViewHolder extends RecyclerView.ViewHolder {
            TextView tvLanguageName;
            TextView tvLanguageCode;
            ImageView ivLanguageFlag;
            
            LanguageViewHolder(@NonNull View itemView) {
                super(itemView);
                tvLanguageName = itemView.findViewById(R.id.tv_language_name);
                tvLanguageCode = itemView.findViewById(R.id.tv_language_code);
                ivLanguageFlag = itemView.findViewById(R.id.iv_language_flag);
            }
        }
    }
}
