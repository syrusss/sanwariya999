package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.kolkataffplayResultAp.Models.StarLineChartModel;

import com.kolkataffplayResultAp.R;
import java.util.List;

public class StarLineChartAdapter extends RecyclerView.Adapter<StarLineChartAdapter.Holder> {
    List<StarLineChartModel> list;
    StarLineChartModel model;
    Context context;

    public StarLineChartAdapter(List<StarLineChartModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.star_line_winngin_list, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        model = list.get(position);
        if (model != null) {
            //get all digit
            holder.txt1.setText(model.getDigit1());
            holder.txt2.setText(model.getDigit2());
            holder.txt3.setText(model.getDigit3());
            holder.txt4.setText(model.getDigit4());
            holder.txt5.setText(model.getDigit5());
            holder.txt6.setText(model.getDigit6());
            holder.txt7.setText(model.getDigit7());
            holder.txt8.setText(model.getDigit8());
            holder.txt9.setText(model.getDigit9());
            holder.txt10.setText(model.getDigit10());
            holder.txt11.setText(model.getDigit11());
            holder.txt12.setText(model.getDigit12());
            holder.txt13.setText(model.getDigit13());
            holder.date.setText(model.getBatDate());
            //get all pana

            holder.text1.setText(model.getPana1());
            holder.text2.setText(model.getPana2());
            holder.text3.setText(model.getPana3());
            holder.text4.setText(model.getPana4());
            holder.text5.setText(model.getPana5());
            holder.text6.setText(model.getPana6());
            holder.text7.setText(model.getPana7());
            holder.text8.setText(model.getPana8());
            holder.text9.setText(model.getPana9());
            holder.text10.setText(model.getPana10());
            holder.text11.setText(model.getPana11());
            holder.text12.setText(model.getPana12());
            holder.text13.setText(model.getPana13());

        }

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class Holder extends RecyclerView.ViewHolder {
        TextView text1, text2, text3, text4, text5, text6, text7, text8, text9, text10, text11, text12, text13;
        TextView txt1, txt2, txt3, txt4, txt5, txt6, txt7, txt8, txt9, txt10, txt11, txt12, txt13;
        TextView date;

        public Holder(@NonNull View itemView) {
            super(itemView);
            //text digit

            txt1 = itemView.findViewById(R.id.txt1);
            date = itemView.findViewById(R.id.date);
            txt2 = itemView.findViewById(R.id.txt2);
            txt3 = itemView.findViewById(R.id.txt3);
            txt4 = itemView.findViewById(R.id.txt4);
            txt5 = itemView.findViewById(R.id.txt5);
            txt6 = itemView.findViewById(R.id.txt6);
            txt7 = itemView.findViewById(R.id.txt7);
            txt8 = itemView.findViewById(R.id.txt8);
            txt9 = itemView.findViewById(R.id.txt9);
            txt10 = itemView.findViewById(R.id.txt10);
            txt11 = itemView.findViewById(R.id.txt11);
            txt12 = itemView.findViewById(R.id.txt12);
            txt13 = itemView.findViewById(R.id.txt13);

            ///txt pana
            text1 = itemView.findViewById(R.id.text1);
            text2 = itemView.findViewById(R.id.text2);
            text3 = itemView.findViewById(R.id.text3);
            text4 = itemView.findViewById(R.id.text4);
            text5 = itemView.findViewById(R.id.text5);
            text6 = itemView.findViewById(R.id.text6);
            text7 = itemView.findViewById(R.id.text7);
            text8 = itemView.findViewById(R.id.text8);
            text9 = itemView.findViewById(R.id.text9);
            text10 = itemView.findViewById(R.id.text10);
            text11 = itemView.findViewById(R.id.text11);
            text12 = itemView.findViewById(R.id.text12);
            text13 = itemView.findViewById(R.id.text13);


        }
    }
}
