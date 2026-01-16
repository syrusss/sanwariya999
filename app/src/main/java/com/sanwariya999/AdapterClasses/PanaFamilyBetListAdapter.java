package com.sanwariya999.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.sanwariya999.Models.PanaFamilyBetItem;
import com.sanwariya999.R;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for Pana Family bet list.
 * Shows: [Panna] [Points] [Session] [Delete].
 */
public class PanaFamilyBetListAdapter extends RecyclerView.Adapter<PanaFamilyBetListAdapter.Holder> {

    private final List<PanaFamilyBetItem> betList;
    private final Context context;
    private final OnDeleteClickListener deleteListener;

    public interface OnDeleteClickListener {
        void onDeleteClick(int position);
    }

    public PanaFamilyBetListAdapter(Context context, OnDeleteClickListener deleteListener) {
        this.context = context;
        this.betList = new ArrayList<>();
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.pana_family_bet_row, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        PanaFamilyBetItem item = betList.get(position);

        holder.pannaText.setText(item.getPanna());
        holder.pointsText.setText("₹" + item.getPoints());
        holder.sessionText.setText(item.getType());

        // Style based on session
        if ("OPEN".equalsIgnoreCase(item.getType())) {
            holder.sessionText.setBackgroundResource(R.drawable.modern_radio_button_selected);
            holder.sessionText.setTextColor(context.getResources().getColor(R.color.betting_txt));
        } else {
            holder.sessionText.setBackgroundResource(R.drawable.modern_radio_button_unselected);
            holder.sessionText.setTextColor(context.getResources().getColor(R.color.txt_color_other));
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
        return betList.size();
    }

    /**
     * Add or merge a bet. If a bet with same panna + type exists, merge by adding points.
     */
    public void addOrMergeBet(PanaFamilyBetItem bet) {
        for (int i = 0; i < betList.size(); i++) {
            PanaFamilyBetItem existing = betList.get(i);
            if (existing.isDuplicate(bet)) {
                int oldPoints = parsePoints(existing.getPoints());
                int newPoints = parsePoints(bet.getPoints());
                existing.setPoints(String.valueOf(oldPoints + newPoints));
                notifyItemChanged(i);
                return;
            }
        }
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

    public List<PanaFamilyBetItem> getBetList() {
        return new ArrayList<>(betList);
    }

    public int getTotalBids() {
        return betList.size();
    }

    public int getTotalPoints() {
        int total = 0;
        for (PanaFamilyBetItem item : betList) {
            total += parsePoints(item.getPoints());
        }
        return total;
    }

    public boolean hasBets() {
        return !betList.isEmpty();
    }

    private int parsePoints(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView pannaText;
        TextView pointsText;
        TextView sessionText;
        ImageView deleteIcon;

        Holder(@NonNull View itemView) {
            super(itemView);
            pannaText = itemView.findViewById(R.id.txtPanna);
            pointsText = itemView.findViewById(R.id.txtPoints);
            sessionText = itemView.findViewById(R.id.txtSession);
            deleteIcon = itemView.findViewById(R.id.imgDelete);
        }
    }
}

