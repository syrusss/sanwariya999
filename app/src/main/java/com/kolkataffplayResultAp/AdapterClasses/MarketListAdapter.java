package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.graphics.Color;
import android.os.CountDownTimer;
import android.os.Handler;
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


import com.kolkataffplayResultAp.Models.MarketListModel;
import com.kolkataffplayResultAp.R;

import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class MarketListAdapter extends RecyclerView.Adapter<MarketListAdapter.Holder> {

    public   Context context;
    List<MarketListModel> marketList;
    MarketListModel model;
    String bettingStatus;
    View.OnClickListener  onClickListener;
    int count = 30;
    CountDownTimer countDownTimer;
    Handler handler;
    String memberStatus;

    String market_type_string;
    private int lastPosition = -1;
    public MarketListAdapter(Context context, List<MarketListModel> marketList, View.OnClickListener onClickListener, String memberStatus) {
        this.context = context;
        this.marketList = marketList;
        this.onClickListener = onClickListener;
        this.memberStatus = memberStatus;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.game_list_raw,parent,false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position)
    {
        model = marketList.get(position);
        if (holder.counttimer == null)
        {
            holder.counttimer = new CountDownTimer(TimeUnit.HOURS.MINUTES.toMillis(model.getDuration()), 1000)
            {
                @Override
                public void onTick(long millisUntilFinished)
                {
                    String sDuration = String.format(Locale.ENGLISH,"%02d : %02d : %02d",
                            TimeUnit.MILLISECONDS.toHours(millisUntilFinished)/60,
                            TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished) % TimeUnit.HOURS.toMinutes(1),
                            TimeUnit.HOURS.MINUTES.MILLISECONDS.toSeconds(millisUntilFinished) -
                                    TimeUnit.HOURS.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished)) ) ;
                    holder.timer.setText(sDuration);
                }

                @Override
                public void onFinish() {

                }

            }.start();
        }


        if (marketList !=null){
        market_type_string = model.getMarket_type();
        holder.marketName.setText(model.getMarketName());
        holder.marketWinningNumber.setText(model.getMarketTodayOpenNumber());
//        setAnimation(holder.marketWinningNumber,  position);


        holder.marketOpenTime.setText(model.getMarketOpenTime());
        holder.marketCloseTime.setText(model.getMarketCloseTime());
        bettingStatus = model.getMarketActiveStatus();
        holder.img_graph.setOnClickListener(onClickListener);
        holder.img_graph.setTag(position);
        if (market_type_string.equalsIgnoreCase("delhi"))
        {
            holder.marketWinningNumber.setText(model.getDelhiNumber());
        }
        else
        {
            holder.marketWinningNumber.setText(model.getMarketTodayOpenNumber());
        }

        if (memberStatus.equalsIgnoreCase("pending"))
        {
                holder.layout_relative.setVisibility(View.GONE);
                holder.marketOpenTime.setVisibility(View.GONE);
                holder.marketCloseTime.setVisibility(View.GONE);
                holder.img_graph.setVisibility(View.GONE);
                holder.img_play.setVisibility(View.GONE);
                 holder.timer.setVisibility(View.GONE);

                holder.marketName.setText(model.getMarketName());
        }
        else
        {
                holder.marketName.setText(model.getMarketName());
                holder.marketOpenTime.setText("Open " +  model.getMarketOpenTime());
                holder.marketCloseTime.setText("Close " + model.getMarketCloseTime());
                bettingStatus = model.getMarketActiveStatus();
                market_type_string = model.getMarket_type();
                holder.img_graph.setOnClickListener(onClickListener);
                holder.img_graph.setTag(position);
                holder.img_graph.setVisibility(View.VISIBLE);
                holder.img_play.setVisibility(View.VISIBLE);
                holder.timer.setVisibility(View.GONE);
                if (market_type_string.equalsIgnoreCase("delhi")) {
                    holder.marketBettingStatus.setVisibility(View.VISIBLE);
                }


                if (bettingStatus.equalsIgnoreCase("Active") || bettingStatus.equalsIgnoreCase("active")) {
                    holder.marketBettingStatus.setText("Market \n Running");
                    holder.marketBettingStatus.setTextColor(ContextCompat.getColor(context,R.color.white));
                    holder.marketBettingStatus.setBackground(ContextCompat.getDrawable(context, R.drawable.market_open));

//                    holder.layoutStatusBack.setBackgroundColor(Color.parseColor("#4C8E4E"));
                    holder.img_play.setVisibility(View.VISIBLE);
                    holder.starLinestop.setVisibility(View.GONE);


                } else if (bettingStatus.equalsIgnoreCase("Close") || bettingStatus.equalsIgnoreCase("close")) {
                    holder.marketBettingStatus.setText("Close \n Time");
//                    holder.marketBettingStatus.setTextColor(Color.parseColor("#FF2B2B"));
                    holder.marketBettingStatus.setBackground(ContextCompat.getDrawable(context, R.drawable.market_close));
                    holder.marketBettingStatus.setTextColor(ContextCompat.getColor(context,R.color.text_color));

                    holder.img_play.setVisibility(View.VISIBLE);
                    holder.starLinestop.setVisibility(View.GONE);


                } else if (bettingStatus.equalsIgnoreCase("Removed") || bettingStatus.equalsIgnoreCase("betting")) {
                    holder.marketBettingStatus.setText("Market \n Close");
                    holder.marketBettingStatus.setTextColor(Color.parseColor("#FFFFFF"));
                    holder.marketBettingStatus.setBackground(ContextCompat.getDrawable(context, R.drawable.market_close));

//                    holder.layoutStatusBack.setBackgroundColor(Color.parseColor("#E32011"));

                    holder.img_play.setVisibility(View.GONE);
                    holder.starLinestop.setVisibility(View.VISIBLE);
                }
                holder.game_list_linear_layout.setOnClickListener(onClickListener);
                holder.game_list_linear_layout.setTag(position);
                holder.game_list_linear_layout.setTag(R.integer.game_list_recycler_position, holder.game_list_linear_layout);
//                setAnimation( holder);
            }
    }
    }

    private void setAnimation(View viewToAnimate, int position)
    {
        // If the bound view wasn't previously displayed on screen, it's animated
//        if (position > lastPosition)
//        {
            Animation animation = AnimationUtils.loadAnimation(context, R.anim.shake_text);
            animation.setRepeatCount(Animation.INFINITE);
            viewToAnimate.startAnimation(animation);
            lastPosition = position;
//        }
    }
