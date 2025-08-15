package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Models.RouletteTransactionHistoryModel;
import com.kolkataffplayResultAp.R;

import java.util.List;

public class RouletteTransactionHistoryAdapter extends RecyclerView.Adapter<RouletteTransactionHistoryAdapter.Holder> {
    List<RouletteTransactionHistoryModel> list;
    RouletteTransactionHistoryModel model;
    Context context;

    public RouletteTransactionHistoryAdapter(List<RouletteTransactionHistoryModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public RouletteTransactionHistoryAdapter.Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.roulette_transaction_row,parent,false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RouletteTransactionHistoryAdapter.Holder holder, int position) {
        model = list.get(position);
        if (model!=null)
        {
            holder.roulette_transection_title.setText(model.getGame_name());
            holder.roulette_history_bat_amount.setText(model.getTransaction_amount());
            holder.roulette_history_bat_number.setText(model.getBat_number());
            holder.roulette_history_trasection_id.setText(model.getTransaction_id());
            holder.roulette_history_bat_open_date.setText(model.getRoulette_open_time());
            holder.roulette_history_bat_close_date.setText(model.getRoulette_close_time());
            holder.roulette_betting_date.setText(model.getRoulette_betting_date());


        }

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class Holder extends RecyclerView.ViewHolder {

        TextView roulette_transection_title,roulette_history_bat_amount,roulette_history_bat_number,roulette_history_trasection_id,roulette_history_bat_open_date,roulette_history_bat_close_date,roulette_betting_date;
        public Holder(@NonNull View itemView) {
            super(itemView);
            roulette_transection_title = itemView.findViewById(R.id.roulette_transection_title);
            roulette_history_bat_amount = itemView.findViewById(R.id.roulette_history_bat_amount);
            roulette_history_bat_number = itemView.findViewById(R.id.roulette_history_bat_number);
            roulette_history_trasection_id = itemView.findViewById(R.id.roulette_history_trasection_id);
            roulette_history_bat_open_date = itemView.findViewById(R.id.roulette_history_bat_open_date);
            roulette_history_bat_close_date = itemView.findViewById(R.id.roulette_history_bat_close_date);
            roulette_betting_date = itemView.findViewById(R.id.roulette_betting_date);


        }
    }
}
