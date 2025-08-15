package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class BannerModel {
    @SerializedName("offerid")
    private String offerid;
    @SerializedName("offerimages")
    private String offerimages;

    @SerializedName("sliderimages")
    private int sliderimages;


    public BannerModel(int sliderimages) {
        this.sliderimages = sliderimages;
    }

    public int getSliderimages() {
        return sliderimages;
    }

    public String getOfferid() {
        return offerid;
    }

    public String getOfferimages() {
        return offerimages;
    }
}
