package com.kolkataffplayResultAp.Activity;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Models.ChartDayListModel;
import com.kolkataffplayResultAp.R;

import java.util.List;

public class WeekChartListAdapter extends RecyclerView.Adapter<WeekChartListAdapter.Holder>
{
    Context context;
    List<List<ChartDayListModel>> chartDayListModels;
    ChartDayListModel model;
    String bettingStatus;
    View.OnClickListener  onClickListener;
    int count = 30;
    CountDownTimer countDownTimer;
    Handler handler;


    public WeekChartListAdapter(Context context, List<List<ChartDayListModel>>  chartDayListModels, View.OnClickListener onClickListener) {
        this.context = context;
        this.chartDayListModels = chartDayListModels;
        this.onClickListener = onClickListener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.chart_weeklistraw,parent,false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position)
    {
        List<ChartDayListModel> daylistmodel= chartDayListModels.get(position);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context,LinearLayoutManager.HORIZONTAL,false);
        holder.list_chartweek.setLayoutManager(linearLayoutManager);
        DayListAdapter dayListAdapter= new DayListAdapter(context, daylistmodel, onClickListener);
        holder.list_chartweek.setAdapter(dayListAdapter);
    }

    public void setData(List<List<ChartDayListModel>>  chartDayListModels)
    {
        this.chartDayListModels=chartDayListModels;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return chartDayListModels.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {
        RecyclerView list_chartweek;
        CountDownTimer counttimer;
        public Holder(@NonNull View itemView) {
            super(itemView);
            list_chartweek = itemView.findViewById(R.id.list_chartweek);
        }
    }


}
