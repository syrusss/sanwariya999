package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;


public class TabGameList{
    @SerializedName("market_game_id")
    String market_game_id;
    @SerializedName("game_name")
    String tab_game_name;

    public String getMarket_game_id() {
        return market_game_id;
    }

    public String getTab_game_name() {
        return tab_game_name;
    }

    public void setMarket_game_id(String market_game_id) {
        this.market_game_id = market_game_id;
    }

    public void setTab_game_name(String tab_game_name) {
        this.tab_game_name = tab_game_name;
    }
}
