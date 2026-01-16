package com.sanwariya999.Utility;

import com.sanwariya999.Models.GameNumberModel;

import java.util.ArrayList;
import java.util.List;

public class GameNumberList {
    private static List<GameNumberModel> gameNumberList = new ArrayList<>();

    public static List<GameNumberModel> getGameNumberList() {
        return gameNumberList;
    }

    public static void setGameNumberList(List<GameNumberModel> gameNumberList) {
        GameNumberList.gameNumberList = gameNumberList;
    }
}

