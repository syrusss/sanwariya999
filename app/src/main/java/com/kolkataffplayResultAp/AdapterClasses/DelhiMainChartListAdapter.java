package com.kolkataffplayResultAp.AdapterClasses;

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
import com.kolkataffplayResultAp.Models.DelhiChartDayListModel;
import com.kolkataffplayResultAp.Models.DelhiChartMainDayListModel;
import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.Utility.NonScrollRecyclerView;

import java.util.List;

public class DelhiMainChartListAdapter extends RecyclerView.Adapter<DelhiMainChartListAdapter.Holder>
{
    Context context;
    List<DelhiChartMainDayListModel> chartDayListModels;
    ChartDayListModel model;
    String bettingStatus;
    View.OnClickListener  onClickListener;
    int count = 30;
    CountDownTimer countDownTimer;
    Handler handler;


    public DelhiMainChartListAdapter(Context context, List<DelhiChartMainDayListModel>  chartDayListModels, View.OnClickListener onClickListener) {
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
        List<DelhiChartDayListModel> daylistmodel= chartDayListModels.get(position).getDelhiChartDayListModels();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context,LinearLayoutManager.HORIZONTAL,false);

        holder.list_chartweek.suppressLayout(true);

        holder.list_chartweek.setNestedScrollingEnabled(false);
        RecyclerView.LayoutManager LayoutManager = new LinearLayoutManager(context,LinearLayoutManager.HORIZONTAL,false) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }

            @Override
            public boolean canScrollHorizontally() {
                return false;
            }
        };
        holder.list_chartweek.setLayoutManager(LayoutManager);
        com.kolkataffplayResultAp.AdapterClasses.DelhiChartListAdapter dayListAdapter= new com.kolkataffplayResultAp.AdapterClasses.DelhiChartListAdapter(context, daylistmodel, onClickListener);
        holder.list_chartweek.setAdapter(dayListAdapter);
    }

    public void setData(List<DelhiChartMainDayListModel>  chartDayListModels)
    {
        this.chartDayListModels=chartDayListModels;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return chartDayListModels.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {
        NonScrollRecyclerView list_chartweek;
        CountDownTimer counttimer;
        public Holder(@NonNull View itemView)
        {
            super(itemView);
            list_chartweek = itemView.findViewById(R.id.list_chartweek);

        }
    }


}
