package com.sanwariya999.Mvvm;

import android.content.Context;
import android.content.SharedPreferences;
import android.widget.Toast;

import androidx.lifecycle.MutableLiveData;

import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.BannerModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.GameNumberModel;
import com.sanwariya999.Models.MarketListModel;
import com.sanwariya999.Models.MemberDetailModel;
import com.sanwariya999.Models.Message;
import com.sanwariya999.Models.PaymentDetailsModel;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.Models.ReferDetailModel;
import com.sanwariya999.Models.StarLineMarketModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;


public class FetchDataRepository {



    public static MutableLiveData<List<ProfileDetailsModal>> profiledetailmodel;
    public static MutableLiveData<List<PaymentDetailsModel>> paymentdetailmodel;
    public static MutableLiveData<List<ReferDetailModel>> referdetailmodel;
    public static MutableLiveData<List<AdminDetaisModel>> admindetailmodel;
    public static MutableLiveData<List<GameNumberModel>> singledigitmodel;
    public static MutableLiveData<List<GameNumberModel>> doubledigitmodel;
    public static MutableLiveData<List<GameNumberModel>> singlepanamdoel;
    public static MutableLiveData<List<GameNumberModel>> doublepanamodel;
    public static MutableLiveData<List<GameNumberModel>> triplepanamodel;
    public static MutableLiveData<List<MarketListModel>> marketlistmodel;
    public static MutableLiveData<List<BannerModel>> bannermodel;
    public static MutableLiveData<List<MarketListModel>> delhimarketlistmodel;
    public static MutableLiveData<List<MemberDetailModel>> memberdetailmodel;
    public static MutableLiveData<List<Message>> message;
    public static MutableLiveData<List<StarLineMarketModel>> starlinemarketlist;
    public static MutableLiveData<String> delhirate;
    public static MutableLiveData<String> walletbalance;
    //    public static MutableLiveData<List<OrderDetailModel>> ratingdetails;
//    public static MutableLiveData<List<ReasonListModel>> reasonlistmodel;
    public static MutableLiveData<String> centerstatus;
    public static MutableLiveData<String> Latitude;
    public static MutableLiveData<String> whatspno;
    public  static Context context;
    public  static String customerid;

    public FetchDataRepository(Context context)
    {
        this.context=context;

        SharedPreferences sharedPreferences = context.getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        customerid = sharedPreferences.getString("CustomerId", "");

        if(profiledetailmodel==null)
        {
            profiledetailmodel=new MutableLiveData<>();
        }
        if(paymentdetailmodel==null)
        {
            paymentdetailmodel=new MutableLiveData<>();
        }
        if(whatspno==null)
        {
            whatspno=new MutableLiveData<>();
        }
        if(referdetailmodel==null)
        {
            referdetailmodel=new MutableLiveData<>();
        }
        if(admindetailmodel==null)
        {
            admindetailmodel=new MutableLiveData<>();
            FetchDataRepository.getAdminDetailsall();
        }
        if ( singledigitmodel== null){
            singledigitmodel = new MutableLiveData<>();
            FetchDataRepository.singleDigite();
        }
        if (doubledigitmodel == null){
            doubledigitmodel = new MutableLiveData<>();
        }
        if (singlepanamdoel == null){
            singlepanamdoel = new MutableLiveData<>();
        }
        if (doublepanamodel == null){
            doublepanamodel = new MutableLiveData<>();
        }
        if (triplepanamodel == null){
            triplepanamodel = new MutableLiveData<>();
        }
        if (marketlistmodel == null){
            marketlistmodel = new MutableLiveData<>();
            FetchDataRepository.marketListModel();
        }
        if (bannermodel == null){
            bannermodel = new MutableLiveData<>();
            FetchDataRepository.getsliderimages();
        }
        if (memberdetailmodel == null){
            memberdetailmodel = new MutableLiveData<>();
        }
        if (message == null){
            message = new MutableLiveData<>();
        }
        if (delhimarketlistmodel == null){
            delhimarketlistmodel = new MutableLiveData<>();
        }
        if (starlinemarketlist == null){
            starlinemarketlist = new MutableLiveData<>();
        }
        if (delhirate == null){
            delhirate = new MutableLiveData<>();
        }

        if (walletbalance == null){
            walletbalance = new MutableLiveData<>();
        }

    }

