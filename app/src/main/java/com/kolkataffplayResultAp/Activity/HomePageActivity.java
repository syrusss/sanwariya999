package com.kolkataffplayResultAp.Activity;


import android.Manifest;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.kolkataffplayResultAp.Base.BaseActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.kolkataffplayResultAp.Models.AdminDetaisModel;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.Dialogs.LanguageSelectionDialog;
import com.kolkataffplayResultAp.Utils.LanguageManager;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.InstallStatus;
import com.google.android.play.core.install.model.UpdateAvailability;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.ProfileDetailsModal;
import com.kolkataffplayResultAp.Mvvm.FetchDataRepository;
import com.kolkataffplayResultAp.NavigationPackage.HomeFragment;
import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.Utils.TranslationManager;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class HomePageActivity extends BaseActivity implements View.OnClickListener
{

    private static final int SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR = 0;
    public static HomePageActivity context;
    public static List<ProfileDetailsModal> list;
    public static String name = "", mobile = "", wallet_amt = "";
    public static TextView username, mobile_number, wallet_amount;
    static String memberId;
    public static TextView wallet_balanceToolbar;
    TextView toolbarTitle,titleMarquee,txtWalletBalance;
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

    String referid;
    String referstatus;
    private LanguageManager languageManager;
    ImageView notification_icon,chat_icon;
    String token;
    private AppUpdateManager mAppUpdateManager;
    private static final int RC_APP_UPDATE = 100;
    public  static DataViewModel mainViewModel;
    public static List<AdminDetaisModel> adminDetaisModels = new ArrayList<>();
    public static Dialog dialog;
    public  static String transferstatus="";
    public static String str_weldesc="",str_weltitle="";
    public static RelativeLayout layoutWallettt;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_page);
        
        // Initialize language manager and apply current language
        languageManager = LanguageManager.getInstance(this);
        String currentLanguage = languageManager.getCurrentLanguage();
        languageManager.updateLanguage(this, currentLanguage);
        
        if (android.os.Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP)
        {
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR); //For setting material color into black of the navigation bar
        }

        getWindow().getDecorView().setSystemUiVisibility(SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);

        SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        progressBar = new ProgressBar(this);
        // Disable Play Core path if Play Store is not used; use custom checker instead
        // checkForUpdate();
        try {
            new com.kolkataffplayResultAp.Utils.UpdateChecker(this).checkAndPrompt();
        } catch (Exception ignored) {}


        generateToken();
        requestNotificationPermission();
        context = this;

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        drawer = findViewById(R.id.drawer_layout);
         navigationView = findViewById(R.id.nav_view);
        navigationView.setItemIconTintList(null);
        titleMarquee=findViewById(R.id.titleMarquee);
        notification_icon = findViewById(R.id.notification_icon);
        notification_icon.setOnClickListener(this);


        wallet_balanceToolbar = findViewById(R.id.wallet_balanceToolbar);
        wallet_balanceToolbar.setOnClickListener(this);
        layoutWallettt= findViewById(R.id.layoutWallettt);

        titleMarquee.setSelected(true);
        titleMarquee.setEllipsize(TextUtils.TruncateAt.MARQUEE);
