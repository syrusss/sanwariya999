package com.sanwariya999.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.sanwariya999.Models.StarLineTrasactionHistoryModel;
import com.sanwariya999.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class StarLineTransectionHistoryAdapter extends RecyclerView.Adapter<StarLineTransectionHistoryAdapter.Holder> {
    List<StarLineTrasactionHistoryModel> list;
    StarLineTrasactionHistoryModel model;
    Context context;

    public StarLineTransectionHistoryAdapter(List<StarLineTrasactionHistoryModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public StarLineTransectionHistoryAdapter.Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.star_line_transaction_row,parent,false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StarLineTransectionHistoryAdapter.Holder holder, int position) {
        model = list.get(position);
        if (model!=null){
            holder.star_transection_title.setText(model.getGame_name());
            
            // Format bid amount to show only rupee symbol with amount
            String amount = model.getTransaction_amount();
            if (amount != null && !amount.isEmpty()) {
                // Remove "BidAmount :" text and any existing currency symbols (including corrupted ones)
                String cleanAmount = amount.replaceAll("(?i)bidamount\\s*:\\s*", "").replaceAll("[₹â‚¹$€£¥]", "").trim();
                holder.history_bat_amount.setText("₹" + cleanAmount);
            } else {
                holder.history_bat_amount.setText("₹0");
            }
            
            holder.history_bat_number.setText(model.getBat_number());
            holder.history_trasection_id.setText(model.getTransaction_id());
            
            // Format date to show "1 Jan 2020 10:00 AM" format
            String originalDate = model.getBat_date();
            String formattedDate = formatDate(originalDate);
            holder.history_bat_date.setText(formattedDate);
            
            // Debug: Log the original date to see what we're getting
            android.util.Log.d("DateDebug", "Original: " + originalDate + " -> Formatted: " + formattedDate);
        }

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    private String formatDate(String dateString) {
        if (dateString == null || dateString.isEmpty()) {
            return "";
        }
        
        // Remove any extra spaces and clean the string
        dateString = dateString.trim();
        
        try {
            // 1) Strip any prefix like "Bet Date :"
            int firstDigitIdx = -1;
            for (int i = 0; i < dateString.length(); i++) {
                char ch = dateString.charAt(i);
                if (ch >= '0' && ch <= '9') { firstDigitIdx = i; break; }
            }
            if (firstDigitIdx > 0) {
                dateString = dateString.substring(firstDigitIdx);
            }

            // 2) Now handle cases like: "2025-10-18 00:00:00 10:57"
            //    We'll pick the last time token if multiple are present
            String[] tokens = dateString.split("\\s+");
            if (tokens.length >= 1) {
                String datePart = tokens[0]; // expect YYYY-MM-DD
                String timePart = null;
                if (tokens.length >= 3) {
                    // e.g., [date, 00:00:00, 10:57] -> choose last meaningful time
                    timePart = tokens[tokens.length - 1];
                } else if (tokens.length == 2) {
                    timePart = tokens[1];
                }

                // Parse date
                SimpleDateFormat inputDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                Date parsedDate = inputDate.parse(datePart);

                Calendar cal = Calendar.getInstance();
                cal.setTime(parsedDate);

                if (timePart != null) {
                    String[] hm = timePart.split(":");
                    int hour = 0, minute = 0;
                    if (hm.length >= 2) {
                        hour = Integer.parseInt(hm[0]);
                        minute = Integer.parseInt(hm[1]);
                    }
                    cal.set(Calendar.HOUR_OF_DAY, hour);
                    cal.set(Calendar.MINUTE, minute);
                } else {
                    cal.set(Calendar.HOUR_OF_DAY, 0);
                    cal.set(Calendar.MINUTE, 0);
                }
                cal.set(Calendar.SECOND, 0);

                SimpleDateFormat output = new SimpleDateFormat("d MMM yyyy h:mm a", Locale.getDefault());
                return output.format(cal.getTime());
            }
            
            // Fallback: try standard parsing
            SimpleDateFormat[] inputFormats = {
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()),
                new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()),
                new SimpleDateFormat("dd-MM-yyyy HH:mm:ss", Locale.getDefault()),
                new SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.getDefault())
            };
            
            for (SimpleDateFormat format : inputFormats) {
                try {
                    Date date = format.parse(dateString);
                    SimpleDateFormat outputFormat = new SimpleDateFormat("d MMM yyyy h:mm a", Locale.getDefault());
                    return outputFormat.format(date);
                } catch (ParseException e) {
                    // Continue to next format
                }
            }
            
            return dateString; // Return original if all parsing fails
            
        } catch (Exception e) {
            android.util.Log.e("DateFormatError", "Error formatting date: " + dateString, e);
            return dateString;
        }
    }

    public class Holder extends RecyclerView.ViewHolder {
        TextView star_transection_title,history_bat_amount,history_bat_number,history_trasection_id,history_bat_date;
        public Holder(@NonNull View itemView) {
            super(itemView);
            star_transection_title = itemView.findViewById(R.id.star_transection_title);
            history_bat_amount = itemView.findViewById(R.id.star_history_bat_amount);
            history_bat_number = itemView.findViewById(R.id.star_history_bat_number);
            history_trasection_id = itemView.findViewById(R.id.star_history_trasection_id);
            history_bat_date = itemView.findViewById(R.id.star_history_bat_date);

        }
    }
}

