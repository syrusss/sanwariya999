package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class DelhiChartDayListModel
{
    @SerializedName("ResultColumn") String ResultColumn;
    @SerializedName("Digit") String Digit;

    public String getResultColumn() {
        return ResultColumn;
    }

    public String getDigit() {
        return Digit;
    }
}
