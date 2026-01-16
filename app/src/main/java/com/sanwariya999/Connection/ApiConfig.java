
package com.sanwariya999.Connection;


import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.UpdateStatusResponse;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;


public interface ApiConfig
{
    @FormUrlEncoded
    @POST("otpVerificationRegistration.php")
    Call<DataResponse> sendOtp(@Field("mobileNum") String mobile_num,
                               @Field("status") String status);
    @POST("offerTable.php")
    Call<DataResponse> offerTable();

    @FormUrlEncoded
    @POST("otpVerificationRegistration.php")
    Call<DataResponse> verifyOtp(@Field("mobileNum") String mobile_num,
                                 @Field("otp") String otp,
                                 @Field("status") String status);



    @FormUrlEncoded
    @POST("otpVerificationForgatePass.php")
    Call<DataResponse> sendOtpForgatePass(@Field("mobileNum") String mobile_num,
                                          @Field("status") String status);

    @FormUrlEncoded
    @POST("otpVerificationForgatePass.php")
    Call<DataResponse> verifyForgatePass(@Field("mobileNum") String mobile_num,
                                         @Field("otp") String otp,
                                         @Field("status") String status);


    @POST("getDelhiMarket.php")
    Call<DataResponse> getDelhiMarket();

    @FormUrlEncoded
    @POST("userRegistration.php")
    Call<DataResponse> userRegistration(@Field("name") String name,
                                        @Field("mobileNum") String mobile_num,
                                        @Field("password") String password,
                                        @Field("member_passcode") String member_passcode,
                                        @Field("email") String email,
                                        @Field("referid") String referid);


    @FormUrlEncoded
    @POST("getMessages.php")
    Call<DataResponse> getMessages(@Field("memberid") String memberId);


    @FormUrlEncoded
    @POST("sendMessage.php")
    Call<DataResponse> sendMessage(@Field("member_id") String memberId,@Field("message") String message);


    @FormUrlEncoded
    @POST("userLogin.php")
    Call<DataResponse> getLoginDetails(@Field("mobileNum") String mobile_num,
                                       @Field("password") String password);


    @FormUrlEncoded
    @POST("getMarketChartList.php")
    Call<DataResponse> getMarketChartList(@Field("market_id") String market_id);

    @FormUrlEncoded
    @POST("forgatePassword.php")
    Call<DataResponse> forgatePassword(@Field("mobileNum") String mobile_num,
                                       @Field("password") String password);

    @POST("getMarketDetails.php")
    Call<DataResponse> getMarketDetailsList();

    @Multipart
    @POST("UploadMessageImage.php")
    Call<DataResponse>  UploadMessageImage(@Part MultipartBody.Part file,
                                       @Part("member_id") RequestBody member_id);


    @POST("gameRate.php")
    Call<DataResponse> getGameRateList();

    @FormUrlEncoded
    @POST("updateMemberPaymentDetails.php")
    Call<DataResponse> updateBankDetails(@Field("member_id") String member_id,
                                         @Field("status") String status,
                                         @Field("ac_holder_name") String ac_holder_name,
                                         @Field("account_no") String account_no,
                                         @Field("ifsc_code") String ifsc_code,
                                         @Field("bank_name") String bankName,
                                         @Field("branch_name") String branch_name);

    @FormUrlEncoded
    @POST("updateMemberPaymentDetails.php")
    Call<DataResponse> updatePaytmDetails(@Field("member_id") String member_id,
                                          @Field("status") String status,
                                          @Field("mobileno") String paytmNo);

    @FormUrlEncoded
    @POST("updateMemberPaymentDetails.php")
    Call<DataResponse> updateGooglePayDetails(@Field("member_id") String member_id,
                                              @Field("status") String status,
                                              @Field("google_pay_no") String googlePayNo);

    @FormUrlEncoded
    @POST("updateMemberPaymentDetails.php")
    Call<DataResponse> updatePhonepeDetails(@Field("member_id") String member_id,
                                            @Field("status") String status,
                                            @Field("phone_pay_no") String phonepeNo);

    @FormUrlEncoded
    @POST("fetchMemberPaymentDetails.php")
    Call<DataResponse> getPaymentDetaislList(@Field("member_id") String memberId);


