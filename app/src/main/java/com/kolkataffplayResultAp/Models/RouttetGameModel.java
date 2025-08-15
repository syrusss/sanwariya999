package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class RouttetGameModel {
    @SerializedName("gameOpenTime") String gameOpenTime;
    @SerializedName("gameCloseTime") String gameCloseTime;
    @SerializedName("gameActiveStatus") String gameActiveStatus;
    @SerializedName("Duration") long Duration;
    @SerializedName("gameid") long gameid;
    public String getGameOpenTime() {
        return gameOpenTime;
    }

    public String getGameCloseTime() {
        return gameCloseTime;
    }

    public String getGameActiveStatus() {
        return gameActiveStatus;
    }

    public long getDuration() {
        return Duration;
    }

    public long getGameid() {
        return gameid;
    }
}
