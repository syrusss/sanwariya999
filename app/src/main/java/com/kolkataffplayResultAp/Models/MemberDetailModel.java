package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class MemberDetailModel {
    @SerializedName("account_no") String accountNum;
    @SerializedName("bank_name") String bankName;
    @SerializedName("ifsc_code") String ifscCode;
    @SerializedName("ac_holder_name") String accountHolderName;
    @SerializedName("branch_name") String branchName;
    @SerializedName("paytm_no") String paytmNum;
    @SerializedName("google_pay_no") String googlePayNum;
    @SerializedName("phone_pay_no") String phonePayNum;


    @SerializedName("member_name") String member_name;
    @SerializedName("member_username") String member_username;
    @SerializedName("member_wallet_balance") String member_wallet_balance;


    public String getAccountNum() {
        return accountNum;
    }

    public String getBankName() {
        return bankName;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getBranchName() {
        return branchName;
    }

    public String getPaytmNum() {
        return paytmNum;
    }

    public String getGooglePayNum() {
        return googlePayNum;
    }

    public String getPhonePayNum() {
        return phonePayNum;
    }

    public String getMember_name() {
        return member_name;
    }

    public String getMember_username() {
        return member_username;
    }

    public String getMember_wallet_balance() {
        return member_wallet_balance;
    }
}
