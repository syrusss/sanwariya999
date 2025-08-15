package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class StarLineRateModel {
    @SerializedName("gameName") String GameName;
    @SerializedName("gameRate") String GameRate;

    public String getGameName() {
        return GameName;
    }

    public String getGameRate() {
        return GameRate;
    }
}
