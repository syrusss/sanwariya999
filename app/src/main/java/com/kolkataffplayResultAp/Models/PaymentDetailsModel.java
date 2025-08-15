package com.kolkataffplayResultAp.Models;

import com.google.gson.annotations.SerializedName;

public class PaymentDetailsModel {
    @SerializedName("account_no") String accountNum;
    @SerializedName("bank_name") String bankName;
    @SerializedName("ifsc_code") String ifscCode;
    @SerializedName("ac_holder_name") String accountHolderName;
    @SerializedName("branch_name") String branchName;
    @SerializedName("paytm_no") String paytmNum;
    @SerializedName("google_pay_no") String googlePayNum;
    @SerializedName("phone_pay_no") String phonePayNum;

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
}
