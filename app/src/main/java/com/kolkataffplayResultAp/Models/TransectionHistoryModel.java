package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class TransectionHistoryModel {
    @SerializedName("SenderName")
    String sender_name;
    @SerializedName("ReciverName")
    String reciver_name;
    @SerializedName("transaction_id")
    String transaction_id;
    @SerializedName("transaction_amount")
    String transaction_amount;
    @SerializedName("transaction_update_date")
    String transaction_update_date;
    @SerializedName("transaction_type")
    String transaction_type;
    @SerializedName("transaction_title")
    String title;
    @SerializedName("market_name")
    String market_name;
    @SerializedName("game_name")
    String game_name;
    @SerializedName("bat_number")
    String bat_number;

    public String getTitle() {
        return title;
    }

    public String getSender_name() {
        return sender_name;
    }

    public String getReciver_name() {
        return reciver_name;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public String getTransaction_amount() {
        return transaction_amount;
    }

    public String getTransaction_update_date() {
        return transaction_update_date;
    }

    public String getTransaction_type() {
        return transaction_type;
    }

    public String getMarket_name() {
        return market_name;
    }

    public String getGame_name() {
        return game_name;
    }

    public String getBat_number() {
        return bat_number;
    }
}