    @FormUrlEncoded
    @POST("getMemberDetail.php")
    Call<DataResponse> getMemberDetail(@Field("member_id") String memberId);

    @POST("membeProfileDetails.php")
    @FormUrlEncoded
    Call<DataResponse> getProfileDetails(@Field("member_id") String id);

    // Update member login status (Online/Offline) Form data
    @FormUrlEncoded
    @POST("UpdateMemberLoginStatus.php")
    Call<UpdateStatusResponse> setLoginStatus(@Field("member_id") String memberId, @Field("status") String status);
    @FormUrlEncoded
    @POST("withdrawalrequest.php")
    Call<DataResponse> withdrawPointRequest(@Field("member_id") String member_id,
                                            @Field("amount") String amount
    );

    @FormUrlEncoded
    @POST("moneytransfer.php")
    Call<DataResponse> moneyTransfer(@Field("member_id") String member_id,
                                     @Field("mobile") String mobile,
                                     @Field("amount") String amount);

    @FormUrlEncoded
    @POST("change_password.php")
    Call<DataResponse> changePassword(@Field("member_id") String member_id,
                                      @Field("member_password_old") String oldPassword,
                                      @Field("new_password") String newPassword);

    @POST("game.php")
    Call<DataResponse> getGameDetails();


    @FormUrlEncoded
    @POST("selectGame.php")
    Call<DataResponse> getTabGameList(
            @Field("market_id") String market_id,
            @Field("market_name") String market_name);


    @POST("setBet.php")
    @FormUrlEncoded
    Call<DataResponse> setBettingDetails(
            @Field("member_id") String member_id,
            @Field("market_id") String market_id,
            @Field("market_name") String market_name,
            @Field("game_name") String game_name,
            @Field("game_id") String game_id,
            @Field("choice_id") String choice_id,
            @Field("bet_num") String bet_num,
            @Field("bet_type") String type,
            @Field("bet_amount") String bet_amount
    );


    @POST("starLineBat.php")
    @FormUrlEncoded
    Call<DataResponse> setBettingStarLine(
            @Field("member_id") String member_id,
            @Field("game_name") String game_name,
            @Field("game_id") String game_id,
            @Field("choice_id") String choice_id,
            @Field("bet_num") String bet_num,
            @Field("bet_amount") String bet_amount,
            @Field("star_line_bat_time") String star_line_bat_time
    );



    @POST("bat_number_game.php")
    Call<DataResponse> getGameNumber();

    @POST("jantari_betting.php")
    @FormUrlEncoded
    Call<DataResponse> setJantariBettingDetails(@Field("jantari_bet_details") String jantari_bet_details);

    @POST("openGame.php")
    @FormUrlEncoded
    Call<DataResponse> setOpenGameDetails(
            @Field("openGame_bet_datails") String openGame_bet_details
    );

    @FormUrlEncoded
    @POST("transectionHistory.php")
    Call<DataResponse> getTransectionHistory(
            @Field("member_id") String member_id,
            @Field("date_from") String date_from,
            @Field("date_to") String date_to
    );


    @FormUrlEncoded
    @POST("getdelhiBidHistory.php")
    Call<DataResponse> getdelhiBidHistory(
            @Field("member_id") String member_id,
            @Field("date_from") String date_from,
            @Field("date_to") String date_to
    );

    @FormUrlEncoded
    @POST("GetWinningTransactionDetails.php")
    Call<DataResponse> GetWinningTransactionDetails(
            @Field("member_id") String member_id,
            @Field("date_from") String date_from,
            @Field("date_to") String date_to
    );

    @FormUrlEncoded
    @POST("getDelhiWinningHistory.php")
    Call<DataResponse> getDelhiWinningHistory(
            @Field("member_id") String member_id,
            @Field("date_from") String date_from,
            @Field("date_to") String date_to
    );


    @FormUrlEncoded
    @POST("GetWalletTransactionHistory.php")
    Call<DataResponse> GetTransactionHistory(
            @Field("member_id") String member_id
    );



    @POST("rouletteGameList.php")
    Call<DataResponse> getRouttetGameList();


