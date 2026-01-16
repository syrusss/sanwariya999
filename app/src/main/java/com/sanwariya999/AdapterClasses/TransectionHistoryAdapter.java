package com.sanwariya999.AdapterClasses;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.sanwariya999.R;
import com.sanwariya999.Models.TransectionHistoryModel;

import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

public class TransectionHistoryAdapter extends RecyclerView.Adapter<TransectionHistoryAdapter.Holder> {
    Context context;
    List<TransectionHistoryModel> list;
    TransectionHistoryModel model;
    String trasectionType;

    public TransectionHistoryAdapter(Context context, List<TransectionHistoryModel> list) {
        this.context = context;
        this.list = list;
    }

    private String formatDate(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return "N/A";
        }

        try {
            // Try multiple input date formats to handle different server responses
            SimpleDateFormat[] inputFormats = {
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()),
                    new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()),
                    new SimpleDateFormat("dd-MM-yyyy HH:mm:ss", Locale.getDefault()),
                    new SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.getDefault()),
                    new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()),
                    new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()),
                    new SimpleDateFormat("MM/dd/yyyy HH:mm:ss", Locale.getDefault()),
                    new SimpleDateFormat("MM/dd/yyyy HH:mm", Locale.getDefault())
            };

            Date parsedDate = null;
            for (SimpleDateFormat format : inputFormats) {
                try {
                    parsedDate = format.parse(dateString.trim());
                    break;
                } catch (ParseException e) {
                    // Continue to next format
                }
            }

            if (parsedDate != null) {
                // Format to desired output: "1 Jan 2020 10:00 AM"
                SimpleDateFormat outputFormat = new SimpleDateFormat("d MMM yyyy h:mm a", Locale.getDefault());
                return outputFormat.format(parsedDate);
            } else {
                // If all parsing fails, log the issue and return a safe fallback
                android.util.Log.e("DateFormatError", "Unable to parse date: " + dateString);
                return "Invalid Date";
            }

        } catch (Exception e) {
            android.util.Log.e("DateFormatError", "Error formatting date: " + dateString, e);
            return "Invalid Date";
        }
    }

    private String formatDateSmart(String apiDate, String transactionId) {
        String formatted = formatDate(apiDate);
        if (!"Invalid Date".equals(formatted)) {
            return formatted;
        }

        // Fallback: try to infer date from transactionId like TXNYYYYMMDD...
        if (transactionId != null && transactionId.startsWith("TXN") && transactionId.length() >= 11) {
            try {
                String y = transactionId.substring(3, 7);
                String m = transactionId.substring(7, 9);
                String d = transactionId.substring(9, 11);
                SimpleDateFormat in = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
                Date parsed = in.parse(y + m + d);
                SimpleDateFormat out = new SimpleDateFormat("d MMM yyyy h:mm a", Locale.getDefault());
                return out.format(parsed);
            } catch (Exception ignored) {
            }
        }
        return formatted;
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

        if (trasectionType.equalsIgnoreCase("Add")) {
            holder.transection_title.setText(model.getTitle());
            String bat_amount = model.getTransaction_amount();
            holder.batAmount.setText("₹" + bat_amount);
            holder.batAmount.setTextColor(Color.parseColor("#f9840e"));
            holder.batDate.setText(model.getBat_number() + " • Ref: " + model.getTransaction_id());

            // Special handling for Sangam games to debug date issues
            String gameName = model.getGame_name();
            String transactionDate = model.getTransaction_update_date();

            if (gameName != null && (gameName.contains("Sangam") || gameName.contains("sangam"))) {
                android.util.Log.d("SangamDateDebug",
                        "Sangam Game (Add): " + gameName + ", Raw Date: " + transactionDate);
            }

            holder.batTime.setText(formatDateSmart(transactionDate, model.getTransaction_id()));
        } else if (trasectionType.equalsIgnoreCase("Sub")) {
            holder.transection_title.setText(model.getTitle());
            String bat_amount = model.getTransaction_amount();
            holder.batAmount.setText("₹" + bat_amount);
            holder.batAmount.setTextColor(Color.parseColor("#f9840e"));
            holder.batDate.setText(model.getBat_number() + " • Ref: " + model.getTransaction_id());

            // Special handling for Sangam games to debug date issues
            String gameName = model.getGame_name();
            String transactionDate = model.getTransaction_update_date();

            if (gameName != null && (gameName.contains("Sangam") || gameName.contains("sangam"))) {
                android.util.Log.d("SangamDateDebug",
                        "Sangam Game (Sub): " + gameName + ", Raw Date: " + transactionDate);
            }

            holder.batTime.setText(formatDate(transactionDate));
        } else {
            // Handle bid transactions and other types
            if (model.getTitle() != null && !model.getTitle().isEmpty()) {
                holder.transection_title.setText(model.getTitle());
            } else if (model.getGame_name() != null && !model.getGame_name().isEmpty()) {
                holder.transection_title.setText(model.getGame_name());
            } else {
                holder.transection_title.setText("BID");
            }

            String bat_amount = model.getTransaction_amount();
            holder.batAmount.setText("₹" + bat_amount);
            holder.batAmount.setTextColor(Color.parseColor("#f9840e"));
            holder.batDate.setText(model.getBat_number() + " • Ref: " + model.getTransaction_id());

            // Special handling for Sangam games to debug date issues
            String gameName = model.getGame_name();
            String transactionDate = model.getTransaction_update_date();

            if (gameName != null && (gameName.contains("Sangam") || gameName.contains("sangam"))) {
                android.util.Log.d("SangamDateDebug", "Sangam Game: " + gameName + ", Raw Date: " + transactionDate);
            }

            holder.batTime.setText(formatDateSmart(transactionDate, model.getTransaction_id()));
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView transection_title, batAmount, batDate, batTime;

        public Holder(@NonNull View itemView) {
            super(itemView);
            transection_title = itemView.findViewById(R.id.transection_title);
            batAmount = itemView.findViewById(R.id.history_bat_amount);
            batDate = itemView.findViewById(R.id.history_bat_date);
            batTime = itemView.findViewById(R.id.history_bat_time);
        }
    }
}
