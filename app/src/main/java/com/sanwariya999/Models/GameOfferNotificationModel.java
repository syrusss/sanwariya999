package com.sanwariya999.Models;

import com.google.gson.annotations.SerializedName;

public class GameOfferNotificationModel {
    @SerializedName("id")
    private String id;
    
    @SerializedName("title")
    private String title;
    
    // API provides message body and created time
    @SerializedName("message")
    private String message;
    
    @SerializedName("created_at")
    private String created_at;
    
    @SerializedName("status")
    private String status;

    // Per-user read state from API: 0 = unread, 1 = read
    @SerializedName("is_read")
    private String is_read;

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

    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public String getCreated_at() {
        return created_at;
    }
    
    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }

    public String getIs_read() {
        return is_read;
    }

    public void setIs_read(String is_read) {
        this.is_read = is_read;
    }
}

