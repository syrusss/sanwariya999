package com.sanwariya999.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;


import com.sanwariya999.Models.GameNumberModel;
import com.sanwariya999.R;

import java.util.ArrayList;
import java.util.List;

public class NumberListAdapter extends RecyclerView.Adapter<NumberListAdapter.Holder> implements Filterable
{
    Context context;
    GameNumberModel model;
    View.OnClickListener onClickListener;
    private List<GameNumberModel> mFilteredList;
    public  static List<GameNumberModel> selectedlist=new ArrayList<>();
    public MyFilter mFilter;

    public static List<GameNumberModel> list=new ArrayList<>();
    public  List<GameNumberModel> list1=new ArrayList<>();
    private List<GameNumberModel> listFull=new ArrayList<>();



    public NumberListAdapter(Context context, List<GameNumberModel> list,List<GameNumberModel> selectedlist, View.OnClickListener onClickListener)
    {
        this.context = context;
        this.list1 = list;
        this.selectedlist=selectedlist;
        this.onClickListener = onClickListener;
        mFilteredList = new ArrayList<>(list);
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(context).inflate(R.layout.number_list_raw,parent,false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position)
    {
        model = list1.get(position);
        String numberText = model.getNumber();
        holder.txt_number.setText(numberText);
        
        // Set number in circle
        if (holder.numberCircle != null) {
            holder.numberCircle.setText(numberText);
        }
        
        holder.check_select.setOnClickListener(onClickListener);
        holder.layout_Selection.setOnClickListener(onClickListener);
        holder.layout_Selection.setTag(position);
        holder.check_select.setTag(position);

        if(selectedlist.contains(list1.get(position)))
        {
            holder.layout_Selection.setBackground(ContextCompat.getDrawable(context, R.drawable.background_selection));
            holder.txt_number.setTextColor(ContextCompat.getColor(context, R.color.white));
            if (holder.checkIcon != null) {
                holder.checkIcon.setVisibility(View.VISIBLE);
            }
        }
        else
        {
            holder.layout_Selection.setBackground(ContextCompat.getDrawable(context, R.drawable.background_non_selected));
            holder.txt_number.setTextColor(ContextCompat.getColor(context, R.color.black));
            if (holder.checkIcon != null) {
                holder.checkIcon.setVisibility(View.GONE);
            }
        }
//        holder.check_select.setChecked(model.getCheck());

    }

    @Override
    public int getItemCount()
    {
        return list1.size();
    }

    public void setData(List<GameNumberModel> list)
    {
        this.list1=list;
        notifyDataSetChanged();
    }
    public void setData(List<GameNumberModel> list,List<GameNumberModel> selectedlist)
    {
        this.list1=list;
        this.selectedlist=selectedlist;
        notifyDataSetChanged();
    }


    @Override
    public Filter getFilter() {

        if (mFilter == null){
            list1.clear();
            list1.addAll(this.list1);
            mFilter = new MyFilter(this,mFilteredList);
        }
        return mFilter;

    }

    private static class MyFilter extends Filter {

        private final NumberListAdapter myAdapter;
        private final List<GameNumberModel> originalList;
        private final List<GameNumberModel> filteredList;

        private MyFilter(NumberListAdapter myAdapter, List<GameNumberModel> originalList) {
            this.myAdapter = myAdapter;
            this.originalList = originalList;
            this.filteredList = new ArrayList<GameNumberModel>();
        }

        @Override
        protected FilterResults performFiltering(CharSequence charSequence) {

            filteredList.clear();
            final FilterResults results = new FilterResults();
            if (charSequence.length() == 0) {
                filteredList.addAll(originalList);
            } else {
                final String filterPattern = charSequence.toString().toLowerCase().trim();
                for (GameNumberModel user : originalList) {
                    if (user.getNumber().toLowerCase().contains(filterPattern)) {
                        filteredList.add(user);
                    }
                }
            }

            results.values = filteredList;
            results.count = filteredList.size();
            return results;

        }

        @Override
        protected void publishResults(CharSequence charSequence, FilterResults filterResults) {

            myAdapter.list1.clear();
            myAdapter.list1.addAll((ArrayList<GameNumberModel>) filterResults.values);
            myAdapter.notifyDataSetChanged();

        }
    }
    public List<GameNumberModel> getallSelectedItem()
    {
        return selectedlist;
    }

    public void setselected(int pos)
    {
        if(selectedlist.contains(list1.get(pos)))
        {
            selectedlist.remove(list1.get(pos));
        }
        else
        {
            selectedlist.add(list1.get(pos));
        }
        notifyItemChanged(pos);
    }
    public void setselected(GameNumberModel gameNumberModel)
    {
        if(selectedlist.contains(gameNumberModel))
        {
            selectedlist.remove(gameNumberModel);
        }
        else
        {
            selectedlist.add(gameNumberModel);
        }
        notifyDataSetChanged();
    }


    public class Holder extends RecyclerView.ViewHolder
    {
        TextView txt_number, numberCircle;
        CheckBox check_select;
        RelativeLayout layout_Selection;
        MaterialCardView cardView;
        android.widget.ImageView checkIcon;

        public Holder(@NonNull View itemView)
        {
            super(itemView);
            txt_number = itemView.findViewById(R.id.txt_number);
            check_select = itemView.findViewById(R.id.check_select);
            layout_Selection = itemView.findViewById(R.id.layout_Selection);
            cardView = itemView.findViewById(R.id.card_number_item);
            checkIcon = itemView.findViewById(R.id.check_select_icon);
            numberCircle = itemView.findViewById(R.id.numberCircle);
        }
    }
}

