package com.kalyan786.Models;

import com.google.gson.annotations.SerializedName;

public class GameRateModel {

    @SerializedName("gameName") String gameName;
    @SerializedName("gameAmount") String gameAmount;

    public String getGameName() {
        return gameName;
    }

    public String getGameAmount() {
        return gameAmount;
    }
}