    @FormUrlEncoded
    @POST("addMoney.php")
    Call<DataResponse> addMoneyInfo(
            @Field("member_id") String member_id,
            @Field("amount") String amount,
            @Field("transection_id") String transection_id,
            @Field("PaymentType") String PaymentType);

    @FormUrlEncoded
    @POST("transectionId.php")
    Call<DataResponse> getTransectionId(
            @Field("member_id") String member_id
    );

    @POST("rouletteBat.php")
    @FormUrlEncoded
    Call<DataResponse> setBatRoulette(
            @Field("member_id") String member_id,
            @Field("bat_number") String bat_number,
            @Field("bat_amount") String bat_amount,
            @Field("bat_open_time") String bat_open_time,
            @Field("bat_close_time") String bat_close_time,
            @Field("gameid") String gameid);


    @POST("sangamBat.php")
    @FormUrlEncoded
    Call<DataResponse> sangamBat(
            @Field("member_id") String member_id,
            @Field("market_id") String market_id,
            @Field("market_name") String market_name,
            @Field("game_name") String game_name,
            @Field("game_id") String game_id,
            @Field("choice_id") String choice_id,
            @Field("bat_number_sangam_one") String bat_number_sangam_one,
            @Field("bat_number_sangam_second") String bat_number_sangam_second,
            @Field("bet_type") String type,
            @Field("bat_amount") String bet_amount
    );

    @POST("starLineMarketList.php")
    @FormUrlEncoded
    Call<DataResponse> getStarLineMarket(@Field("Market_type") String Market_type);

    @POST("starLineTrasectionHistory.php")
    @FormUrlEncoded
    Call<DataResponse> getStarLineHistory(@Field("member_id") String memberId,
                                          @Field("Market_type") String Market_type,
                                          @Field("date_from") String date_from,
                                          @Field("date_to") String date_to
    );


    @POST("rouletteTrasectionHistory.php")
    @FormUrlEncoded
    Call<DataResponse> getRouletteHistory(@Field("member_id") String memberId);

    @POST("starLineRate.php")
    @FormUrlEncoded
    Call<DataResponse> getStarLineRate(@Field("Market_type") String Market_type);

    @POST("roulettewinnumber.php")
    Call<DataResponse> getWinningNumberRoulette();

    @POST("startLineChart.php")
    @FormUrlEncoded
    Call<DataResponse> getStarLineChart(@Field("Market_type") String Market_type);

    @POST("GetRoulettBet.php")
    Call<DataResponse> GetRoulettBet();

    @POST("offers.php")
    Call<DataResponse> getOffersTitle();


    @POST("admin_details.php")
    Call<DataResponse> getAdminDetails();



    @POST("getNotificationList.php")
    @FormUrlEncoded
    Call<DataResponse> getNotificationList(@Field("memberid") String memberid,@Field("lastid") String lastid);

    @POST("get_gameoffer_notification.php")
    @FormUrlEncoded
    Call<DataResponse> getGameOfferNotification(@Field("memberid") String memberid);

    // Mark a notification as read on the server
    @POST("update_notification_read_status.php")
    @FormUrlEncoded
    Call<DataResponse> markNotificationRead(@Field("member_id") String memberId,
                                            @Field("notification_id") String notificationId);


    @POST("getReferEarnDetail.php")
    @FormUrlEncoded
    Call<DataResponse> getReferEarnDetail(@Field("memberId") String memberId);



    @POST("passcode.php")
    @FormUrlEncoded
    Call<DataResponse> getPasscode(@Field("memberId") String memberId,@Field("passcode") String member_passcode);



    @POST("forgatePasscode.php")
    @FormUrlEncoded
    Call<DataResponse> forgatePasscode(@Field("member_id") String memberId,
                                       @Field("memberPassword") String memberPassword,
                                       @Field("member_passcode") String member_passcode
    );

    @POST("sendNotficationDetails.php")
    @FormUrlEncoded
    Call<DataResponse> sendNotificationDetails(
            @Field("member_id") String member_id,
            @Field("token") String token
    );


    @POST("startLineBid.php")
    @FormUrlEncoded
    Call<DataResponse> setStarLineBid(
            @Field("star_line_bid") String straLineBid
    );

}

