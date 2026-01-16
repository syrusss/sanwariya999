package com.sanwariya999.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.sanwariya999.Models.DPMotorBetItem;
import com.sanwariya999.R;

import java.util.ArrayList;
import java.util.List;

public class DPMotorBetListAdapter extends RecyclerView.Adapter<DPMotorBetListAdapter.Holder> {

    private final List<DPMotorBetItem> betList = new ArrayList<>();
    private final Context context;
    private final OnDeleteClickListener deleteListener;

    public interface OnDeleteClickListener {
        void onDeleteClick(int position);
    }

    public DPMotorBetListAdapter(Context context, OnDeleteClickListener deleteListener) {
        this.context = context;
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
        DPMotorBetItem item = betList.get(position);
        holder.pannaText.setText(item.getPanna());
        holder.pointsText.setText("₹" + item.getPoints());
        holder.typeText.setText(item.getType());

        if ("OPEN".equalsIgnoreCase(item.getType())) {
            holder.typeText.setBackgroundResource(R.drawable.modern_radio_button_selected);
            holder.typeText.setTextColor(context.getResources().getColor(R.color.betting_txt));
        } else {
            holder.typeText.setBackgroundResource(R.drawable.modern_radio_button_unselected);
            holder.typeText.setTextColor(context.getResources().getColor(R.color.txt_color_other));
        }

        holder.deleteIcon.setOnClickListener(v -> {
            if (deleteListener != null) {
                deleteListener.onDeleteClick(holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return betList.size();
    }

    public void addBet(DPMotorBetItem bet) {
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

    public boolean containsBet(DPMotorBetItem bet) {
        for (DPMotorBetItem item : betList) {
            if (item.isDuplicate(bet)) {
                return true;
            }
        }
        return false;
    }

    public int getTotalBids() {
        return betList.size();
    }

    public int getTotalPoints() {
        int total = 0;
        for (DPMotorBetItem item : betList) {
            try {
                total += Integer.parseInt(item.getPoints());
            } catch (NumberFormatException ignored) {
            }
        }
        return total;
    }

    public List<DPMotorBetItem> getBetList() {
        return new ArrayList<>(betList);
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView pannaText;
        TextView pointsText;
        TextView typeText;
        ImageView deleteIcon;

        Holder(@NonNull View itemView) {
            super(itemView);
            pannaText = itemView.findViewById(R.id.txtPanna);
            pointsText = itemView.findViewById(R.id.txtPoints);
            typeText = itemView.findViewById(R.id.txtType);
            deleteIcon = itemView.findViewById(R.id.imgDelete);
        }
    }
}

