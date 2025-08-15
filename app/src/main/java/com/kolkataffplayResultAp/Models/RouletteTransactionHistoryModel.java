package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class RouletteTransactionHistoryModel {


    @SerializedName("transaction_id") String transaction_id;
    @SerializedName("transaction_amount") String transaction_amount;
    @SerializedName("member_id") String member_id;
    @SerializedName("game_name") String game_name;
    @SerializedName("bat_number") String bat_number;
    @SerializedName("roulette_open_time") String roulette_open_time;
    @SerializedName("roulette_close_time") String roulette_close_time;
    @SerializedName("roulette_betting_date") String roulette_betting_date;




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

    public String getRoulette_open_time() {
        return roulette_open_time;
    }

    public String getRoulette_close_time() {
        return roulette_close_time;
    }

    public String getRoulette_betting_date() {
        return roulette_betting_date;
    }
}
