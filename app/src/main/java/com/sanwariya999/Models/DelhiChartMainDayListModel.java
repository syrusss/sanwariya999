package com.sanwariya999.Models;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class DelhiChartMainDayListModel
{
    @SerializedName("ResultRow")
    List<com.sanwariya999.Models.DelhiChartDayListModel> delhiChartDayListModels;
    @SerializedName("title") String title;
    public DelhiChartMainDayListModel(String title) {
        this.title = title;
    }

    public List<com.sanwariya999.Models.DelhiChartDayListModel> getDelhiChartDayListModels() {
        return delhiChartDayListModels;
    }

    public String getTitle() {
        return title;
    }
}

