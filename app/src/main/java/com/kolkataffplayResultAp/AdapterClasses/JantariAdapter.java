package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Models.JantariViewmodel;

import com.kolkataffplayResultAp.TabFragments.JantariFragment;
import com.kolkataffplayResultAp.R;
import java.util.List;

public class JantariAdapter extends RecyclerView.Adapter<JantariAdapter.Holder> {
    Context context;
    List<String> list;
    TextWatcher textWatcher;
    View.OnClickListener onClickListener;

    public JantariAdapter(Context context, List<String> list, TextWatcher textWatcher) {
        this.context = context;
        this.list = list;
        this.textWatcher = textWatcher;
        this.onClickListener = onClickListener;
        JantariFragment.jantariViewmodels.clear();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.jantari_counting_row, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {

        holder.listCounting.setText(String.valueOf(list.get(position)));
        holder.jan_enumber.addTextChangedListener(textWatcher);
        JantariFragment.jantariViewmodels.add(new JantariViewmodel(holder.listCounting, holder.jan_enumber));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView listCounting;
        EditText jan_enumber;

        public Holder(@NonNull View itemView) {
            super(itemView);
            listCounting = itemView.findViewById(R.id.listCounting);
            jan_enumber = itemView.findViewById(R.id.jan_enumber);

        }
    }


}
