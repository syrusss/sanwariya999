package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Models.NotificationListModel;
import com.kolkataffplayResultAp.R;

import java.util.ArrayList;
import java.util.List;

public class NotificationListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    List<NotificationListModel> list=new ArrayList<>();
    Context context;
    String amount;
    public static final int VIEW_TYPE_DATA = 0;
    public static final int VIEW_TYPE_PROGRESS = 1;

    public NotificationListAdapter(Context context, View.OnClickListener onClickListener) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        if(viewType == VIEW_TYPE_DATA)
        {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.notification_list_raw,parent,false);
            return new Holder(view);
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

        }

    }

    @Override
    public int getItemCount() {
        return list.size();

    }
    public void setData(List<NotificationListModel> list)
    {
       this.list=list;
       this.amount=amount;
       notifyDataSetChanged();
    }

    static class Holder extends RecyclerView.ViewHolder
    {
        TextView notificationtitle,notificationcontent,notificationdate;
        ImageView userProfile;
        public Holder(@NonNull View itemView) {
            super(itemView);
            notificationtitle = itemView.findViewById(R.id.notificationtitle);
            notificationcontent = itemView.findViewById(R.id.notificationcontent);
            notificationdate = itemView.findViewById(R.id.notificationdate);
            userProfile= itemView.findViewById(R.id.userProfile);
        }
    }

    @Override
    public int getItemViewType(int position)
    {//if data is load, returns Progressbar viewtype.
        return list.get(position).getTitle() == "load" ? VIEW_TYPE_PROGRESS : VIEW_TYPE_DATA;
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
