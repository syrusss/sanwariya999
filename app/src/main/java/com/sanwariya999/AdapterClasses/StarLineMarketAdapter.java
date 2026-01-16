package com.sanwariya999.AdapterClasses;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.sanwariya999.R;
import com.sanwariya999.Models.StarLineMarketModel;


import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class StarLineMarketAdapter extends RecyclerView.Adapter<StarLineMarketAdapter.Holder> {


    Context context;
    StarLineMarketModel model;
    List<StarLineMarketModel> list;
    View.OnClickListener onClickListener;
    String activeStatus;

    public StarLineMarketAdapter(Context context, List<StarLineMarketModel> list, View.OnClickListener onClickListener) {
        this.context = context;
        this.list = list;
        this.onClickListener = onClickListener;
    }

    @NonNull
    @Override
    public StarLineMarketAdapter.Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.star_line_market_row,parent,false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StarLineMarketAdapter.Holder holder, int position)
    {
        model = list.get(position);
        if (list!=null) {

            holder.counttimer = new CountDownTimer(TimeUnit.HOURS.MINUTES.toMillis(model.getDuration()), 1000) {
                @Override
                public void onTick(long millisUntilFinished) {
                    String sDuration = String.format(Locale.ENGLISH, "%02d : %02d : %02d",
                            TimeUnit.MILLISECONDS.toHours(millisUntilFinished) / 60,
                            TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished) % TimeUnit.HOURS.toMinutes(1),
                            TimeUnit.HOURS.MINUTES.MILLISECONDS.toSeconds(millisUntilFinished) -
                                    TimeUnit.HOURS.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished)));
                    holder.bettingTime.setText(sDuration);
                }

                @Override
                public void onFinish() {
                    holder.bettingTime.setText("");
                }

            }.start();
            holder.bettingTime.setText(model.getMarket_time());
            holder.bettingDate.setText(model.getMarket_date());
            holder.txt_marketname.setText(model.getMarket_name());
            holder.starLineWinningNumber.setText(model.getWinningNumberStarLine());
            activeStatus = model.getActive_status();
            if(activeStatus.equalsIgnoreCase("active") || activeStatus.equalsIgnoreCase("Active"))
            {
                holder.starLineGameStatusText.setText(holder.itemView.getContext().getString(com.sanwariya999.R.string.status_running));
                holder.starLineGameStatus.setBackground(ContextCompat.getDrawable(context, R.drawable.market_running_modern));
                holder.starLineGameStatusDot.setBackground(ContextCompat.getDrawable(context, R.drawable.status_dot_running));

                holder.playstarline.setVisibility(View.VISIBLE);
                holder.starLinestop.setVisibility(View.GONE);
                
                // Start rotation animation for Play icon
                Animation rotateAnim = AnimationUtils.loadAnimation(context, R.anim.icon_rotate);
                holder.playstarline.startAnimation(rotateAnim);


            }
            else if (activeStatus.equalsIgnoreCase("close") || activeStatus.equalsIgnoreCase("Close"))
            {
                holder.starLineGameStatusText.setText(holder.itemView.getContext().getString(com.sanwariya999.R.string.status_closed));
                holder.starLineGameStatus.setBackground(ContextCompat.getDrawable(context, R.drawable.market_closed_modern));
                holder.starLineGameStatusDot.setBackground(ContextCompat.getDrawable(context, R.drawable.status_dot_closed));

//                holder.layoutStatusBack.setBackgroundColor(Color.parseColor("#E32011"));
                holder.playstarline.setVisibility(View.GONE);
                holder.playstarline.clearAnimation(); // Stop rotation animation when hidden
                holder.starLinestop.setVisibility(View.VISIBLE);

            }
        }


        holder.layout.setOnClickListener(onClickListener);
        holder.layout.setTag(position);

        // Also wire the Play / Stop buttons to the same click listener + tag so taps
        // directly on the button trigger the action (not just on the card area).
        holder.playstarline.setOnClickListener(onClickListener);
        holder.playstarline.setTag(position);
        holder.starLinestop.setOnClickListener(onClickListener);
        holder.starLinestop.setTag(position);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class Holder extends RecyclerView.ViewHolder {
        TextView bettingTime,bettingDate,starLineWinningNumber,timerRouletteMarket,txt_marketname;
        LinearLayout starLineGameStatus;
        TextView starLineGameStatusText;
        View starLineGameStatusDot;
        CardView layout;
        CountDownTimer counttimer;
        RelativeLayout layoutStatusBack;
        LinearLayout playstarline,starLinestop;
        public Holder(@NonNull View itemView) {
            super(itemView);
            bettingTime = itemView.findViewById(R.id.bettingTime);
            bettingDate = itemView.findViewById(R.id.bettingDate);
            starLineWinningNumber = itemView.findViewById(R.id.starLineWinningNumber);
            starLineGameStatus = itemView.findViewById(R.id.starLineGameStatus);
            starLineGameStatusText = itemView.findViewById(R.id.status_text);
            starLineGameStatusDot = itemView.findViewById(R.id.status_dot);
            timerRouletteMarket = itemView.findViewById(R.id.timerRouletteMarket);
            layout = itemView.findViewById(R.id.startLineTopLayout);
//            layoutStatusBack= itemView.findViewById(R.id.layoutStatusBack);

            playstarline= itemView.findViewById(R.id.playstarline);
            starLinestop= itemView.findViewById(R.id.starLinestop);

            txt_marketname= itemView.findViewById(R.id.txt_marketname);
        }
    }


}

