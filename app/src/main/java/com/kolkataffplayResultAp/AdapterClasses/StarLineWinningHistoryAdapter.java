package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.kolkataffplayResultAp.Models.StarLineMarketModel;
import com.kolkataffplayResultAp.R;

import java.util.List;
public class StarLineWinningHistoryAdapter extends RecyclerView.Adapter<StarLineWinningHistoryAdapter.Holder> {
    Context context;
    StarLineMarketModel model;
    List<StarLineMarketModel> list;

    public StarLineWinningHistoryAdapter(Context context, List<StarLineMarketModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public StarLineWinningHistoryAdapter.Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.star_line_winning_row,parent,false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StarLineWinningHistoryAdapter.Holder holder, int position) {
        model = list.get(position);
        if (list!=null) {
            holder.winningTime.setText(model.getMarket_time());
            holder.winningNumberStarLine.setText(model.getWinningNumberStarLine());
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class Holder extends RecyclerView.ViewHolder {
        TextView winningTime,winningNumberStarLine;
        public Holder(@NonNull View itemView) {
            super(itemView);
            winningTime = itemView.findViewById(R.id.winningTime);
            winningNumberStarLine = itemView.findViewById(R.id.winningNumberStarLine);
        }
    }
}
