package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class StarLineMarketModel
{

    @SerializedName("market_id")
    String market_id;

    @SerializedName("market_name")
    String market_name;

    @SerializedName("market_time")
    String market_time;

    @SerializedName("market_date")
    String market_date;

    @SerializedName("winningNumberStarLine")
    String winningNumberStarLine;

    @SerializedName("Duration")
    long Duration;

    @SerializedName("active_status")
    String active_status;

    public String getMarket_time() {
        return market_time;
    }

    public String getMarket_date() {
        return market_date;
    }

    public String getWinningNumberStarLine() {
        return winningNumberStarLine;
    }

    public String getActive_status() {
        return active_status;
    }

    public long getDuration() {
        return Duration;
    }

    public String getMarket_name() {
        return market_name;
    }

    public String getMarket_id() {
        return market_id;
    }
}
