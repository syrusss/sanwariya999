package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class GameListModel {
    @SerializedName("game_id")
    String gameId;
    @SerializedName("game_name")
    String gameName;
    @SerializedName("game_icon")
    String gameIcon;

    public String getGameId() {
        return gameId;
    }

    public String getGameName() {
        return gameName;
    }

    public String getGameIcon() {
        return gameIcon;
    }
}
