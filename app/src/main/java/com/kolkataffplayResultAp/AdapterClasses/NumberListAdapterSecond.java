package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.kolkataffplayResultAp.Models.GameNumberModel;
import com.kolkataffplayResultAp.R;

import java.util.ArrayList;
import java.util.List;

public class NumberListAdapterSecond extends RecyclerView.Adapter<NumberListAdapterSecond.Holder> implements Filterable {

    View.OnClickListener onClickListener;
    Context context;
    public static List<GameNumberModel> list;
    private List<GameNumberModel> listFull;
    GameNumberModel model;

    public NumberListAdapterSecond(Context context, List<GameNumberModel> list, View.OnClickListener onClickListener)
    {
        this.context = context;
        this.list = list;
        this.onClickListener = onClickListener;
        listFull = new ArrayList<>(list);
    }

    @NonNull
    @Override
    public NumberListAdapterSecond.Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.set_value_betting_row,parent,false);
        return new Holder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull NumberListAdapterSecond.Holder holder, int position) {
        model = list.get(position);
        String countryNameString = model.getNumber();
        holder.txt_number.setText(countryNameString);
        holder.selectLayout.setOnClickListener(onClickListener);
        holder.selectLayout.setTag(position);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    @Override
    public Filter getFilter() {
        return exampleFilter;
    }
    private Filter exampleFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<GameNumberModel> filteredList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(listFull);

            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (GameNumberModel item : listFull)
                {
                    if (item.getNumber().toLowerCase().contains(filterPattern))
                    {
                        if (item.getNumber().length()!=0)
                        {
                            filteredList.add(item);
//                            FullRegistrationFragment.search_animation.setVisibility(View.GONE);
                        }
                        else
                        {
//                            FullRegistrationFragment.search_animation.setVisibility(View.VISIBLE);

                        }


                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }
        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            list.clear();
            try {
                list.addAll((List) results.values);
                notifyDataSetChanged();
            }
            catch (Exception e)
            {

            }

        }
    };

    public class Holder extends RecyclerView.ViewHolder {
        TextView txt_number;
        LinearLayout selectLayout;
        public Holder(@NonNull View itemView) {
            super(itemView);
            txt_number = itemView.findViewById(R.id.numberBetting);
            selectLayout = itemView.findViewById(R.id.selectLayout);
        }
    }
}
