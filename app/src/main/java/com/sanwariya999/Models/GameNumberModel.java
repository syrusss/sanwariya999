package com.sanwariya999.Models;

import com.google.gson.annotations.SerializedName;

public class GameNumberModel {
    @SerializedName("number") String number;
    @SerializedName("isCheck") Boolean isCheck;

    public GameNumberModel(String number, Boolean isCheck) {
        this.number = number;
        this.isCheck = isCheck;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Boolean getCheck() {
        return isCheck;
    }

    public void setCheck(Boolean check) {
        isCheck = check;
    }

    public GameNumberModel() {
        // Default constructor for serialization
    }
}

