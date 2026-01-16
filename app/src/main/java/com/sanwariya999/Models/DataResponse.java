package com.sanwariya999.Models;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class DataResponse
{
    @SerializedName("member_id") String memberId;

    @SerializedName("status") String status;

    @SerializedName("TotalRemainingrows") String TotalRemainingrows;

    @SerializedName("LastId") String LastId;

    @SerializedName("MemberStatus") String MemberStatus;

    @SerializedName("name") String name;

    @SerializedName("mobile") String mobile;

    @SerializedName("Message") String Message;

    @SerializedName("roulettwinningbat") String roulettwinningbat;

    @SerializedName("newbalance") String newWalletAmount;

    @SerializedName("transection_id")
    private String transection_id;

    @SerializedName("title")
    private String title;

    @SerializedName("DelhiRate")
    private String DelhiRate;

    @SerializedName("Alloffercode")
    private List<BannerModel> bannerModels;

    @SerializedName("MemberDetailList")
    private List<MemberDetailModel> memberDetailModels;


    @SerializedName("MessageList")
    private List<Message> messages;

    @SerializedName("sub_title")
    private String sub_title;

//    In This section provide list serializaion
    @SerializedName("marketList") private List<MarketListModel> marketList;
    @SerializedName("gameRateList") private List<GameRateModel> gameRateList;
    @SerializedName("member_payment_details") private List<PaymentDetailsModel> memberPaymentList;

    @SerializedName("profile_details")
    private List<ProfileDetailsModal> profileDetailsModals;
    @SerializedName("MarketChartList") private List<List<ChartDayListModel>> chartdaylistmodel;

    @SerializedName("tab_game_list")
    private List<TabGameList> tabGameLists;

    @SerializedName("gameList")
    private List<GameListModel> gameList;

    @SerializedName("game_number_list")
    private List<GameNumberModel> numberList;

    @SerializedName("TransectionHistoryList")
    private List<TransectionHistoryModel> transectionHistoryList;

    @SerializedName("routtetGameList")
    private List<RouttetGameModel> routtetGameModels;
    @SerializedName("starLineMarketList")

    private List<StarLineMarketModel> starLineMarketList;

    @SerializedName("starLineTransectionHistory")
    private List<StarLineTrasactionHistoryModel> starLineMarketModels;

    @SerializedName("rouletteTransectionHistory")
    private List<RouletteTransactionHistoryModel> rouletteTransactionHistoryModels;

    @SerializedName("starLineRateList")
    private List<StarLineRateModel> starLineRateModels;

    @SerializedName("DelhiChartList") private List<DelhiChartMainDayListModel> delhichartlistmodel;


    @SerializedName("star_line_winning_date")
    private List<StarLineChartModel> starLineChartModels;

    @SerializedName("winningNumber")
    private List<WinningNumberModelRoulette> RouletteWinningNumber;

    @SerializedName("padding_ac_txt") String panddingUserText;


    @SerializedName("singledigitlist")
    private List<GameNumberModel> singledigitlist;
    @SerializedName("doubledigitlist")
    private List<GameNumberModel> doubledigitlist;
    @SerializedName("singlepanalist")
    private List<GameNumberModel> singlepanalist;
    @SerializedName("doublepanalist")
    private List<GameNumberModel> doublepanalist;
    @SerializedName("triplepanalist")
    private List<GameNumberModel> triplepanalist;



    @SerializedName("admin Details")
    private List<AdminDetaisModel> adminDetaisModels;

    @SerializedName("ReferDetailList")
    private List<ReferDetailModel> referDetailModels;

    @SerializedName("Notificationlist")
    private List<NotificationListModel> notificationListModels;

    @SerializedName("data")
    private List<GameOfferNotificationModel> gameOfferNotifications;
    
    // Server-provided new/unread notification count (per user)
    @SerializedName("NewNotificationCount")
    private Integer newNotificationCount;
    
    // For UpdateMemberLoginStatus API response
    @SerializedName("success")
    private boolean success;
    
    @SerializedName("message")
    private String message;

    public String getMemberId() { return memberId; }

    public String getStatus() {
        return status;
    }

    public String getName() { return name; }

    public String getMobile() { return mobile; }

    public String getNewWalletAmount() {
        return newWalletAmount;
    }

    public String getTransection_id() {
        return transection_id;
    }

    public List<MarketListModel> getMarketList() {
        return marketList;
    }

    public List<GameRateModel> getGameRateList() { return gameRateList; }

    public List<PaymentDetailsModel> getMemberPaymentList() { return memberPaymentList; }

    public List<ProfileDetailsModal> getProfileDetailsModals() {
        return profileDetailsModals;
    }

    public List<TabGameList> getTabGameLists() {
        return tabGameLists;
    }

    public List<GameListModel> getGameList() {
        return gameList;
    }

    public List<GameNumberModel> getNumberList() {
        return numberList;
    }

    public List<TransectionHistoryModel> getTransectionHistoryList() {
        return transectionHistoryList;
    }

    public List<RouttetGameModel> getRouttetGameList() {
        return routtetGameModels;
    }

    public List<StarLineMarketModel> getStarLineMarketList() {
        return starLineMarketList;
    }

    public List<List<ChartDayListModel>> getChartdaylistmodel() {
        return chartdaylistmodel;
    }

    public List<StarLineTrasactionHistoryModel> getStarLineMarketModels() {
        return starLineMarketModels;
    }

    public List<RouletteTransactionHistoryModel> getRouletteTransactionHistoryModels() {
        return rouletteTransactionHistoryModels;
    }

    public List<StarLineRateModel> getStarLineRateModels() {
        return starLineRateModels;
    }

    public List<WinningNumberModelRoulette> getRouletteWinningNumber() {
        return RouletteWinningNumber;
    }

    public List<StarLineChartModel> getStarLineChartModels() {
        return starLineChartModels;
    }

    public List<AdminDetaisModel> getAdminDetaisModels() {
        return adminDetaisModels;
    }


    public String getTitle() {
        return title;
    }

    public String getSub_title() {
        return sub_title;
    }

    public List<RouttetGameModel> getRouttetGameModels() {
        return routtetGameModels;
    }

    public String getPanddingUserText() {
        return panddingUserText;
    }

    public String getMessage() {
        return Message;
    }

    public String getRoulettwinningbat() {
        return roulettwinningbat;
    }

    public String getMemberStatus() {
        return MemberStatus;
    }

    public List<NotificationListModel> getNotificationListModels() {
        return notificationListModels;
    }

    public List<GameOfferNotificationModel> getGameOfferNotifications() {
        return gameOfferNotifications;
    }

    public Integer getNewNotificationCount() {
        return newNotificationCount;
    }

    public String getLastId() {
        return LastId;
    }

    public String getTotalRemainingrows() {
        return TotalRemainingrows;
    }

    public List<ReferDetailModel> getReferDetailModels() {
        return referDetailModels;
    }

    public String getDelhiRate() {
        return DelhiRate;
    }


    public List<GameNumberModel> getDoubledigitlist() {
        return doubledigitlist;
    }

    public List<GameNumberModel> getDoublepanalist() {
        return doublepanalist;
    }

    public List<GameNumberModel> getSingledigitlist() {
        return singledigitlist;
    }

    public List<GameNumberModel> getSinglepanalist() {
        return singlepanalist;
    }

    public List<GameNumberModel> getTriplepanalist() {
        return triplepanalist;
    }

    public List<BannerModel> getBannerModels() {
        return bannerModels;
    }

    public List<com.sanwariya999.Models.Message> getMessages() {
        return messages;
    }

    public List<MemberDetailModel> getMemberDetailModels() {
        return memberDetailModels;
    }

    public List<DelhiChartMainDayListModel> getDelhichartlistmodel() {
        return delhichartlistmodel;
    }
    
    public boolean isSuccess() {
        return success;
    }
    
    public String getApiMessage() {
        return message;
    }
}