    public static void profileDetails()
    {
        ApiConfig getResponse = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = getResponse.getProfileDetails(customerid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success"))
                    {
                        profiledetailmodel.setValue(response.body().getProfileDetailsModals());
                    } else {
                        // Handle non-success status (e.g., banned/inactive member)
                        android.util.Log.w("FetchDataRepository", "âš ï¸ Profile details API returned non-success status: " + status);
                        if (context != null) {
                            Toast.makeText(context, "Account status issue. Please contact support.", Toast.LENGTH_SHORT).show();
                        }
                    }
                } else {
                    // Handle unsuccessful response
                    android.util.Log.e("FetchDataRepository", "âŒ Profile details API failed: " + (response.isSuccessful() ? "Response body null" : response.code()));
                    if (context != null) {
                        Toast.makeText(context, "Unable to fetch account details. Please try again.", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                android.util.Log.e("FetchDataRepository", "âŒ Network error fetching profile details: " + t.getMessage());
                if (context != null) {
                    Toast.makeText(context, "Network error. Please check your connection.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public static void fetchSavePaymentList()
    {
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getPaymentDetaislList(customerid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful() && response.body() != null) {

                    if (response.body().getStatus() != null && response.body().getStatus().equalsIgnoreCase("success")) {
                        paymentdetailmodel.setValue(response.body().getMemberPaymentList());;

                    } else {
                        // Don't show error for payment details as it's not critical for dashboard
                        // Toast.makeText(context, "List Can't Fetch", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(context, "Network Connection Failure", Toast.LENGTH_SHORT).show();
            }
        });
    }


    public   static void getAdminDetailsall()
    {
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getAdminDetails();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {

                        admindetailmodel.setValue(response.body().getAdminDetaisModels());

                    } else {
                        admindetailmodel.setValue(response.body().getAdminDetaisModels());
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
            }
        });

    }


    public static void getAdminDetails()
    {
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getAdminDetails();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {

                        if (response.body().getStatus().equalsIgnoreCase("success")) {
                            admindetailmodel.setValue(response.body().getAdminDetaisModels());;

                        } else {
                            admindetailmodel.setValue(response.body().getAdminDetaisModels());;
                        }
                    } else {
                        admindetailmodel.setValue(response.body().getAdminDetaisModels());;
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
            }
        });
    }









    public   static void getReferEarnDetail()
    {
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getReferEarnDetail(customerid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {

                        referdetailmodel.setValue(response.body().getReferDetailModels());

                    } else {
                        referdetailmodel.setValue(response.body().getReferDetailModels());
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
            }
        });

    }
    public static void singleDigite() {
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getGameNumber();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success"))
                    {
                        singledigitmodel.setValue(response.body().getSingledigitlist());
                        doubledigitmodel.setValue(response.body().getDoubledigitlist());
                        singlepanamdoel.setValue(response.body().getSinglepanalist());
                        doublepanamodel.setValue(response.body().getDoublepanalist());
                        triplepanamodel.setValue(response.body().getTriplepanalist());
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {

            }
        });
    }
    public static void marketListModel()
    {
        // Add debugging
        System.out.println("Ã°Å¸â€Â FetchDataRepository.marketListModel() called");

        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getMarketDetailsList();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                System.out.println("Ã°Å¸â€Â Market API Response: " + response.isSuccessful());
                if (response.isSuccessful()) {
                    String status = response.body().getStatus();
                    System.out.println("Ã°Å¸â€Â Market API Status: " + status);
                    if (status.equalsIgnoreCase("success")) {
                        System.out.println("Ã°Å¸â€Â Market List Size: " + response.body().getMarketList().size());
                        marketlistmodel.setValue(response.body().getMarketList());
                    } else {
                        System.out.println("Ã¢ÂÅ’ Market API Error: " + response.body().getMessage());
                        Toast.makeText(context, "No Any Market", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    System.out.println("Ã¢ÂÅ’ Market API Failed: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                System.out.println("Ã¢ÂÅ’ Market API Network Error: " + t.getMessage());
                Toast.makeText(context, "Network Connection Failure", Toast.LENGTH_SHORT).show();
            }
        });

    }

    public static   void getsliderimages()
    {
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.offerTable();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()){
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")){
                        bannermodel.setValue(response.body().getBannerModels());
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(context, "Network Connection Error", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public static void getMemberDetail()
    {
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getMemberDetail(customerid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()){
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success"))
                    {
                        memberdetailmodel.setValue(response.body().getMemberDetailModels());
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(context, "Network Connection Error", Toast.LENGTH_SHORT).show();
            }
        });
    }
    public static void getMessages(Context context)
    {
        SharedPreferences sharedPreferences = context.getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        customerid = sharedPreferences.getString("CustomerId", "");

        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getMessages(customerid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()){
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success"))
                    {
                        message.setValue(response.body().getMessages());
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(context, "Network Connection Error", Toast.LENGTH_SHORT).show();
            }
        });
    }
    public static void getStarLineMarket(String strmarkettype) {

        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getStarLineMarket(strmarkettype);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    String  status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        starlinemarketlist.setValue(response.body().getStarLineMarketList());
                    } else {
                    }
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {

            }
        });
    }

    public static void getDelhiMarket()
    {

        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getDelhiMarket();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success"))
                    {
                        delhimarketlistmodel.setValue(response.body().getMarketList());
                        delhirate.setValue(response.body().getDelhiRate());
                    }
                }

            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
//                Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();

            }
        });

    }

}

