package com.kolkataffplayResultAp.Activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;
import com.kolkataffplayResultAp.AdapterClasses.NotificationListAdapter;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.NotificationListModel;
import com.kolkataffplayResultAp.Models.ProfileDetailsModal;
import com.kolkataffplayResultAp.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NotificationActivity extends AppCompatActivity implements View.OnClickListener {
    private static final int SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR = 0;
    public static HomePageActivity context;
    public static List<ProfileDetailsModal> list;
    public static String name = "", mobile = "", wallet_amt = "";
    public static TextView username, mobile_number, wallet_amount;
    static String memberId;
    public static TextView wallet_balanceToolbar;
    TextView toolbarTitle;
    static ProgressBar progressBar;
    private static AppBarConfiguration mAppBarConfiguration;
    RelativeLayout wallet;
    public static String upi_id = "";
    public static String adminName = "";
    public static String marchant_code = "";
    public  static String appUrl ="";
    public  static String appContent;
    static TextView walletAmountHeader;
    static TextView headerMemberMobileNumber;
    static TextView userNameHeader;
    static NavigationView navigationView;
    public static  String member_status= "";
    static DrawerLayout drawer;
    public  static boolean isHomeFragment = true;
    ImageView notification_icon;

    List<NotificationListModel> notificationListModels=new ArrayList<>();
    String lastid="0";
    String  remainingrows="0";
    Handler handler = new Handler();
    RecyclerView list_notification;
    //variable holding state of progressbar. It loads or not
    boolean isLoading = false;
    NotificationListAdapter notificationListAdapter;
    LinearLayoutManager layoutManager;
    RelativeLayout layout_default;
    
    // Retry mechanism variables
    private int retryCount = 0;
    private static final int MAX_RETRY_ATTEMPTS = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);
        init();
    }
    public void init()
    {
        finds();
        setToolbar();
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        setRecyclerview();
        addScrollerListener();
        getNotificationList();
    }

    public void finds()
    {
        list_notification=findViewById(R.id.list_notification);
        layout_default=findViewById(R.id.layout_default);
        progressBar=new ProgressBar(this);
    }

    public void setToolbar()
    {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        wallet = toolbar.findViewById(R.id.wallet);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(getString(R.string.notification));
        wallet.setVisibility(View.GONE);

    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    public void setRecyclerview()
    {
        notificationListAdapter=new NotificationListAdapter(this,this::onClick);
        layoutManager=new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false);
        list_notification.setLayoutManager(layoutManager);
        list_notification.setAdapter(notificationListAdapter);
    }
    private void addScrollerListener()
    {
        //attaches scrollListener with RecyclerView
        list_notification.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy)
            {
                super.onScrolled(recyclerView, dx, dy);
                
                // Only trigger if scrolling down and not already loading
                if (dy > 0 && !isLoading && notificationListModels.size() > 0) {
                    int lastVisiblePosition = layoutManager.findLastCompletelyVisibleItemPosition();
                    int totalItems = notificationListModels.size();
                    
                    // Trigger when user reaches the last item
                    if (lastVisiblePosition == totalItems - 1) {
                        try {
                            int remainingRows = Integer.parseInt(remainingrows);
                            if (remainingRows > 0) {
                                getNotificationList();
                            }
                        } catch (Exception e) {
                            // Ignore parsing errors
                        }
                    }
                }
            }
        });
    }


    public    void getNotificationList()
    {
        // Prevent multiple simultaneous calls
        if (isLoading) {
            return;
        }
        
        if(notificationListModels.size()<=0)
        {
            progressBar.showDialog();
        }
        
        isLoading = true;

        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getNotificationList(memberId,lastid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                try {
                    progressBar.hideDiaolg();
                }
                catch (Exception e)
                {}
                
                // Enhanced error handling for different HTTP status codes
                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        String status = response.body().getStatus();
                        if (status != null && status.equalsIgnoreCase("success"))
                        {
                            // Reset retry count on successful response
                            retryCount = 0;
                            
                            List<NotificationListModel> newItems = response.body().getNotificationListModels();
                            lastid = response.body().getLastId();
                            remainingrows = response.body().getTotalRemainingrows();

                            if (newItems != null && newItems.size() > 0) {
                                layout_default.setVisibility(View.GONE);
                                list_notification.setVisibility(View.VISIBLE);
                                loadMore(newItems);
                            } else {
                                // No items returned – show empty state
                                layout_default.setVisibility(View.VISIBLE);
                                list_notification.setVisibility(View.GONE);
                            }
                        }
                        else
                        {
                            // API returned failure status – show empty state when we have nothing
                            if(notificationListModels.size()<=0) {
                                layout_default.setVisibility(View.VISIBLE);
                                list_notification.setVisibility(View.GONE);
                            }
                            // Show specific error message
                            String errorMsg = response.body().getMessage();
                            if (errorMsg != null && !errorMsg.isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Error: " + errorMsg, Toast.LENGTH_LONG).show();
                            }
                        }
                    } else {
                        // Empty response body
                        if(notificationListModels.size()<=0) {
                            layout_default.setVisibility(View.VISIBLE);
                            list_notification.setVisibility(View.GONE);
                        }
                        Toast.makeText(getApplicationContext(), "Empty response from server", Toast.LENGTH_LONG).show();
                    }
                } else {
                    // HTTP error - handle different status codes
                    String errorMessage = "Server Error";
                    switch (response.code()) {
                        case 500:
                            errorMessage = "Server Internal Error (500) - Please try again later";
                            break;
                        case 404:
                            errorMessage = "API endpoint not found (404)";
                            break;
                        case 403:
                            errorMessage = "Access forbidden (403)";
                            break;
                        case 400:
                            errorMessage = "Bad request (400)";
                            break;
                        default:
                            errorMessage = "HTTP Error " + response.code();
                            break;
                    }
                    
                    if(notificationListModels.size()<=0) {
                        layout_default.setVisibility(View.VISIBLE);
                        list_notification.setVisibility(View.GONE);
                    }
                    Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                progressBar.hideDiaolg();
                
                // Retry mechanism for network failures
                if (retryCount < MAX_RETRY_ATTEMPTS) {
                    retryCount++;
                    Toast.makeText(getApplicationContext(), 
                        "Retrying... (" + retryCount + "/" + MAX_RETRY_ATTEMPTS + ")", 
                        Toast.LENGTH_SHORT).show();
                    
                    // Retry after 2 seconds
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            getNotificationList();
                        }
                    }, 2000);
                    return;
                }
                
                // Ensure a visible empty state on failure when there is no data
                if(notificationListModels.size()<=0) {
                    layout_default.setVisibility(View.VISIBLE);
                    list_notification.setVisibility(View.GONE);
                }
                
                // Show detailed error message
                String errorMessage = "Network Error: " + t.getMessage();
                if (t.getMessage() != null && t.getMessage().contains("timeout")) {
                    errorMessage = "Request timeout - Please check your internet connection";
                } else if (t.getMessage() != null && t.getMessage().contains("UnknownHostException")) {
                    errorMessage = "Cannot connect to server - Please check your internet connection";
                }
                
                Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_LONG).show();
            }
        });

    }

    private void loadMore(List<NotificationListModel> tempnotificationListModels)
    {
        handler.postDelayed(new Runnable()
        {
            @Override
            public void run()
            {
                //removes "load".
                if(notificationListModels.size()>0) {
                    notificationListModels.remove(notificationListModels.size() - 1);
                }
                for ( NotificationListModel objnotificationListModels :tempnotificationListModels )
                {
                    notificationListModels.add(objnotificationListModels);
                }
                notificationListAdapter.setData(notificationListModels);
                try {
                    if(Integer.parseInt(remainingrows)>0) {
                        notificationListModels.add(new NotificationListModel("load"));
                    }
                }
                catch (Exception e)
                {


                }
                isLoading = false;
                progressBar.hideDiaolg();
            }
        },2500);
    }


    @Override
    public void onClick(View v) {

    }

}
