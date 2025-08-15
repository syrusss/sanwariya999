package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Models.StarLineTrasactionHistoryModel;
import com.kolkataffplayResultAp.R;

import java.util.List;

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
            holder.history_bat_amount.setText(model.getTransaction_amount());
            holder.history_bat_number.setText(model.getBat_number());
            holder.history_trasection_id.setText(model.getTransaction_id());
            holder.history_bat_date.setText(model.getBat_date());
        }

    }

    @Override
    public int getItemCount() {
        return list.size();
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
