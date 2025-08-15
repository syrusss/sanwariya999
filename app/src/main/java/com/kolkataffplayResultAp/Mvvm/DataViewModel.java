package com.kolkataffplayResultAp.Mvvm;

import android.app.Application;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.kolkataffplayResultAp.Models.AdminDetaisModel;
import com.kolkataffplayResultAp.Models.BannerModel;
import com.kolkataffplayResultAp.Models.GameNumberModel;
import com.kolkataffplayResultAp.Models.MarketListModel;
import com.kolkataffplayResultAp.Models.MemberDetailModel;
import com.kolkataffplayResultAp.Models.Message;
import com.kolkataffplayResultAp.Models.PaymentDetailsModel;
import com.kolkataffplayResultAp.Models.ProfileDetailsModal;
import com.kolkataffplayResultAp.Models.ReferDetailModel;
import com.kolkataffplayResultAp.Models.StarLineMarketModel;

import java.util.List;


public class DataViewModel extends AndroidViewModel {
    FetchDataRepository fetchDataRepository;
    public DataViewModel(@NonNull Application application) {
        super(application);
        fetchDataRepository = new FetchDataRepository(application);
    }

    public LiveData<List<ProfileDetailsModal>> profileDetails()
    {
        FetchDataRepository.profileDetails();
        return FetchDataRepository.profiledetailmodel;
    }
    public LiveData<List<StarLineMarketModel>> getstarlinemarketlist(String strmarkettype)
    {
        FetchDataRepository.getStarLineMarket(strmarkettype);
        return FetchDataRepository.starlinemarketlist;
    }
    public LiveData<String> getdelhirate()
    {
        return FetchDataRepository.delhirate;
    }
    public LiveData<List<MarketListModel>> getMarketlistmodel()
    {
        FetchDataRepository.marketListModel();
        return FetchDataRepository.marketlistmodel;
    }
    public LiveData<List<MarketListModel>> getdelhimarket()
    {
        FetchDataRepository.getDelhiMarket();
        return FetchDataRepository.delhimarketlistmodel;
    }

    public LiveData<List<Message>> getMessages(Context context)
    {
        FetchDataRepository.getMessages(context);
        return FetchDataRepository.message;
    }

    public LiveData<List<BannerModel>> getsliderimages()
    {
        return FetchDataRepository.bannermodel;
    }
    public LiveData<List<MemberDetailModel>> getMemberDetail()
    {
        return FetchDataRepository.memberdetailmodel;
    }

    public LiveData<String> getAdminDetailswhatsp()
    {
        FetchDataRepository.getAdminDetails();
        return FetchDataRepository.whatspno;
    }

    public LiveData<List<AdminDetaisModel>> getAdminDetailsall()
    {
        return FetchDataRepository.admindetailmodel;
    }
    public LiveData<List<GameNumberModel>> gettriplepanamodel()
    {
        FetchDataRepository.singleDigite();
        return FetchDataRepository.triplepanamodel;
    }
    public LiveData<List<ReferDetailModel>> getReferEarnDetail()
    {
        FetchDataRepository.getReferEarnDetail();
        return FetchDataRepository.referdetailmodel;
    }

    public LiveData<List<PaymentDetailsModel>> fetchSavePaymentList()
    {
        FetchDataRepository.fetchSavePaymentList();
        return FetchDataRepository.paymentdetailmodel;
    }
    public LiveData<List<GameNumberModel>> getdoubledigit()
    {
        FetchDataRepository.singleDigite();
        return FetchDataRepository.doubledigitmodel;
    }
    public LiveData<List<GameNumberModel>> getdoublepanamodel()
    {
        FetchDataRepository.singleDigite();
        return FetchDataRepository.doublepanamodel;
    }
    public LiveData<List<GameNumberModel>> getsinglepana()
    {
        FetchDataRepository.singleDigite();
        return FetchDataRepository.singlepanamdoel;
    }
    public LiveData<List<GameNumberModel>> getsingledigit()
    {
        FetchDataRepository.singleDigite();
        return FetchDataRepository.singledigitmodel;
    }

    public LiveData<List<AdminDetaisModel>> fetchadmindetailmodel()
    {
        FetchDataRepository.getAdminDetailsall();
        return FetchDataRepository.admindetailmodel;
    }
    public LiveData<String> getwalletbalance()
    {
        return FetchDataRepository.walletbalance;
    }
}
