package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class WinningNumberModelRoulette {

    @SerializedName("winning_date") String winnningDate;
    @SerializedName("winning_time") String winningTime;
    @SerializedName("winning_number") String winningNumber;

    public String getWinnningDate() {
        return winnningDate;
    }

    public String getWinningTime() {
        return winningTime;
    }

    public String getWinningNumber() {
        return winningNumber;
    }
}
