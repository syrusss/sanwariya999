package com.sanwariya999.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.sanwariya999.Models.NotificationListModel;
import com.sanwariya999.R;

import java.util.ArrayList;
import java.util.List;

public class NotificationListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    List<NotificationListModel> list=new ArrayList<>();
    Context context;
    String amount;
    public static final int VIEW_TYPE_DATA = 0;
    public static final int VIEW_TYPE_PROGRESS = 1;

    private final View.OnClickListener onItemClickListener;

    public NotificationListAdapter(Context context, View.OnClickListener onClickListener) {
        // Initialize with an empty list; data will be supplied via setData
        this.context = context;
        this.list = new ArrayList<>();
        this.onItemClickListener = onClickListener;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        if(viewType == VIEW_TYPE_DATA)
        {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.notification_list_raw,parent,false);
            return new Holder(view, onItemClickListener);
        }
        else
        {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.progressbar_raw,parent,false);
            return new ProgressViewHolder(view);
        }

    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position)
    {

        if(holder instanceof Holder) {

            ((Holder) holder).notificationtitle.setText(list.get(position).getTitle());
            ((Holder) holder).notificationcontent.setText(list.get(position).getCotent());
            ((Holder) holder).notificationdate.setText(list.get(position).getCreated_time());
            View dot = ((Holder) holder).unreadIndicator;
            if (dot != null) {
                String seen = list.get(position).getSeen_status();
                boolean isRead = "1".equalsIgnoreCase(seen) || "read".equalsIgnoreCase(seen);
                dot.setVisibility(isRead ? View.INVISIBLE : View.VISIBLE);
            }

        }

    }

    @Override
    public int getItemCount() {
        return list.size();

    }
    public void setData(List<NotificationListModel> list)
    {
        if (list == null) {
            this.list = new ArrayList<>();
        } else {
            this.list = list;
        }
        notifyDataSetChanged();
    }

    static class Holder extends RecyclerView.ViewHolder
    {
        TextView notificationtitle,notificationcontent,notificationdate;
        ImageView userProfile;
        View unreadIndicator;
        public Holder(@NonNull View itemView, View.OnClickListener onClickListener) {
            super(itemView);
            notificationtitle = itemView.findViewById(R.id.notificationtitle);
            notificationcontent = itemView.findViewById(R.id.notificationcontent);
            notificationdate = itemView.findViewById(R.id.notificationdate);
            userProfile= itemView.findViewById(R.id.userProfile);
            unreadIndicator = itemView.findViewById(R.id.unread_indicator);
            if (onClickListener != null) {
                itemView.setOnClickListener(onClickListener);
            }
        }
    }

    @Override
    public int getItemViewType(int position)
    {//if data is load, returns Progressbar viewtype.
        String title = list.get(position).getTitle();
        return "load".equals(title) ? VIEW_TYPE_PROGRESS : VIEW_TYPE_DATA;
    }

    class ProgressViewHolder extends RecyclerView.ViewHolder
    {
        ProgressBar progressBar;
        public ProgressViewHolder(@NonNull View itemView)
        {
            super(itemView);
            progressBar = (ProgressBar)itemView.findViewById(R.id.progress);
        }
    }
}

