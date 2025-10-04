package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class GameOfferNotificationModel {
    @SerializedName("id")
    private String id;
    
    @SerializedName("title")
    private String title;
    
    @SerializedName("sub_title")
    private String sub_title;
    
    @SerializedName("member_status_text")
    private String member_status_text;

    public GameOfferNotificationModel() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSub_title() {
        return sub_title;
    }

    public void setSub_title(String sub_title) {
        this.sub_title = sub_title;
    }

    public String getMember_status_text() {
        return member_status_text;
    }

    public void setMember_status_text(String member_status_text) {
        this.member_status_text = member_status_text;
    }
}
