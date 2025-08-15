package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.kolkataffplayResultAp.Models.StarLineRateModel;
import com.kolkataffplayResultAp.R;
import java.util.List;

public class StarLineRateAdapter extends RecyclerView.Adapter<StarLineRateAdapter.Holder> {
    Context context;
    StarLineRateModel model;
    List<StarLineRateModel> list;

    public StarLineRateAdapter(Context context, List<StarLineRateModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public StarLineRateAdapter.Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.star_line_rate_row,parent,false);
        return new Holder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull StarLineRateAdapter.Holder holder, int position) {
        model = list.get(position);
        if (list!=null) {
            holder.gameName.setText(model.getGameName());
            holder.gameRate.setText(model.getGameRate());
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class Holder extends RecyclerView.ViewHolder {
        TextView gameName,gameRate;

        public Holder(@NonNull View itemView) {
            super(itemView);
            gameName = itemView.findViewById(R.id.gameName);
            gameRate = itemView.findViewById(R.id.gameRate);
        }
    }
}
