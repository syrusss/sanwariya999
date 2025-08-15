package com.kolkataffplayResultAp.Activity;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.Models.ChartDayListModel;


import java.util.List;

public class DayListAdapter extends RecyclerView.Adapter<DayListAdapter.Holder> {

    Context context;
    List<ChartDayListModel> chartDayListModels;
    ChartDayListModel model;
    String bettingStatus;
    View.OnClickListener  onClickListener;
    int count = 30;
    CountDownTimer countDownTimer;
    Handler handler;


    public DayListAdapter(Context context, List<ChartDayListModel> chartDayListModels, View.OnClickListener onClickListener) {
        this.context = context;
        this.chartDayListModels = chartDayListModels;
        this.onClickListener = onClickListener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.chart_list_raw,parent,false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position)
    {
        model = chartDayListModels.get(position);

        holder.txtWeek.setText(model.getDate());
        holder.txtOneNumber.setText(model.getPanelfirst());
        holder.txtWinningNumber.setText(model.getPanelsecond());
        holder.txtRightNumber.setText(model.getPanelthird());
    }

    @Override
    public int getItemCount() {
        return chartDayListModels.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {
        TextView txtWeek,txtOneNumber,txtWinningNumber,txtRightNumber;
        TextView timer;
        LinearLayout game_list_linear_layout;
        CountDownTimer counttimer;
        public Holder(@NonNull View itemView) {
            super(itemView);
            txtWeek = itemView.findViewById(R.id.txtWeek);
            txtOneNumber = itemView.findViewById(R.id.txtOneNumber);
            txtWinningNumber = itemView.findViewById(R.id.txtWinningNumber);
            txtRightNumber = itemView.findViewById(R.id.txtRightNumber);
        }
    }


}
