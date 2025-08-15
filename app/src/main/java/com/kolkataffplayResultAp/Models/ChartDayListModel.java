package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class ChartDayListModel
{
    @SerializedName("panelfirst") String panelfirst;
    @SerializedName("panelsecond") String panelsecond;
    @SerializedName("panelthird") String panelthird;
    @SerializedName("Date") String Date;

    public String getPanelfirst() {
        return panelfirst;
    }

    public String getPanelsecond() {
        return panelsecond;
    }

    public String getPanelthird() {
        return panelthird;
    }

    public String getDate() {
        return Date;
    }
}
