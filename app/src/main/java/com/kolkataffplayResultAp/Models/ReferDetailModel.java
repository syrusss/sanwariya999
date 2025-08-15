package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class ReferDetailModel
{


    @SerializedName("status")
    String status;

    @SerializedName("appurl")
    String appurl;

    @SerializedName("playdescription")
    String playdescription;

    @SerializedName("OfferTitle")
    String OfferTitle;

    @SerializedName("OfferDescription")
    String OfferDescription;

    @SerializedName("Offerimage")
    String Offerimage;

    @SerializedName("youtubelink")
    String youtubelink;

    public String getStatus() {
        return status;
    }

    public String getAppurl() {
        return appurl;
    }

    public String getOfferTitle() {
        return OfferTitle;
    }

    public String getOfferDescription() {
        return OfferDescription;
    }

    public String getOfferimage() {
        return Offerimage;
    }

    public String getYoutubelink() {
        return youtubelink;
    }

    public String getPlaydescription() {
        return playdescription;
    }
}
