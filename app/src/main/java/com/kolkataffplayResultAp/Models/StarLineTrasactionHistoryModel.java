package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class StarLineTrasactionHistoryModel {
    @SerializedName("transaction_id") String transaction_id;
    @SerializedName("transaction_amount") String transaction_amount;
    @SerializedName("member_id") String member_id;
    @SerializedName("game_name") String game_name;
    @SerializedName("bat_number") String bat_number;
    @SerializedName("bat_date") String bat_date;

    public String getTransaction_id() {
        return transaction_id;
    }

    public String getTransaction_amount() {
        return transaction_amount;
    }

    public String getMember_id() {
        return member_id;
    }

    public String getGame_name() {
        return game_name;
    }

    public String getBat_number() {
        return bat_number;
    }

    public String getBat_date() {
        return bat_date;
    }
}
