package com.kolkataffplayResultAp.Utility;

import com.kolkataffplayResultAp.Models.GameNumberModel;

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
