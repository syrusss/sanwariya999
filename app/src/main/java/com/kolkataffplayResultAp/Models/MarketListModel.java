package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class MarketListModel {
    @SerializedName("marketId") String marketId;
    @SerializedName("marketName") String marketName;
    @SerializedName("marketOpenTime") String marketOpenTime;
    @SerializedName("marketCloseTime") String marketCloseTime;
    @SerializedName("marketActiveStatus") String marketActiveStatus;
    @SerializedName("marketTodayOpenNumber") String marketTodayOpenNumber;
    @SerializedName("market_type") String market_type;
    @SerializedName("Duration") long Duration;
    @SerializedName("delhiNumber") String delhiNumber;


    public String getMarketId() {
        return marketId;
    }

    public String getMarketName() {
        return marketName;
    }

    public String getMarketOpenTime() {
        return marketOpenTime;
    }

    public String getMarketCloseTime() {
        return marketCloseTime;
    }

    public String getMarketActiveStatus() {
        return marketActiveStatus;
    }

    public String getMarketTodayOpenNumber() {
        return marketTodayOpenNumber;
    }

    public long getDuration() {
        return Duration;
    }

    public String getMarket_type() {
        return market_type;
    }

    public String getDelhiNumber() {
        return delhiNumber;
    }
}
