package com.kalyan786.AdapterClasses;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kalyan786.R;
import com.kalyan786.Models.TransectionHistoryModel;


import java.util.List;

public class TransectionHistoryAdapter extends RecyclerView.Adapter<TransectionHistoryAdapter.Holder> {
    Context context;
    List<TransectionHistoryModel> list;
    TransectionHistoryModel model;
    String trasectionType;

    public TransectionHistoryAdapter(Context context, List<TransectionHistoryModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.transection_history_row, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        model = list.get(position);
        trasectionType = model.getTransaction_type();
        
        // Build comprehensive title with market and game information
        StringBuilder titleBuilder = new StringBuilder();
        if (model.getMarket_name() != null && !model.getMarket_name().isEmpty()) {
            titleBuilder.append(model.getMarket_name());
        }
        if (model.getGame_name() != null && !model.getGame_name().isEmpty()) {
            if (titleBuilder.length() > 0) {
                titleBuilder.append(" - ");
            }
            titleBuilder.append(model.getGame_name());
        }
        if (titleBuilder.length() == 0) {
            titleBuilder.append(model.getTitle() != null ? model.getTitle() : "Transaction");
        }
        
        holder.transection_title.setText(titleBuilder.toString());
        
        // Set transaction amount with proper color
        String bat_amount = model.getTransaction_amount();
        holder.batAmount.setText("\u20B9" + bat_amount + " Funds ");
        
        if (trasectionType.equalsIgnoreCase("Add")) {
            holder.batAmount.setTextColor(Color.parseColor("#AB47BC"));
        } else if (trasectionType.equalsIgnoreCase("Sub")) {
            holder.batAmount.setTextColor(Color.parseColor("#FF0000"));
        } else {
            holder.batAmount.setTextColor(Color.parseColor("#FFFFFF"));
        }
        
        // Build detailed information string
        StringBuilder detailBuilder = new StringBuilder();
        if (model.getBat_number() != null && !model.getBat_number().isEmpty()) {
            // Clean the bat_number to remove "Bat Number" text if present
            String cleanBetNumber = model.getBat_number();
            if (cleanBetNumber.toLowerCase().contains("bat number")) {
                cleanBetNumber = cleanBetNumber.replaceAll("(?i)bat number\\s*", "").trim();
            }
            detailBuilder.append("Bet: ").append(cleanBetNumber);
        }
        if (model.getTransaction_update_date() != null && !model.getTransaction_update_date().isEmpty()) {
            if (detailBuilder.length() > 0) {
                detailBuilder.append(" â€¢ ");
            }
            detailBuilder.append(model.getTransaction_update_date());
        }
        
        holder.batDate.setText(detailBuilder.toString());
        // Type and ID fields removed as requested
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView transection_title, batAmount, batDate;

        public Holder(@NonNull View itemView) {
            super(itemView);
            transection_title = itemView.findViewById(R.id.transection_title);
            batAmount = itemView.findViewById(R.id.history_bat_amount);
            batDate = itemView.findViewById(R.id.history_bat_date);
        }
    }
}

