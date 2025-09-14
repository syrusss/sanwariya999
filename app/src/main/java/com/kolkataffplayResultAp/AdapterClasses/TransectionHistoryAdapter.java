package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.Models.TransectionHistoryModel;


import java.util.List;

public class TransectionHistoryAdapter extends RecyclerView.Adapter<TransectionHistoryAdapter.Holder> {
    Context context;
    List<TransectionHistoryModel> list;
    TransectionHistoryModel model;
    String trasectionType;

    public TransectionHistoryAdapter(Context context, List<TransectionHistoryModel> list) {
        this.context = context;
        this.list = list;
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
            holder.batAmount.setText("₹" + bat_amount + " Funds ");
            holder.batAmount.setTextColor(Color.parseColor("#118ab2"));
            holder.batNumber.setText(model.getBat_number());
            holder.batTransectionId.setText(model.getTransaction_id());
            holder.batDate.setText(model.getTransaction_update_date());
        }
        else if (trasectionType.equalsIgnoreCase("Sub")) {
            holder.transection_title.setText(model.getTitle());
            String bat_amount = model.getTransaction_amount();
            holder.batAmount.setText("₹" + bat_amount + " Funds ");
            holder.batAmount.setTextColor(Color.parseColor("#FF0000"));
            holder.batNumber.setText(model.getBat_number());
            holder.batTransectionId.setText(model.getTransaction_id());
            holder.batDate.setText(model.getTransaction_update_date());
        }

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView transection_title, batAmount, batDate, batTransectionId, batNumber;

        public Holder(@NonNull View itemView) {
            super(itemView);
            transection_title = itemView.findViewById(R.id.transection_title);
            batAmount = itemView.findViewById(R.id.history_bat_amount);
            batNumber = itemView.findViewById(R.id.history_bat_number);
            batTransectionId = itemView.findViewById(R.id.history_trasection_id);
            batDate = itemView.findViewById(R.id.history_bat_date);

        }
    }
}
