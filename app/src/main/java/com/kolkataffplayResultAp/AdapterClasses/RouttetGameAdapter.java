package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.kolkataffplayResultAp.R;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Models.RouttetGameModel;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class RouttetGameAdapter extends RecyclerView.Adapter<RouttetGameAdapter.Holder> {
    Context context;
    List<RouttetGameModel> list = new ArrayList<>();
    RouttetGameModel model;
    View.OnClickListener onClickListener;
    String activeStatus;
    String open_time;
    String close_time;
    Date time24 = null;
    public RouttetGameAdapter(Context context, List<RouttetGameModel> list,View.OnClickListener onClickListener) {
        this.context = context;
        this.list = list;
        this.onClickListener = onClickListener;
    }

    @NonNull
    @Override
    public RouttetGameAdapter.Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.routtet_list_row, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RouttetGameAdapter.Holder holder, int position) {
        model = list.get(position);
        if (list!=null)
       {
           holder.openTime.setText(model.getGameOpenTime());
          holder.closeTime.setText(model.getGameCloseTime());
             activeStatus = model.getGameActiveStatus();
            holder.activeStatus.setText(model.getGameActiveStatus());
        }
        else if(activeStatus.equalsIgnoreCase("active") || activeStatus.equalsIgnoreCase("Active"))
        {
            Toast.makeText(context, "routtet game open", Toast.LENGTH_SHORT).show();

        }
        else if (activeStatus.equalsIgnoreCase("close") || activeStatus.equalsIgnoreCase("Close"))
        {
            Toast.makeText(context, "routtet game close", Toast.LENGTH_SHORT).show();

        }
        else if(activeStatus.equalsIgnoreCase("removed") || activeStatus.equalsIgnoreCase("Removed"))
        {
            Toast.makeText(context, "routtet game removed", Toast.LENGTH_SHORT).show();

        }
        holder.layout.setOnClickListener(onClickListener);
        holder.layout.setTag(position);

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {
        TextView openTime,closeTime,activeStatus;
        RelativeLayout layout;
        public Holder(@NonNull View itemView) {
            super(itemView);
            openTime = itemView.findViewById(R.id.openTime);
            closeTime = itemView.findViewById(R.id.closeTime);
            activeStatus = itemView.findViewById(R.id.activeStatus);
            layout = itemView.findViewById(R.id.routtetTopLayout);

        }
    }
}
