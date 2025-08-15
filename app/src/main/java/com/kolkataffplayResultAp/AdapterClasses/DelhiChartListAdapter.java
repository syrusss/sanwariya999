package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.kolkataffplayResultAp.Models.DelhiChartDayListModel;
import com.kolkataffplayResultAp.R;

import java.util.ArrayList;
import java.util.List;

public class DelhiChartListAdapter extends RecyclerView.Adapter<DelhiChartListAdapter.Holder> {

    Context context;
    List<DelhiChartDayListModel> chartDayListModels=new ArrayList<>();
    DelhiChartDayListModel model;
    String bettingStatus;
    View.OnClickListener  onClickListener;
    int count = 30;
    CountDownTimer countDownTimer;
    Handler handler;


    public DelhiChartListAdapter(Context context, List<DelhiChartDayListModel> chartDayListModels, View.OnClickListener onClickListener)
    {
        this.context = context;
        this.chartDayListModels = chartDayListModels;
        this.onClickListener = onClickListener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.delhi_chart_number_list_raw,parent,false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position)
    {
        model = chartDayListModels.get(position);
        holder.txt_number.setText(model.getResultColumn());
        holder.txt_number_digit.setText(model.getDigit());
    }

    @Override
    public int getItemCount() {
        return chartDayListModels.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {
        TextView txt_number,txt_number_digit;
        public Holder(@NonNull View itemView) {
            super(itemView);
            txt_number = itemView.findViewById(R.id.txt_number);
            txt_number_digit = itemView.findViewById(R.id.txt_number_digit);

        }
    }


}
