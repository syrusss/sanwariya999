package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class NotificationListModel
{

    @SerializedName("notificationid") String notificationid;
    @SerializedName("title") String title;
    @SerializedName("cotent") String cotent;
    @SerializedName("profile_picture") String profile_picture;

    @SerializedName("created_time") String created_time;
    @SerializedName("seen_status") String seen_status;

    public NotificationListModel(String title) {
        this.title = title;
    }

    public String getNotificationid()
    {
        return notificationid;
    }

    public String getTitle()
    {
        return title;
    }

    public String getCotent()
    {
        return cotent;
    }

    public String getProfile_picture()
    {
        return profile_picture;
    }

    public String getCreated_time()
    {
        return created_time;
    }

    public String getSeen_status()
    {
        return seen_status;
    }
}
