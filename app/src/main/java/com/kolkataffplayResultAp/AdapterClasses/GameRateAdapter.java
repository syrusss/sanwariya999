package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Models.GameRateModel;

import com.kolkataffplayResultAp.R;
import java.util.List;

public class GameRateAdapter extends RecyclerView.Adapter<GameRateAdapter.Holder> {
    List<GameRateModel> rateList;
    GameRateModel model;
    Context context;
    public GameRateAdapter(List<GameRateModel> rateList, Context context) {
        this.rateList = rateList;
        this.context = context;
    }

    @NonNull
    @Override
    public GameRateAdapter.Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.game_rate_list_row, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GameRateAdapter.Holder holder, int position) {
        model = rateList.get(position);
        if (model != null) {
            holder.gameName.setText(model.getGameName());
            holder.gameAmount.setText("10 - " + model.getGameAmount());
        }
    }

    @Override
    public int getItemCount() {
        return rateList.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {
        TextView gameName, gameAmount;
        public Holder(@NonNull View itemView) {
            super(itemView);
            gameName = itemView.findViewById(R.id.game_rate_name);
            gameAmount = itemView.findViewById(R.id.game_rate_amount);
        }
    }
}
