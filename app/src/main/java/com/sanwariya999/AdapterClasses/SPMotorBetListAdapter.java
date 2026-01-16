package com.sanwariya999.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.sanwariya999.Models.SPMotorBetItem;
import com.sanwariya999.R;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for displaying SP Motor bet list
 * Shows: [Panna] [Points] [Type] [Delete icon]
 */
public class SPMotorBetListAdapter extends RecyclerView.Adapter<SPMotorBetListAdapter.Holder> {
    
    private List<SPMotorBetItem> betList;
    private Context context;
    private OnDeleteClickListener deleteListener;
    
    public interface OnDeleteClickListener {
        void onDeleteClick(int position);
    }
    
    public SPMotorBetListAdapter(Context context, OnDeleteClickListener deleteListener) {
        this.context = context;
        this.betList = new ArrayList<>();
        this.deleteListener = deleteListener;
    }
    
    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.sp_motor_bet_row, parent, false);
        return new Holder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        SPMotorBetItem item = betList.get(position);
        
        holder.pannaText.setText(item.getPanna());
        holder.pointsText.setText("₹" + item.getPoints());
        holder.typeText.setText(item.getType());
        
        // Style type text based on OPEN/CLOSE
        if ("OPEN".equalsIgnoreCase(item.getType())) {
            holder.typeText.setBackgroundResource(R.drawable.modern_radio_button_selected);
            holder.typeText.setTextColor(context.getResources().getColor(R.color.betting_txt));
        } else {
            holder.typeText.setBackgroundResource(R.drawable.modern_radio_button_unselected);
            holder.typeText.setTextColor(context.getResources().getColor(R.color.txt_color_other));
        }
        
        holder.deleteIcon.setTag(position);
        holder.deleteIcon.setOnClickListener(v -> {
            if (deleteListener != null) {
                deleteListener.onDeleteClick(position);
            }
        });
    }
    
    @Override
    public int getItemCount() {
        return betList != null ? betList.size() : 0;
    }
    
    public void addBet(SPMotorBetItem bet) {
        betList.add(bet);
        notifyItemInserted(betList.size() - 1);
    }
    
    public void removeBet(int position) {
        if (position >= 0 && position < betList.size()) {
            betList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, betList.size());
        }
    }
    
    public void clearBets() {
        int size = betList.size();
        betList.clear();
        notifyItemRangeRemoved(0, size);
    }
    
    public List<SPMotorBetItem> getBetList() {
        return new ArrayList<>(betList);
    }
    
    public int getTotalBids() {
        return betList.size();
    }
    
    public int getTotalPoints() {
        int total = 0;
        for (SPMotorBetItem item : betList) {
            try {
                total += Integer.parseInt(item.getPoints());
            } catch (NumberFormatException e) {
                // Skip invalid points
            }
        }
        return total;
    }
    
    /**
     * Checks if bet already exists (duplicate check)
     */
    public boolean containsBet(SPMotorBetItem bet) {
        for (SPMotorBetItem item : betList) {
            if (item.isDuplicate(bet)) {
                return true;
            }
        }
        return false;
    }
    
    static class Holder extends RecyclerView.ViewHolder {
        TextView pannaText;
        TextView pointsText;
        TextView typeText;
        ImageView deleteIcon;
        
        public Holder(@NonNull View itemView) {
            super(itemView);
            pannaText = itemView.findViewById(R.id.txtPanna);
            pointsText = itemView.findViewById(R.id.txtPoints);
            typeText = itemView.findViewById(R.id.txtType);
            deleteIcon = itemView.findViewById(R.id.imgDelete);
        }
    }
}

