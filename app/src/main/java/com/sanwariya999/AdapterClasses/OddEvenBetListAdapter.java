package com.sanwariya999.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.sanwariya999.Models.OddEvenBetItem;
import com.sanwariya999.R;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Adapter for Odd/Even bet list.
 * Shows: [Choice] [Points] [Session] [Delete].
 * Merging responsibility is handled by the fragment, but we also expose helpers.
 */
public class OddEvenBetListAdapter extends RecyclerView.Adapter<OddEvenBetListAdapter.Holder> {

    private final List<OddEvenBetItem> betList;
    private final Context context;
    private final OnDeleteClickListener deleteListener;

    public interface OnDeleteClickListener {
        void onDeleteClick(int position);
    }

    public OddEvenBetListAdapter(Context context, OnDeleteClickListener deleteListener) {
        this.context = context;
        this.betList = new ArrayList<>();
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.odd_even_bet_row, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        OddEvenBetItem item = betList.get(position);

        holder.choiceText.setText(item.getChoice());
        holder.pointsText.setText("₹" + item.getPoints());
        holder.sessionText.setText(item.getSession());

        // Style based on session
        if ("OPEN".equalsIgnoreCase(item.getSession())) {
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

    public void addOrMergeBet(OddEvenBetItem bet) {
        for (int i = 0; i < betList.size(); i++) {
            OddEvenBetItem existing = betList.get(i);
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

    /**
     * Remove all bets that belong to the given session (OPEN/CLOSE).
     * This is used so switching Odd <-> Even replaces the previous
     * selection instead of mixing both for the same session.
     */
    public void removeBetsBySession(String session) {
        if (session == null || session.trim().isEmpty()) {
            return;
        }
        boolean changed = false;
        for (int i = betList.size() - 1; i >= 0; i--) {
            OddEvenBetItem item = betList.get(i);
            if (item.getSession() != null && item.getSession().equalsIgnoreCase(session)) {
                betList.remove(i);
                changed = true;
            }
        }
        if (changed) {
            notifyDataSetChanged();
        }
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

    public List<OddEvenBetItem> getBetList() {
        return new ArrayList<>(betList);
    }

    public int getTotalBids() {
        return betList.size();
    }

    public int getTotalPoints() {
        int total = 0;
        for (OddEvenBetItem item : betList) {
            total += parsePoints(item.getPoints());
        }
        return total;
    }

    public boolean hasBets() {
        return !betList.isEmpty();
    }

    public boolean containsBet(OddEvenBetItem bet) {
        for (OddEvenBetItem item : betList) {
            if (item.isDuplicate(bet)) {
                return true;
            }
        }
        return false;
    }

    public String getSessionSummary() {
        Set<String> sessions = new HashSet<>();
        for (OddEvenBetItem item : betList) {
            if (item.getSession() != null) {
                sessions.add(item.getSession().toUpperCase());
            }
        }
        if (sessions.isEmpty()) return "";
        if (sessions.size() == 1) return sessions.iterator().next();
        return "BOTH";
    }

    private int parsePoints(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView choiceText;
        TextView pointsText;
        TextView sessionText;
        ImageView deleteIcon;

        Holder(@NonNull View itemView) {
            super(itemView);
            choiceText = itemView.findViewById(R.id.txtChoice);
            pointsText = itemView.findViewById(R.id.txtPoints);
            sessionText = itemView.findViewById(R.id.txtSession);
            deleteIcon = itemView.findViewById(R.id.imgDelete);
        }
    }
}

