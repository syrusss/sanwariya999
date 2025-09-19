package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.kolkataffplayResultAp.Models.Message;
import com.kolkataffplayResultAp.Models.MessageType;
import com.kolkataffplayResultAp.Utils.LanguageManager;
import com.kolkataffplayResultAp.Utils.TranslationManager;
import com.kolkataffplayResultAp.R;

import java.util.ArrayList;
import java.util.List;


/**
 * Created by hendiware on 2016/12 .
 */

public class MessagingAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<com.kolkataffplayResultAp.Models.Message> messages=new ArrayList<>();
    private Context context;
    View.OnClickListener onClickListener;

    /**
     * Constructor for Adapter
     *
     * @param messages list of messages will showed
     * @param context  context
     */
    public MessagingAdapter(List<com.kolkataffplayResultAp.Models.Message> messages, Context context, View.OnClickListener onClickListener) {
        this.messages = messages;
        this.context = context;
        this.onClickListener=onClickListener;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == MessageType.SENT_TEXT) {
            return new SentTextHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.row_sent_message_text, parent, false));
        } else if (viewType == MessageType.SENT_IMAGE) {
            return new SentImageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.row_sent_message_img, parent, false));
        } else if (viewType == MessageType.RECEIVED_TEXT) {
            return new ReceivedTextHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.row_received_message_text, parent, false));
        } else if (viewType == MessageType.RECEIVED_IMAGE) {
            return new ReceivedImageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.row_received_message_img, parent, false));
        }

        return null;
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder mHolder, int position) {

        int type = getItemViewType(position);
        com.kolkataffplayResultAp.Models.Message message = messages.get(position);

        if (type == MessageType.SENT_TEXT) {
            SentTextHolder holder = (SentTextHolder) mHolder;
            holder.tvTime.setText(message.getTime());
            String original = message.getContent();
            maybeTranslateAndSet(holder.tvMessageContent, original);

        }
        else if (type == MessageType.SENT_IMAGE) {
            SentImageHolder holder = (SentImageHolder) mHolder;
            holder.tvTime.setText(message.getTime());

            holder.layout_dialog.setTag(R.integer.type,position);
            holder.layout_dialog.setTag(R.integer.type2,holder.imgMsg);
            holder.layout_dialog.setOnClickListener(onClickListener);
            Glide.with(context).load( message.getContent()).into(holder.imgMsg);
        }



        else if (type == MessageType.RECEIVED_TEXT)
        {
            ReceivedTextHolder holder = (ReceivedTextHolder) mHolder;
            holder.tvTime.setText(message.getTime());
            String name = message.getUsername();
            String content = message.getContent();
            maybeTranslateAndSet(holder.tvUsername, name);
            maybeTranslateAndSet(holder.tvMessageContent, content);
        } else if (type == MessageType.RECEIVED_IMAGE)
        {
            ReceivedImageHolder holder = (ReceivedImageHolder) mHolder;
            holder.tvTime.setText(message.getTime());
            maybeTranslateAndSet(holder.tvUsername, message.getUsername());

            holder.layout_dialog.setTag(R.integer.type,position);
            holder.layout_dialog.setTag(R.integer.type2,holder.imgMsg);
            holder.layout_dialog.setOnClickListener(onClickListener);
            Glide.with(context).load( message.getContent()).into(holder.imgMsg);

        }

    }


    @Override
    public int getItemCount() {
        return messages.size();
    }

    @Override
    public int getItemViewType(int position) {

        Message message = messages.get(position);

            if (message.getType().equals("1")) {
                return MessageType.SENT_TEXT;
            } else if (message.getType().equals("2")) {
                return MessageType.SENT_IMAGE;
            }
            else if (message.getType().equals("3")) {
                return MessageType.RECEIVED_TEXT;
            } else if (message.getType().equals("4")) {
                return MessageType.RECEIVED_IMAGE;
            }


        return super.getItemViewType(position);
    }

    private void maybeTranslateAndSet(final TextView textView, final String text) {
        if (text == null) {
            textView.setText("");
            return;
        }
        String lang = LanguageManager.getInstance(context).getCurrentLanguage();
        if ("en".equalsIgnoreCase(lang)) {
            textView.setText(text);
            return;
        }
        final int bindTag = text.hashCode();
        textView.setTag(bindTag);
        TranslationManager.getInstance(context).translateToAppLanguage(text, new TranslationManager.TranslationCallback() {
            @Override
            public void onTranslated(String translatedText) {
                Object tag = textView.getTag();
                if (tag instanceof Integer && ((Integer) tag) == bindTag) {
                    textView.setText(translatedText);
                }
            }
        });
    }

    // sent message holders
    class SentMessageHolder extends RecyclerView.ViewHolder {

        TextView tvTime;

        public SentMessageHolder(View itemView) {
            super(itemView);
            tvTime = itemView.findViewById(R.id.tv_time);
        }
    }

    class SentTextHolder extends SentMessageHolder {

        TextView tvMessageContent;

        public SentTextHolder(View itemView) {
            super(itemView);
            tvMessageContent = itemView.findViewById(R.id.tv_message_content);

        }
    }

    // sent message with type image
    class SentImageHolder extends SentMessageHolder {

        ImageView imgMsg;
        FrameLayout layout_dialog;
        public SentImageHolder(View itemView) {
            super(itemView);

            imgMsg = itemView.findViewById(R.id.img_msg);
            layout_dialog = itemView.findViewById(R.id.layout_dialog);

        }
    }

    // received message holders
    class ReceivedMessageHolder extends RecyclerView.ViewHolder {

        TextView tvUsername;

        TextView tvTime;

        public ReceivedMessageHolder(View itemView) {
            super(itemView);
            tvUsername = itemView.findViewById(R.id.tv_username);
            tvTime = itemView.findViewById(R.id.tv_time);
        }
    }

    // received message with type text
    class ReceivedTextHolder extends ReceivedMessageHolder {

        TextView tvMessageContent;

        public ReceivedTextHolder(View itemView) {
            super(itemView);
            tvMessageContent = itemView.findViewById(R.id.tv_message_content);
        }
    }

    // received message with type image

    class ReceivedImageHolder extends ReceivedMessageHolder {

        ImageView imgMsg;
        FrameLayout layout_dialog;
        public ReceivedImageHolder(View itemView) {
            super(itemView);
            imgMsg = itemView.findViewById(R.id.img_msg);
            layout_dialog = itemView.findViewById(R.id.layout_dialog);
        }
    }


}
