package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Models.GameNumberModel;
import com.kolkataffplayResultAp.R;

import java.util.ArrayList;
import java.util.List;

public class OpenGameListAdapter extends RecyclerView.Adapter<OpenGameListAdapter.Holder> {
    List<GameNumberModel> list=new ArrayList<>();
    Context context;
    String amount;
    View.OnClickListener onClickListener;
    public OpenGameListAdapter(List<GameNumberModel> list, Context context,View.OnClickListener onClickListener) {
        this.list = list;
        this.context = context;
        this.onClickListener = onClickListener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.open_game_list_row,parent,false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
             holder.number.setText(String.valueOf(list.get(position).getNumber()));
             holder.amount.setText(amount);
        holder.deleteMultiList.setOnClickListener(onClickListener);
        holder.deleteMultiList.setTag(position);
    }

    @Override
    public int getItemCount() {
        return list.size();

    }
    public void setData(List<GameNumberModel> list,String amount)
    {
       this.list=list;
       this.amount=amount;
       notifyDataSetChanged();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView number,amount;
        ImageView deleteMultiList;
        public Holder(@NonNull View itemView) {
            super(itemView);
            number = itemView.findViewById(R.id.number);
            amount = itemView.findViewById(R.id.amount);
            deleteMultiList= itemView.findViewById(R.id.deleteMultiList);
        }
    }
}
