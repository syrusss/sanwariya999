package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class ProfileDetailsModal
{
    @SerializedName("member_name")
    String member_name;

    @SerializedName("member_mobile")
    String member_mobile;

    @SerializedName("member_wallet_balance")
    String member_wallet_balance;

    @SerializedName("member_status") String memberStatus;

    @SerializedName("account_no") String accountNum;
    @SerializedName("bank_name") String bankName;
    @SerializedName("ifsc_code") String ifscCode;
    @SerializedName("ac_holder_name") String accountHolderName;
    @SerializedName("branch_name") String branchName;
    @SerializedName("paytm_no") String paytmNum;
    @SerializedName("google_pay_no") String googlePayNum;
    @SerializedName("phone_pay_no") String phonePayNum;
    @SerializedName("member_transferstatus") String member_transferstatus;
    @SerializedName("member_bettingstatus") String member_bettingstatus;


    public String getMember_wallet_balance()
    { return member_wallet_balance; }

    public String getMember_name() { return member_name; }

    public String getMember_mobile() { return member_mobile; }

    public String getMemberStatus() {
        return memberStatus;
    }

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

    public String getMember_transferstatus() {
        return member_transferstatus;
    }

    public String getMember_bettingstatus() {
        return member_bettingstatus;
    }
}