//    private void setAnimation(Holder holder)
//    {
////        if (holder.shimmer != null && holder.shimmer.isAnimating()) {
////            holder.shimmer.cancel();
////        } else {
//            holder.shimmer = new Shimmer();
//            holder.shimmer.start(holder.marketBettingStatus);
////        }
//    }
    public void setData(List<MarketListModel> marketList)
    {
        this.marketList = marketList;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return marketList.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {
        TextView marketName,marketWinningNumber,marketOpenTime,marketCloseTime;
        TextView timer;
        CardView game_list_linear_layout;
        CountDownTimer counttimer;
        RelativeLayout img_graph;
        LinearLayout layout_relative;
      TextView marketBettingStatus;
//        Shimmer shimmer;
        ImageView img_play,starLinestop;
        RelativeLayout layoutStatusBack;
        public Holder(@NonNull View itemView) {
            super(itemView);
            marketName = itemView.findViewById(R.id.market_name);
            marketWinningNumber = itemView.findViewById(R.id.market_winning_number);
            marketOpenTime = itemView.findViewById(R.id.market_open_time);
            marketCloseTime = itemView.findViewById(R.id.market_close_time);
            marketBettingStatus = itemView.findViewById(R.id.market_betting_status_title);
            game_list_linear_layout =itemView.findViewById(R.id.game_list_linear_layout);
            img_graph =itemView.findViewById(R.id.img_graph);
            timer = itemView.findViewById(R.id.timer);
            img_play= itemView.findViewById(R.id.img_play);
            layout_relative = itemView.findViewById(R.id.layoutBetting);
//            layoutStatusBack= itemView.findViewById(R.id.layoutStatusBack);
            starLinestop= itemView.findViewById(R.id.starLinestop);
        }
    }


}
