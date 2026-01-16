package com.sanwariya999.Models;

import com.google.gson.annotations.SerializedName;

public class UpdateStatusResponse {

    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private StatusData data;

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public StatusData getData() {
        return data;
    }

    public static class StatusData {
        @SerializedName("member_id")
        private String memberId;

        @SerializedName("current_login_status")
        private String currentLoginStatus;

        @SerializedName("last_login")
        private String lastLogin;

        public String getMemberId() {
            return memberId;
        }

        public String getCurrentLoginStatus() {
            return currentLoginStatus;
        }

        public String getLastLogin() {
            return lastLogin;
        }
    }
}