//        FetchDataRepository.getStarLineMarket();
        FetchDataRepository.getDelhiMarket();
        FetchDataRepository.getMessages(this);
        mutablelivedata();

        // Set footer version text dynamically
        try {
            TextView footerVersion = findViewById(R.id.navFooterVersion);
            if (footerVersion != null) {
                String versionName = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
                int versionCode = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
                footerVersion.setText("Version " + versionName + " (" + versionCode + ")");
                footerVersion.bringToFront();
            }
        } catch (Exception ignored) { }

    }

    private void generateToken()
    {
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(new OnCompleteListener<String>() {
                    @Override
                    public void onComplete(@NonNull Task<String> task) {
                        if (!task.isSuccessful()) {
                            Log.w("FCM", "Fetching FCM registration token failed", task.getException());
                            return;
                        }
                        
                        // Get new FCM registration token
                        token = task.getResult();
                        Log.d("FCM", "FCM Registration Token: " + token);
                        insertToken();
                    }
                });
    }

    private void insertToken()
    {
        Log.d("FCM", "Sending token to server: " + token);
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call =  apiConfig.sendNotificationDetails(memberId,token);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response)
            {
                if (response.isSuccessful())
                {
                    String status = response.body().getStatus();
                    String msg = response.body().getMessage();
                    Log.d("FCM", "Token sent to server - Status: " + status + ", Message: " + msg);
                    if (status.equalsIgnoreCase("success"))
                    {
                        Log.d("FCM", "Token successfully saved to server");
                    }
                    else
                    {
                        Log.e("FCM", "Token save failed: " + msg);
                    }
                }
                else
                {
                    Log.e("FCM", "Token send failed - HTTP " + response.code());
                }
            }
            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Log.e("FCM", "Token send network failure", t);
                Toast.makeText(HomePageActivity.this, getString(R.string.toast_network_failure), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) 
                != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, 
                    new String[]{Manifest.permission.POST_NOTIFICATIONS}, 
                    1001);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1001) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Notification permission granted silently
            } else {
                // Notification permission denied silently
            }
        }
    }

    public static void showDialog()
    {
        dialog = new Dialog(context);
        dialog.setContentView(R.layout.offer_information);
//        dialog.getWindow().setLayout(1000, 1000);
//        dialog.setCancelable(false);
        dialog.show();
        TextView txt_Desc = dialog.findViewById(R.id.txt_Desc);
        TextView txt_weltitle = dialog.findViewById(R.id.txt_weltitle);

        txt_Desc.setText(Html.fromHtml(str_weldesc));
        txt_weltitle.setText(Html.fromHtml(str_weltitle));
//        TextView txtv = dialog.findViewById(R.id.txt_divolument);
//        txtarea.setText("Area:"+String.valueOf(area));
//        Double truncatedDouble = BigDecimal.valueOf(volume)
//                .setScale(3, RoundingMode.HALF_UP)
//                .doubleValue();
//
//        txtv.setText("Volume:"+String.valueOf(truncatedDouble));
        ImageView btn_close=dialog.findViewById(R.id.btn_close);
        btn_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();

            }
        });
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setGravity(Gravity.CENTER);
    }

    public static void setApprovedmembernavigation()
    {
        navigationView.getMenu().clear();
        navigationView.inflateMenu(R.menu.activity_main_drawer);
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_manageBank, R.id.nav_managePayment, R.id.nav_addFunds,R.id.nav_wallet_history,
                R.id.nav_transferFunds, R.id.nav_withdrawFunds,
                R.id.nav_changePassword, R.id.nav_bidHistory, R.id.nav_gameRate, R.id.nav_howToPlay,
                R.id.nav_RateApp, R.id.nav_logout,R.id.nav_winning_history,R.id.nav_Refer)
                .setDrawerLayout(drawer)
                .build();
        NavController navController = Navigation.findNavController(context, R.id.nav_host_fragment);
        NavigationUI.setupActionBarWithNavController(
                context, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);
        
        // Set up custom navigation listener AFTER NavigationUI setup
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                
                // Language menu temporarily hidden
                
                // Let Navigation Component handle other items and close drawer
                boolean handled = NavigationUI.onNavDestinationSelected(item, navController);
                if (handled) {
                    drawer.closeDrawers();
                }
                return handled;
            }
        });
    }

    public static void setpendingmembernavigation()
    {
        navigationView.getMenu().clear();
        navigationView.inflateMenu(R.menu.activity_main_drawer_pending);
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home,
                R.id.nav_changePassword, R.id.nav_gameRate, R.id.nav_howToPlay,
                R.id.nav_RateApp, R.id.nav_logout)
                .setDrawerLayout(drawer)
                .build();
        NavController navController = Navigation.findNavController(context, R.id.nav_host_fragment);
        NavigationUI.setupActionBarWithNavController(
                context, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);
        
        // Set up custom navigation listener AFTER NavigationUI setup
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                
                // Language menu temporarily hidden
                
                // Let Navigation Component handle other items and close drawer
                boolean handled = NavigationUI.onNavDestinationSelected(item, navController);
                if (handled) {
                    drawer.closeDrawers();
                }
                return handled;
            }
        });
    }

    public static void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(context).get(DataViewModel.class);
        mainViewModel.getAdminDetailsall().observe(context, new Observer<List<AdminDetaisModel>>()
        {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels1)
            {
                if(adminDetaisModels1!=null)
                {
                    if(adminDetaisModels1.size()>0)
                    {
                        adminDetaisModels=adminDetaisModels1;
                        SharedPreferences sharedPreferences = context.getSharedPreferences("AppData", 0);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("mobileNumber", adminDetaisModels.get(0).getMobile());
                        editor.apply();

                        SharedPreferences sharedPreferences1 = context.getSharedPreferences("AppData1", 0);
                        SharedPreferences.Editor editor1 = sharedPreferences1.edit();
                        editor1.putString("whatesappNumber", adminDetaisModels.get(0).getWhatsappNumber());
                        editor1.apply();

                        adminName =adminDetaisModels.get(0).getName();
                        upi_id = adminDetaisModels.get(0).getUpi_id();
                        marchant_code = adminDetaisModels.get(0).getMarchant_conde();
                        appUrl = adminDetaisModels.get(0).getApp_url();
                        appContent = adminDetaisModels.get(0).getApp_content();
                        str_weldesc=adminDetaisModels.get(0).getWelcome_description();
                        str_weltitle=adminDetaisModels.get(0).getWelcome_title();

                        if(!PreConstants.isfirstopened)
                        {
//                            showDialog();
                            PreConstants.isfirstopened=true;
                        }
                    }
                }
            }
        });

        mainViewModel.profileDetails().observe(context, new Observer<List<ProfileDetailsModal>>() {
            @Override
            public void onChanged(List<ProfileDetailsModal> profileDetailsModals) {
                if(profileDetailsModals!=null)
                {
                    if(profileDetailsModals.size()>0)
                    {
                        list = profileDetailsModals;
                        ProfileDetailsModal data;
                        data = list.get(0);
                        name = data.getMember_name();
                        mobile = data.getMember_mobile();
                        wallet_amt = data.getMember_wallet_balance();
                        FetchDataRepository.walletbalance.setValue(wallet_amt);
                        wallet_balanceToolbar.setText("₹" + wallet_amt);
                        member_status = data.getMemberStatus();
                        navigationView.removeHeaderView(navigationView.getHeaderView(0));
                        View headerView = navigationView.inflateHeaderView(R.layout.navigation_view_header);
                        walletAmountHeader = headerView.findViewById(R.id.walletAmountHeader);
                        headerMemberMobileNumber = headerView.findViewById(R.id.headerMemberMobileNumber);
                        userNameHeader = headerView.findViewById(R.id.userNameHeader);
                        SharedPreferences sharedPreferences =context.getSharedPreferences("CustomerDetails",MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("CustomerStatus",member_status);
                        editor.commit();
                        walletAmountHeader.setText("₹ "+ wallet_amt);
                        headerMemberMobileNumber.setText(mobile);
                        try {
                            if (mobile != null && mobile.length() > 0) {
                                headerMemberMobileNumber.setEllipsize(null);
                                headerMemberMobileNumber.setSingleLine(true);
                            }
                        } catch (Exception ignored) {}
                        userNameHeader.setText(name);
                        // Bottom footer version is set separately outside header
                        transferstatus=profileDetailsModals.get(0).getMember_transferstatus();

                        if(member_status!=null)
                        {
                            if (member_status.equalsIgnoreCase("Active"))
                            {
                                setApprovedmembernavigation();
                                navigationView.setVisibility(View.VISIBLE);
                                walletAmountHeader.setVisibility(View.GONE);
                                layoutWallettt.setVisibility(View.VISIBLE);
                            }
                            else
                            {
                                navigationView.setVisibility(View.GONE);
                                layoutWallettt.setVisibility(View.GONE);
                                walletAmountHeader.setVisibility(View.GONE);

                                setpendingmembernavigation();

                            }
                        }
                        isHomeFragment = true;
                        member_status = data.getMemberStatus();
                        Fragment fragment1 = new HomeFragment();
                        FragmentTransaction fragmentManager = context.getSupportFragmentManager().beginTransaction();
                        fragmentManager.replace(R.id.nav_host_fragment, fragment1).addToBackStack("fragBack").commit();
                        isHomeFragment = true;

                    }
                }
            }
        });
    }



    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }

    public void checkForUpdate()
    {
        mAppUpdateManager = AppUpdateManagerFactory.create(this);
        mAppUpdateManager.getAppUpdateInfo().addOnSuccessListener(new OnSuccessListener<AppUpdateInfo>() {
            @Override
            public void onSuccess(AppUpdateInfo result) {
                if (result.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
                        && result.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE))
                {

                    try {
                        mAppUpdateManager.startUpdateFlowForResult(result,AppUpdateType.FLEXIBLE,HomePageActivity.this,
                                RC_APP_UPDATE);
                    } catch (IntentSender.SendIntentException e) {
                        e.printStackTrace();
                    }
                }
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(Exception e) {

            }
        });
        mAppUpdateManager.registerListener(installStateUpdatedListener);
    }

    private InstallStateUpdatedListener installStateUpdatedListener = new InstallStateUpdatedListener() {
        @Override
        public void onStateUpdate(InstallState state) {
            if (state.installStatus() == InstallStatus.DOWNLOADED)
            {
                showCompeletedUpdate();
            }

        }
    };

    @Override
    protected void onStop() {
        if(mAppUpdateManager!=null) mAppUpdateManager.unregisterListener(installStateUpdatedListener);
        super.onStop();
    }

    private void showCompeletedUpdate() {
        Snackbar snackbar = Snackbar.make(findViewById(android. R.id.content),getString(R.string.update_ready),
                Snackbar.LENGTH_INDEFINITE);
        snackbar.setAction(getString(R.string.install), new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mAppUpdateManager.completeUpdate();
            }
        });
        snackbar.show();
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data)
    {
        if (requestCode == RC_APP_UPDATE && requestCode != RESULT_OK)
        {
//            Toast.makeText(this, "Cancel", Toast.LENGTH_SHORT).show();
        }

        super.onActivityResult(requestCode, resultCode, data);
    }


    @Override
    protected void onResume() {
        super.onResume();
        if (mAppUpdateManager != null) {
            mAppUpdateManager.getAppUpdateInfo().addOnSuccessListener(new OnSuccessListener<AppUpdateInfo>() {
                @Override
                public void onSuccess(AppUpdateInfo result) {
                    if (result.updateAvailability() == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS)
                    {
                        try
                        {
                            mAppUpdateManager.startUpdateFlowForResult(result,AppUpdateType.IMMEDIATE,HomePageActivity.this,
                                    RC_APP_UPDATE);
                        } catch (IntentSender.SendIntentException e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }



    }



    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.wallet_balanceToolbar) {
            if(HomePageActivity.member_status.equalsIgnoreCase("pending"))
            {
//                    showToast(adminDetaisModels.get(0).getPending_account_message());
                wallet_balanceToolbar.setVisibility(View.GONE);
            }
            else
            {
                Intent intent = new Intent(getApplicationContext(), WalletPageActivity.class);
                startActivity(intent);
            }
        } else if (view.getId() == R.id.notification_icon) {
            Intent intent=new Intent(getApplicationContext(),NotificationActivity.class);
            startActivity(intent);
        }
//
//            case R.id.chat_icon:
//                 intent=new Intent(getApplicationContext(), ChatActivity.class);
//                startActivity(intent);
//                break;
    }


    public static void showToast(String message)
    {
        try {
            Toast toast = Toast.makeText(context, message, Toast.LENGTH_LONG);
            View view = toast.getView();

            if (view != null) {
                //To change the Background of Toast
                view.setBackgroundColor(Color.WHITE);
                TextView text = (TextView) view.findViewById(android.R.id.message);

                if (text != null) {
                    //Shadow of the Of the Text Color
                    text.setShadowLayer(0, 0, 0, Color.TRANSPARENT);
                    text.setTextColor(Color.BLACK);
                    text.setTextSize(Integer.valueOf(context.getResources().getString(R.string.text_size)));
                }
            }
            toast.show();
        } catch (Exception e) {
            // Fallback to simple toast if customization fails
            android.util.Log.e("HomePageActivity", "Error showing custom toast: " + e.getMessage());
            Toast.makeText(context, message, Toast.LENGTH_LONG).show();
        }
    }

    private static void showLanguageSelectionDialog() {
        android.util.Log.d("HomePageActivity", "Showing language selection dialog");
        LanguageSelectionDialog dialog = new LanguageSelectionDialog(context, new LanguageSelectionDialog.OnLanguageSelectedListener() {
            @Override
            public void onLanguageSelected(String languageCode) {
                android.util.Log.d("HomePageActivity", "Language selected: " + languageCode);
                
                // Apply the selected language immediately
                LanguageManager languageManager = LanguageManager.getInstance(context);
                languageManager.setLanguage(context, languageCode);
                
                // Update all UI elements immediately without restart
                updateAllUIElements();
                
                // Show success message
                showToast(context.getString(R.string.language_changed_successfully));
                
                android.util.Log.d("HomePageActivity", "Language changed successfully without restart");
            }
        });
        
        dialog.show();
    }

    private static void updateAllUIElements() {
        try {
            // Update navigation menu items
            if (navigationView != null) {
                // Clear and re-inflate menu to get updated strings
                navigationView.getMenu().clear();
                if (member_status != null && member_status.equalsIgnoreCase("Active")) {
                    navigationView.inflateMenu(R.menu.activity_main_drawer);
                } else {
                    navigationView.inflateMenu(R.menu.activity_main_drawer_pending);
                }

                // After inflating with current locale, auto-translate menu items
                // for languages where we don't have full resource coverage
                translateMenuTitlesIfNeeded();
            }

            // Update toolbar title
            if (context.titleMarquee != null) {
                context.titleMarquee.setText(context.getString(R.string.string_marquee));
            }

            // Update wallet balance text
            if (wallet_balanceToolbar != null) {
                // This will be updated when data is refreshed
            }

            // Update all text views that use string resources
            updateTextViewTexts();

            // Force refresh of current fragment
            refreshCurrentFragment();

            android.util.Log.d("HomePageActivity", "All UI elements updated with new language");
        } catch (Exception e) {
            android.util.Log.e("HomePageActivity", "Error updating UI elements: " + e.getMessage());
        }
    }

    private static void updateTextViewTexts() {
        // Update any hardcoded text views that need language change
        // This method can be expanded based on your specific UI elements
    }

    private static void translateMenuTitlesIfNeeded() {
        try {
            if (navigationView == null || context == null) return;
            final String currentLang = LanguageManager.getInstance(context).getCurrentLanguage();
            if ("en".equalsIgnoreCase(currentLang) || "hi".equalsIgnoreCase(currentLang)) {
                // Rely on resources for English/Hindi
                return;
            }

            // Helper to translate and set title if current equals baseline English
            android.view.Menu menu = navigationView.getMenu();

            translateMenuItemIfNeeded(menu.findItem(R.id.nav_home), R.string.menu_dashboard);
            translateMenuItemIfNeeded(menu.findItem(R.id.nav_wallet_history), R.string.menu_wallet_history);
            translateMenuItemIfNeeded(menu.findItem(R.id.nav_withdrawFunds), R.string.menu_withdraw);
            translateMenuItemIfNeeded(menu.findItem(R.id.nav_winning_history), R.string.menu_win_history);
            translateMenuItemIfNeeded(menu.findItem(R.id.nav_bidHistory), R.string.gali_bid);
            translateMenuItemIfNeeded(menu.findItem(R.id.nav_gameRate), R.string.menu_game_rates);
            translateMenuItemIfNeeded(menu.findItem(R.id.nav_howToPlay), R.string.menu_how_to_play);
            translateMenuItemIfNeeded(menu.findItem(R.id.nav_Refer), R.string.menu_invite_friends);
            translateMenuItemIfNeeded(menu.findItem(R.id.nav_changePassword), R.string.menu_change_password);
            // Language menu temporarily hidden
            translateMenuItemIfNeeded(menu.findItem(R.id.nav_logout), R.string.menu_logout);
        } catch (Exception ignored) { }
    }

    private static void translateMenuItemIfNeeded(final android.view.MenuItem item, final int stringResId) {
        if (item == null) return;
        try {
            String current = context.getString(stringResId);
            String english = getStringForLocale(context, stringResId, new java.util.Locale("en"));
            // If current equals English while app language is not English, we likely lack a locale string
            String selectedLang = LanguageManager.getInstance(context).getCurrentLanguage();
            if (!"en".equalsIgnoreCase(selectedLang) && english != null && current != null && current.equals(english)) {
                TranslationManager.getInstance(context).translateToAppLanguage(english, new TranslationManager.TranslationCallback() {
                    @Override
                    public void onTranslated(String translatedText) {
                        try { item.setTitle(translatedText); } catch (Exception ignored) {}
                    }
                });
            }
        } catch (Exception ignored) { }
    }

    private static String getStringForLocale(android.content.Context ctx, int resId, java.util.Locale locale) {
        try {
            android.content.res.Resources res = ctx.getResources();
            android.content.res.Configuration conf = new android.content.res.Configuration(res.getConfiguration());
            conf.setLocale(locale);
            android.content.Context localized = ctx.createConfigurationContext(conf);
            return localized.getResources().getString(resId);
        } catch (Exception e) {
            return null;
        }
    }

    private static void refreshCurrentFragment() {
        try {
            // Get current fragment and refresh it
            androidx.fragment.app.Fragment currentFragment = context.getSupportFragmentManager()
                    .findFragmentById(R.id.nav_host_fragment);
            
            if (currentFragment != null) {
                // Force the fragment to recreate its view
                androidx.fragment.app.FragmentTransaction transaction = 
                        context.getSupportFragmentManager().beginTransaction();
                transaction.detach(currentFragment);
                transaction.attach(currentFragment);
                transaction.commit();
            }
        } catch (Exception e) {
            android.util.Log.e("HomePageActivity", "Error refreshing fragment: " + e.getMessage());
        }
    }

    public void logout()
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(getString(R.string.dialog_logout_message));
        builder.setTitle(getString(R.string.dialog_logout_title));
        builder.setIcon(R.drawable.logout);
        builder.setCancelable(false);
        int myColor = Color.parseColor("#454545");
        builder.setPositiveButton(getString(R.string.dialog_yes), new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                SharedPreferences sharedPreferences = getSharedPreferences("CustomerDetails", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear();
                editor.apply();
                startActivity(new Intent(HomePageActivity.this, LoginActivity.class));
                finishAffinity();
            }
        });
        builder.setNegativeButton(getString(R.string.dialog_no), new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }



    @Override
    public void onBackPressed() {
        if (!isHomeFragment) {
            isHomeFragment = true;
            Fragment someFragment = new HomeFragment();
            FragmentTransaction fragmentManager = getSupportFragmentManager().beginTransaction();
            fragmentManager.replace(R.id.nav_host_fragment, someFragment).addToBackStack("fragBack").commit();

        } else {
            final AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setCancelable(false);
            builder.setMessage(getString(R.string.exit_alert_message));
            builder.setTitle(getString(R.string.exit_alert_title));
            builder.setIcon(R.drawable.warning_icon);
            builder.setNegativeButton(getString(R.string.exit_cancel), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            builder.setPositiveButton(getString(R.string.exit_confirm), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    Intent intent = new Intent(Intent.ACTION_MAIN);
                    intent.addCategory(Intent.CATEGORY_HOME);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finishAffinity();
                }
            });
            AlertDialog alertDialog = builder.create();
            alertDialog.show();
        }
        super.onBackPressed();
    }











}

