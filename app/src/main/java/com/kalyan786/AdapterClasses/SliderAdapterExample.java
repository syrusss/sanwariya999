/*
package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.kolkataffplayResultAp.Models.BannerModel;
import com.kolkataffplayResultAp.R;
import com.smarteist.autoimageslider.SliderViewAdapter;


import java.util.ArrayList;
import java.util.List;

public class SliderAdapterExample extends SliderViewAdapter<SliderAdapterExample.SliderAdapterVH> {

    private Context context;
    private List<BannerModel> ModelList=new ArrayList<>();

    public SliderAdapterExample(Context context) {
        this.context = context;
    }

    public void renewItems(  List<BannerModel> ModelList) {
        this.ModelList = ModelList;
        notifyDataSetChanged();
    }

    public void deleteItem(int position) {
        this.ModelList.remove(position);
        notifyDataSetChanged();
    }

    public void addItem(BannerModel sliderItem) {
        this.ModelList.add(sliderItem);
        notifyDataSetChanged();
    }

    @Override
    public SliderAdapterVH onCreateViewHolder(ViewGroup parent)
    {
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.image_slider_layout_item, null);
        return new SliderAdapterVH(inflate);
    }

    @Override
    public void onBindViewHolder(SliderAdapterVH viewHolder, final int position) {

        BannerModel sliderItem = ModelList.get(position);
        viewHolder.textViewDescription.setTextColor(Color.WHITE);
//        viewHolder.imageViewBackground.setImageDrawable((Drawable) sliderItem.getSliderimages());
        Glide.with(viewHolder.itemView)
                .load( sliderItem.getSliderimages())
                .into(viewHolder.imageViewBackground);

//        viewHolder.itemView.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Toast.makeText(context, "This is item in position " + position, Toast.LENGTH_SHORT).show();
//            }
//        });
    }

    @Override
    public int getCount() {
        //slider view count could be dynamic size
        return ModelList.size();
    }

    class SliderAdapterVH extends SliderViewAdapter.ViewHolder {

        View itemView;
        ImageView imageViewBackground;
        ImageView imageGifContainer;
        TextView textViewDescription;

        public SliderAdapterVH(View itemView) {
            super(itemView);
            imageViewBackground = itemView.findViewById(R.id.iv_auto_image_slider);
            imageGifContainer = itemView.findViewById(R.id.iv_gif_container);
            textViewDescription = itemView.findViewById(R.id.tv_auto_image_slider);
            this.itemView = itemView;
        }
    }

}
*/

//package com.kolkataffplayResultAp.AdapterClasses;
//
//import android.content.Context;
//import android.graphics.Color;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.ImageView;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//
//import com.bumptech.glide.Glide;
//import com.kolkataffplayResultAp.Models.BannerModel;
//import com.kolkataffplayResultAp.R;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class SliderAdapterExample extends RecyclerView.Adapter<SliderAdapterExample.SliderAdapterVH> {
//
//    private Context context;
//    private List<BannerModel> modelList = new ArrayList<>();
//
//    public SliderAdapterExample(Context context) {
//        this.context = context;
//    }
//
//    public void renewItems(List<BannerModel> modelList) {
//        this.modelList = modelList;
//        notifyDataSetChanged();
//    }
//
//    public void deleteItem(int position) {
//        this.modelList.remove(position);
//        notifyDataSetChanged();
//    }
//
//    public void addItem(BannerModel sliderItem) {
//        this.modelList.add(sliderItem);
//        notifyDataSetChanged();
//    }
//
//    @NonNull
//    @Override
//    public SliderAdapterVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View inflate = LayoutInflater.from(parent.getContext())
//                .inflate(R.layout.image_slider_layout_item, parent, false);
//        return new SliderAdapterVH(inflate);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull SliderAdapterVH viewHolder, final int position) {
//        BannerModel sliderItem = modelList.get(position);
//        viewHolder.textViewDescription.setTextColor(Color.WHITE);
//
//        Glide.with(viewHolder.itemView)
//                .load(sliderItem.getSliderimages())
//                .into(viewHolder.imageViewBackground);
//    }
//
//    @Override
//    public int getItemCount() {
//        return modelList.size();
//    }
//
//    static class SliderAdapterVH extends RecyclerView.ViewHolder {
//        View itemView;
//        ImageView imageViewBackground;
//        ImageView imageGifContainer;
//        TextView textViewDescription;
//
//        public SliderAdapterVH(View itemView) {
//            super(itemView);
//            imageViewBackground = itemView.findViewById(R.id.iv_auto_image_slider);
//            imageGifContainer = itemView.findViewById(R.id.iv_gif_container);
//            textViewDescription = itemView.findViewById(R.id.tv_auto_image_slider);
//            this.itemView = itemView;
//        }
//    }
//}

