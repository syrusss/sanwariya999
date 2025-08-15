package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class DelhiChartMainDayListModel
{
    @SerializedName("ResultRow")
    List<com.kolkataffplayResultAp.Models.DelhiChartDayListModel> delhiChartDayListModels;
    @SerializedName("title") String title;
    public DelhiChartMainDayListModel(String title) {
        this.title = title;
    }

    public List<com.kolkataffplayResultAp.Models.DelhiChartDayListModel> getDelhiChartDayListModels() {
        return delhiChartDayListModels;
    }

    public String getTitle() {
        return title;
    }
}
