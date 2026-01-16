package com.sanwariya999.Activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;
import com.sanwariya999.AdapterClasses.NotificationListAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.GameOfferNotificationModel;
import com.sanwariya999.Models.NotificationListModel;
import com.sanwariya999.Models.ProfileDetailsModal;
import com.sanwariya999.R;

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
		// Do not reset unread counter on screen open; only update on actual read actions
    }
    public void init()
    {
        finds();
        setToolbar();
        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        setRecyclerview();
        addScrollerListener();
        
        // Pre-load game offer notifications immediately without delay
        getGameOfferNotificationList();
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
                                getGameOfferNotificationList();
                            }
                        } catch (Exception e) {
                            // Ignore parsing errors
                        }
                    }
                }
            }
        });
    }


    public    void getGameOfferNotificationList()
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
        Call<DataResponse> call = apiConfig.getGameOfferNotification(memberId);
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
                            
                            List<GameOfferNotificationModel> newItems = response.body().getGameOfferNotifications();
                            
                            if (newItems != null && newItems.size() > 0) {
                                layout_default.setVisibility(View.GONE);
                                list_notification.setVisibility(View.VISIBLE);
                                loadGameOfferNotifications(newItems);
                            } else {
                                // No items returned ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Å“ show empty state
                                layout_default.setVisibility(View.VISIBLE);
                                list_notification.setVisibility(View.GONE);
                            }
                        }
                        else
                        {
                            // API returned failure status ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Å“ show empty state when we have nothing
                            if(notificationListModels.size()<=0) {
                                layout_default.setVisibility(View.VISIBLE);
                                list_notification.setVisibility(View.GONE);
                            }
                        }
                    } else {
                        // Empty response body
                        if(notificationListModels.size()<=0) {
                            layout_default.setVisibility(View.VISIBLE);
                            list_notification.setVisibility(View.GONE);
                        }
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
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                progressBar.hideDiaolg();
                
                // Retry mechanism for network failures
                if (retryCount < MAX_RETRY_ATTEMPTS) {
                    retryCount++;
                    
                    // Retry after 1 second (faster retry)
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            getGameOfferNotificationList();
                        }
                    }, 1000);
                    return;
                }
                
                // Ensure a visible empty state on failure when there is no data
                if(notificationListModels.size()<=0) {
                    layout_default.setVisibility(View.VISIBLE);
                    list_notification.setVisibility(View.GONE);
                }
                
            }
        });

    }

    private void loadGameOfferNotifications(List<GameOfferNotificationModel> gameOfferNotifications)
    {
        // Clear existing notifications
        notificationListModels.clear();
        
        // Convert GameOfferNotificationModel to NotificationListModel for display
        int maxId = 0;
		for (GameOfferNotificationModel gameOffer : gameOfferNotifications) {
            NotificationListModel notification = new NotificationListModel(gameOffer.getTitle());
            notification.setNotificationid(gameOffer.getId());
            notification.setTitle(safe(gameOffer.getTitle()));
            // Clean HTML from message
            String body = android.text.Html.fromHtml(safe(gameOffer.getMessage()), android.text.Html.FROM_HTML_MODE_LEGACY).toString().trim();
            notification.setCotent(body);
            notification.setCreated_time(safe(gameOffer.getCreated_at()));
			// Per-user read flag; missing/null means UNREAD as per NotificationReadStatus logic
			String readFlag = safe(gameOffer.getIs_read());
			if (readFlag.length() == 0) {
				readFlag = "0"; // treat no entry as unread
			}
			notification.setSeen_status(readFlag);
            notificationListModels.add(notification);
            try {
                int idVal = Integer.parseInt(safe(gameOffer.getId()));
                if (idVal > maxId) maxId = idVal;
            } catch (Exception ignored) {}
        }
        
		// Sort strictly by created_time DESC (latest first)
		try {
			java.util.Collections.sort(notificationListModels, new java.util.Comparator<NotificationListModel>() {
				@Override
				public int compare(NotificationListModel a, NotificationListModel b) {
					long ta = parseTime(a.getCreated_time());
					long tb = parseTime(b.getCreated_time());
					return Long.compare(tb, ta); // desc
				}
				private long parseTime(String s) {
					try {
						if (s == null) return 0L;
						java.text.SimpleDateFormat f = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.US);
						java.util.Date d = f.parse(s.trim());
						return d != null ? d.getTime() : 0L;
					} catch (Exception e) { return 0L; }
				}
			});
		} catch (Exception ignored) {}
		notificationListAdapter.setData(notificationListModels);
        isLoading = false;
        progressBar.hideDiaolg();

		// Recalculate unread count based on per-item read status and update badge
		try {
			int unread = 0;
			for (NotificationListModel model : notificationListModels) {
				String seen = model.getSeen_status();
				boolean isRead = "1".equalsIgnoreCase(seen) || "read".equalsIgnoreCase(seen);
				if (!isRead) unread++;
			}
			android.content.SharedPreferences prefs = getSharedPreferences("Notifications", MODE_PRIVATE);
			prefs.edit().putInt("unread_count", unread).apply();
			androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(this)
				.sendBroadcast(new android.content.Intent("com.sanwariya999.NEW_NOTIFICATION"));
		} catch (Exception ignored) {}
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    private void loadMore(List<NotificationListModel> tempnotificationListModels)
    {
        // Remove artificial delay - load immediately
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
            // Ignore parsing errors
        }
        isLoading = false;
        progressBar.hideDiaolg();
    }


    @Override
    public void onClick(View v) {
        // Mark single item as read when user taps an item
        try {
            int position = list_notification.getChildAdapterPosition(v);
            if (position != RecyclerView.NO_POSITION && position < notificationListModels.size()) {
                NotificationListModel item = notificationListModels.get(position);
                // Mark read visually and persist to memory
                item.setSeen_status("read");
                notificationListAdapter.notifyItemChanged(position);
                // Persist last seen id so badge doesn't reappear on next app launch
                try {
                    int idVal = Integer.parseInt(item.getNotificationid());
                    android.content.SharedPreferences prefs = getSharedPreferences("Notifications", MODE_PRIVATE);
                    int lastSeen = prefs.getInt("last_seen_id", 0);
                    if (idVal > lastSeen) {
                        prefs.edit().putInt("last_seen_id", idVal).apply();
                    }
                    // Decrease unread_count if > 0
                    int unread = prefs.getInt("unread_count", 0);
                    if (unread > 0) prefs.edit().putInt("unread_count", unread - 1).apply();
                    androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(this)
                        .sendBroadcast(new android.content.Intent("com.sanwariya999.NEW_NOTIFICATION"));
                } catch (Exception ignored) {}

				// Call API to mark as read on server for persistence across restarts
				try {
					if (memberId == null || memberId.trim().isEmpty()) {
						android.util.Log.e("NotificationRead", "memberId is empty; skipping markNotificationRead");
						return;
					}
					String notifId = item.getNotificationid();
					android.util.Log.d("NotificationRead", "Mark read API â†’ member_id=" + memberId + ", notification_id=" + notifId);
					com.sanwariya999.Connection.ApiConfig api = com.sanwariya999.Connection.AppConfig.getRetrofit().create(com.sanwariya999.Connection.ApiConfig.class);
					api.markNotificationRead(memberId, notifId).enqueue(new retrofit2.Callback<com.sanwariya999.Models.DataResponse>(){
						@Override public void onResponse(retrofit2.Call<com.sanwariya999.Models.DataResponse> call, retrofit2.Response<com.sanwariya999.Models.DataResponse> response) {
							int code = response.code();
							String bodyMsg = null;
							boolean ok = false;
							try {
								ok = response.isSuccessful() && response.body() != null && ("success".equalsIgnoreCase(response.body().getStatus()) || response.body().isSuccess());
								bodyMsg = response.body() != null ? (response.body().getMessage() != null ? response.body().getMessage() : response.body().getApiMessage()) : null;
							} catch (Exception ignored) {}
							android.util.Log.d("NotificationRead", "API response code=" + code + ", success=" + ok + ", message=" + bodyMsg);
						}
						@Override public void onFailure(retrofit2.Call<com.sanwariya999.Models.DataResponse> call, Throwable t) {
							android.util.Log.e("NotificationRead", "API failure: " + t.getMessage(), t);
						}
					});
				} catch (Exception e) {
					android.util.Log.e("NotificationRead", "Exception calling markNotificationRead: " + e.getMessage());
				}
            }
        } catch (Exception ignored) {}
    }

}


