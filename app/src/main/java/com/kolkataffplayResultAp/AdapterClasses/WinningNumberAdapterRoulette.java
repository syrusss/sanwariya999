package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.kolkataffplayResultAp.Models.WinningNumberModelRoulette;

import com.kolkataffplayResultAp.R;
import java.util.List;

public class WinningNumberAdapterRoulette extends RecyclerView.Adapter<WinningNumberAdapterRoulette.Holder> {
    List<WinningNumberModelRoulette> list;
    WinningNumberModelRoulette model;
    Context context;

    public WinningNumberAdapterRoulette(List<WinningNumberModelRoulette> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public WinningNumberAdapterRoulette.Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.roulette_winning_number_row,parent,false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WinningNumberAdapterRoulette.Holder holder, int position) {
        model = list.get(position);
        if (model!=null){
            holder.winnigDateRoulette.setText(model.getWinnningDate());
            holder.winnigTimeRoulette.setText(model.getWinningTime());
            holder.winnigNumberRoulette.setText(model.getWinningNumber());
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class Holder extends RecyclerView.ViewHolder {
        TextView winnigDateRoulette,winnigTimeRoulette,winnigNumberRoulette;

        public Holder(@NonNull View itemView) {
            super(itemView);
            winnigDateRoulette = itemView.findViewById(R.id.winnigDateRoulette);
            winnigTimeRoulette = itemView.findViewById(R.id.winnigTimeRoulette);
            winnigNumberRoulette = itemView.findViewById(R.id.winnigNumberRoulette);
        }
    }
}
