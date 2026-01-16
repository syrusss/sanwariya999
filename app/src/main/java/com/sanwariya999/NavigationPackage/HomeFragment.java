package com.sanwariya999.NavigationPackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sanwariya999.Activity.GameCategoriesActivity;
import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.Activity.MarketChartListActivity;
import com.sanwariya999.Activity.PlayGaliDeshawarActivity;
import com.sanwariya999.Activity.StarLineMarketActivity;
import com.sanwariya999.Activity.WalletReplaceActivity;
import com.sanwariya999.AdapterClasses.MarketListAdapter;
import com.sanwariya999.Chat.ChatActivity;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.BannerModel;
import com.sanwariya999.Models.MarketListModel;
import com.sanwariya999.Models.PaymentDetailsModel;
import com.sanwariya999.Models.ReferDetailModel;
import com.sanwariya999.Models.TabGameList;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.Mvvm.FetchDataRepository;
import com.sanwariya999.R;
import com.sanwariya999.RoomDatabase.MarketDetailsListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;
import android.widget.ViewFlipper;
import com.bumptech.glide.Glide;
import com.sanwariya999.Utils.AppConstants;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

import static android.content.Context.MODE_PRIVATE;

public class HomeFragment extends Fragment implements View.OnClickListener {
    SwipeRefreshLayout homePageSwipe;
    public static List<MarketListModel> marketList = new ArrayList<>();
    public static LinearLayoutManager llm;
    public static MarketListAdapter adapter;
    public static RecyclerView marketListRecycler;
    public ProgressBar progressBar;
    public static int position;
    public static LinearLayout roulatteGame;
    public static String status;
    public static View view;
    public static int count = 30;
    public static TextView timer, txtWalletBalance, btnAddPoint;
    public static View.OnClickListener onClickListener;
    LinearLayout linear_layoutWhatsapp;
    RelativeLayout dailPhoneNumberLinearLayout;
    LinearLayout startLineLayout;
    public static TextView chatWhatsappNumber;
    public static TextView dailNumber;
    public static String whatsappNumber, mobileNum;
    public static Context context;
    public static TextView txt_hometitle2;
    public static TextView txt_hometitle1; // Changed from RainbowTextView
    public static String titleString, subTitleString;
    public static String marketId, marketName, marketStatus;
    public static RoomViewModel noteViewModel;
    public static String paytmNumberString, googlePayNumString, phonePeNumString;
    public static String accountHolderNameString, accountNumberString, ifscCodeString,
            bankNameString, branchAddressString;
    public static List<PaymentDetailsModel> list1 = new ArrayList<>();
    public static LinearLayout front_market, galideshwar, btn_starline2;
    public static String memberId;
    public static List<TabGameList> list = new ArrayList<>();
    public static String memberStatus;
    public static TextView paddingUserTextView, userNamee, userMobileNumber;
    LinearLayout layout_addpoint;
    private boolean isManualRefresh = false;
    DataViewModel mainViewModel;
    ViewFlipper imageSlideshow; // Changed from SliderView
    public List<BannerModel> imageModelArrayList = new ArrayList<>();
    public List<AdminDetaisModel> adminDetaisModels = new ArrayList<>();
    FloatingActionButton fab;
    public String telegramid;
    LinearLayout layoutTelegram;
    TextView txt_gamename, gamename2, gamename3;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_home, container, false);
        onClickListener = this;
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        memberStatus = sharedPreferences.getString("CustomerStatus", "");
        // Initialize ProgressBar with null check
        if (getActivity() != null) {
            progressBar = new ProgressBar(getActivity());
        }
        context = getActivity();
        init();
        // Set wallet balance text only for active members
        if (memberStatus != null && memberStatus.equalsIgnoreCase("Active")) {
            txtWalletBalance.setText("Available Funds : \u20B9" + HomePageActivity.wallet_amt);
            txtWalletBalance.setVisibility(View.VISIBLE);
        } else {
            // Hide wallet balance for inactive/banned members
            txtWalletBalance.setVisibility(View.GONE);
        }

        // Hide Add Funds buttons for inactive members
        if (memberStatus != null && !memberStatus.equalsIgnoreCase("Active")) {
            if (layout_addpoint != null) {
                layout_addpoint.setVisibility(View.GONE);
            }
            if (btnAddPoint != null) {
                btnAddPoint.setVisibility(View.GONE);
            }
        } else {
            // Show Add Funds buttons for active members
            if (layout_addpoint != null) {
                layout_addpoint.setVisibility(View.VISIBLE);
            }
            if (btnAddPoint != null) {
                btnAddPoint.setVisibility(View.VISIBLE);
            }
        }

        serRecycleView();
        mutablelivedata();
        // roomdatabase();
        dail();
        chat();
        txt_hometitle1.setSelected(true);

        // Setup marquee text after view is fully created
        setupMarqueeText();

        // Start blinking animation for Add Funds button
        startAddFundsBlinkingAnimation();

        return view;
    }

    public void init() {
        // Slider removed - no longer needed
        imageSlideshow = view.findViewById(R.id.imageSlider);
        setupLocalImageSlider();

        HomePageActivity.isHomeFragment = true;
        layoutTelegram = view.findViewById(R.id.layoutTelegram);
        layoutTelegram.setOnClickListener(this);
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        marketListRecycler = view.findViewById(R.id.marketListRecycler);
        roulatteGame = view.findViewById(R.id.roulatteGame);
        startLineLayout = view.findViewById(R.id.startLineLayout);
        galideshwar = view.findViewById(R.id.galideshwar);
        layout_addpoint = view.findViewById(R.id.layout_addpoint);
        paddingUserTextView = view.findViewById(R.id.paddingUserText);
        homePageSwipe = view.findViewById(R.id.homePageSwipe);
        txt_gamename = view.findViewById(R.id.txt_gamename);
        gamename2 = view.findViewById(R.id.gamename2);
        gamename3 = view.findViewById(R.id.gamename3);
        layout_addpoint.setOnClickListener(this);

        // Start rotation animation for Add Funds icon
        ImageView addFundsIcon = view.findViewById(R.id.addFundsIcon);
        if (addFundsIcon != null) {
            android.view.animation.Animation rotateAnim = AnimationUtils.loadAnimation(getContext(),
                    R.anim.icon_rotate);
            addFundsIcon.startAnimation(rotateAnim);
        }
        startLineLayout.setOnClickListener(this);

        btnAddPoint = view.findViewById(R.id.btnAddPoint);
        btnAddPoint.setOnClickListener(this);

        roulatteGame.setOnClickListener(this);
        galideshwar.setOnClickListener(this::onClick);
        front_market = view.findViewById(R.id.front_market);
        txtWalletBalance = view.findViewById(R.id.txtWalletBalance);

        userNamee = view.findViewById(R.id.userNamee);
        userMobileNumber = view.findViewById(R.id.userMobileNumber);

        paddingUserTextView = view.findViewById(R.id.paddingUserText);
        linear_layoutWhatsapp = view.findViewById(R.id.linear_layoutWhatsapp);
        chatWhatsappNumber = view.findViewById(R.id.chatWhatsappNumber);
        dailPhoneNumberLinearLayout = view.findViewById(R.id.dailPhoneNumberLinearLayout);
        dailNumber = view.findViewById(R.id.dailNumber);
        txt_hometitle1 = view.findViewById(R.id.txt_hometitle1);
        txt_hometitle2 = view.findViewById(R.id.txt_hometitle2);

        // Apply rainbow effect to txt_hometitle1
        applyRainbowEffect(txt_hometitle1);

        swaipRefreshMethod();
        userNamee.setText(HomePageActivity.name);
        userMobileNumber.setText(HomePageActivity.mobile);

        btn_starline2 = view.findViewById(R.id.btn_starline2);
        btn_starline2.setOnClickListener(this);

        noteViewModel.getmAllMarketList().observe(getViewLifecycleOwner(),
                new Observer<List<MarketDetailsListTable>>() {
                    @Override
                    public void onChanged(List<MarketDetailsListTable> marketDetailsListTables) {
                        // Check if fragment is still attached to avoid crashes
                        if (!isAdded() || getContext() == null) {
                            return;
                        }

                        if (marketDetailsListTables != null) {
                            if (marketDetailsListTables.size() > 0) {
                                List<MarketListModel> unsortedList = marketDetailsListTables.get(0)
                                        .getMarketListModels();

                                // Sort by market opening time (earliest first)
                                Collections.sort(unsortedList, new Comparator<MarketListModel>() {
                                    @Override
                                    public int compare(MarketListModel a, MarketListModel b) {
                                        int timeA = parseTimeToMinutes(a.getMarketOpenTime());
                                        int timeB = parseTimeToMinutes(b.getMarketOpenTime());

                                        // Sort by time first (earliest first)
                                        if (timeA != timeB) {
                                            return Integer.compare(timeA, timeB);
                                        }

                                        // If times are equal, sort by market name
                                        return a.getMarketName().compareToIgnoreCase(b.getMarketName());
                                    }
                                });

                                marketList = unsortedList;
                                adapter.setData(marketList);
                            }
                        }
                    }
                });

        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.getReferEarnDetail().observe(getViewLifecycleOwner(), new Observer<List<ReferDetailModel>>() {
            @Override
            public void onChanged(List<ReferDetailModel> referDetailModels) {
                // Check if fragment is still attached to avoid crashes
                if (!isAdded() || getContext() == null) {
                    return;
                }

                // Handle refer detail models if needed
            }
        });

        fab = view.findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), ChatActivity.class);
                startActivity(intent);
            }
        });

    }

    // Add rainbow effect method
    private void applyRainbowEffect(TextView textView) {
        int[] colors = {
                Color.RED,
                Color.parseColor("#FFA500"), // Orange
                Color.YELLOW,
                Color.GREEN,
                Color.BLUE,
                Color.parseColor("#4B0082"), // Indigo
                Color.parseColor("#9400D3") // Violet
        };

        Shader textShader = new LinearGradient(
                0, 0,
                textView.getPaint().measureText(textView.getText().toString()), 0,
                colors, null,
                Shader.TileMode.CLAMP);

        textView.getPaint().setShader(textShader);
    }

    public void serRecycleView() {
        llm = new LinearLayoutManager(getContext());
        marketListRecycler.setLayoutManager(llm);
        adapter = new MarketListAdapter(getContext(), marketList, onClickListener, memberStatus);
        marketListRecycler.setAdapter(adapter);
        // Try restoring scroll to last clicked position if any
        restoreMarketListScroll();
    }

    private void restoreMarketListScroll() {
        try {
            if (llm != null && marketList != null && position >= 0 && position < marketList.size()) {
                llm.scrollToPositionWithOffset(position, 0);
            }
        } catch (Exception ignored) {
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        // Ensure we return to the same place in the list when coming back from a market
        restoreMarketListScroll();
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.game_list_linear_layout) {
            position = (Integer) v.getTag();
            marketId = String.valueOf(marketList.get(position).getMarketId());
            marketName = String.valueOf(marketList.get(position).getMarketName());
            marketStatus = String.valueOf(marketList.get(position).getMarketActiveStatus());
            if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("active")) {
                Intent intent = new Intent(context, GameCategoriesActivity.class);
                intent.putExtra("marketStatus", marketStatus);
                intent.putExtra("marketId", marketId);
                intent.putExtra("marketName", marketName);
                context.startActivity(intent);
            } else if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("Close")) {
                View view = (View) v.getTag(R.integer.game_list_recycler_position);
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.shake));
                Vibrator vibrator = (Vibrator) getActivity().getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(500);
                Toast.makeText(getActivity(), "Market is Closed", Toast.LENGTH_SHORT).show();
            } else if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("Betting")) {
                View view = (View) v.getTag(R.integer.game_list_recycler_position);
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.shake));
                Vibrator vibrator = (Vibrator) getActivity().getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(500);
                Toast.makeText(getActivity(), "Betting Closed", Toast.LENGTH_SHORT).show();
            }
        } else if (v.getId() == R.id.roulatteGame) {
            if (HomePageActivity.member_status.equalsIgnoreCase("pending")) {
                Toast.makeText(getActivity(), adminDetaisModels.get(0).getPending_account_message(), Toast.LENGTH_LONG)
                        .show();
            } else {
                Intent intent = new Intent(getActivity(), PlayGaliDeshawarActivity.class);
                startActivity(intent);
            }
        } else if (v.getId() == R.id.startLineLayout) {
            if (HomePageActivity.member_status.equalsIgnoreCase("pending")) {
                showToast(adminDetaisModels.get(0).getPending_account_message());
            } else {
                Intent intent = new Intent(getActivity(), StarLineMarketActivity.class);
                intent.putExtra("MarketType", "starline_market");
                startActivity(intent);
            }
        } else if (v.getId() == R.id.btn_starline2) {
            if (HomePageActivity.member_status.equalsIgnoreCase("pending")) {
                showToast(adminDetaisModels.get(0).getPending_account_message());
            } else {
                Intent intent = new Intent(getActivity(), StarLineMarketActivity.class);
                intent.putExtra("MarketType", "starline_market_one");
                startActivity(intent);
            }
        }

        else if (v.getId() == R.id.img_graph) {
            position = (Integer) v.getTag();
            marketId = String.valueOf(marketList.get(position).getMarketId());
            Intent intent = new Intent(getActivity(), MarketChartListActivity.class);
            intent.putExtra("MarketId", marketId);
            startActivity(intent);
        } else if (v.getId() == R.id.galideshwar) {
            if (HomePageActivity.member_status.equalsIgnoreCase("pending")) {
                showToast(adminDetaisModels.get(0).getPending_account_message());
            } else {
                Intent intent = new Intent(getActivity(), PlayGaliDeshawarActivity.class);
                startActivity(intent);
            }
        } else if (v.getId() == R.id.layout_addpoint) {
            // Stop blinking animation when button is clicked
            if (layout_addpoint != null) {
                layout_addpoint.clearAnimation();
            }

            if (HomePageActivity.member_status.equalsIgnoreCase("pending")) {
                Toast.makeText(getActivity(), adminDetaisModels.get(0).getPending_account_message(), Toast.LENGTH_LONG)
                        .show();
            } else {
                Intent intent = new Intent(getActivity(), WalletReplaceActivity.class);
                intent.putExtra("typeId", "1");
                startActivity(intent);
            }
        } else if (v.getId() == R.id.layoutTelegram) {
            getTelegram();
        } else if (v.getId() == R.id.btnAddPoint) {
            // Stop blinking animation when button is clicked
            if (layout_addpoint != null) {
                layout_addpoint.clearAnimation();
            }

            if (HomePageActivity.member_status.equalsIgnoreCase("pending")) {
                Toast.makeText(getActivity(), adminDetaisModels.get(0).getPending_account_message(), Toast.LENGTH_LONG)
                        .show();
            } else {
                Intent intent = new Intent(getActivity(), WalletReplaceActivity.class);
                intent.putExtra("typeId", "1");
                startActivity(intent);
            }
        }
    }

    void getTelegram() {
        try {
            Intent telegramIntent = new Intent(Intent.ACTION_VIEW);
            telegramIntent.setData(Uri.parse(com.sanwariya999.Utils.AppConstants.TELEGRAM_BASE_URL + telegramid));
            startActivity(telegramIntent);
        } catch (Exception e) {
            Toast.makeText(getActivity(), "Telegram not Installed", Toast.LENGTH_SHORT).show();
        }
    }

    public void dail() {
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("AppData", 0);
        dailNumber.setText(mobileNum);

        final String mobileNumber = "tel:" + mobileNum;
        dailPhoneNumberLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse(mobileNumber));
                startActivity(intent);
            }
        });
    }

    public void chat() {
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("AppData1", 0);
        chatWhatsappNumber.setText(whatsappNumber);
        linear_layoutWhatsapp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String toNum = "+91" + whatsappNumber;
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(com.sanwariya999.Utils.AppConstants.WHATSAPP_API_URL + toNum));
                    startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "it may be dont have whatsapp application", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void showToast(String message) {
        Toast.makeText(getActivity(), message, Toast.LENGTH_LONG).show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Clean up resources to prevent memory leaks
        if (progressBar != null) {
            progressBar.hideDiaolg();
            progressBar = null;
        }
        if (imageModelArrayList != null) {
            imageModelArrayList.clear();
        }
        if (adminDetaisModels != null) {
            adminDetaisModels.clear();
        }
        if (list != null) {
            list.clear();
        }
        if (list1 != null) {
            list1.clear();
        }
    }

    public void mutablelivedata() {
        // Use getViewLifecycleOwner() to ensure proper cleanup
        mainViewModel.fetchSavePaymentList().observe(getViewLifecycleOwner(),
                new Observer<List<PaymentDetailsModel>>() {
                    @Override
                    public void onChanged(List<PaymentDetailsModel> paymentDetailsModels) {
                        // Check if fragment is still attached to avoid crashes
                        if (!isAdded() || getContext() == null) {
                            return;
                        }

                        if (paymentDetailsModels != null && !paymentDetailsModels.isEmpty()) {
                            list1 = new ArrayList<>(paymentDetailsModels); // Create new list to avoid memory leaks
                            paytmNumberString = paymentDetailsModels.get(0).getPaytmNum();
                            googlePayNumString = paymentDetailsModels.get(0).getGooglePayNum();
                            phonePeNumString = paymentDetailsModels.get(0).getPhonePayNum();
                            // member bank account account details
                            accountHolderNameString = paymentDetailsModels.get(0).getAccountHolderName();
                            accountNumberString = paymentDetailsModels.get(0).getAccountNum();
                            ifscCodeString = paymentDetailsModels.get(0).getIfscCode();
                            bankNameString = paymentDetailsModels.get(0).getBankName();
                            branchAddressString = paymentDetailsModels.get(0).getBranchName();
                        }
                    }
                });

        mainViewModel.getAdminDetailsall().observe(getViewLifecycleOwner(), new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels1) {
                // Check if fragment is still attached to avoid crashes
                if (!isAdded() || getContext() == null) {
                    return;
                }

                if (adminDetaisModels1 != null) {
                    if (adminDetaisModels1.size() > 0) {
                        adminDetaisModels = adminDetaisModels1;
                        txt_hometitle2.setSelected(true);
                        txt_hometitle1.setText(adminDetaisModels.get(0).getHome_title_message1());
                        mobileNum = adminDetaisModels1.get(0).getMobile();
                        whatsappNumber = adminDetaisModels1.get(0).getWhatsappNumber();
                        telegramid = adminDetaisModels1.get(0).getTelegram_id();
                        txt_gamename.setText(adminDetaisModels1.get(0).getGamename().toUpperCase());
                        // Force left bottom button to show "ADD FUNDS"
                        gamename2.setText(getString(R.string.home_add_funds));
                        // Force right bottom button to show "PLAY JACKPOT"
                        gamename3.setText(getString(R.string.home_kolkata_fatafat));

                        // Re-apply rainbow effect after text change
                        applyRainbowEffect(txt_hometitle1);

                        if (HomePageActivity.member_status.equalsIgnoreCase("pending")) {
                            txt_hometitle2.setText(adminDetaisModels.get(0).getPending_account_message());
                        } else if (HomePageActivity.member_status.equalsIgnoreCase("Active")) {
                            txt_hometitle2.setText(adminDetaisModels.get(0).getHome_title_message2());
                        }
                        txt_hometitle2.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    }
                }
            }
        });

        mainViewModel.getMarketlistmodel().observe(getViewLifecycleOwner(), new Observer<List<MarketListModel>>() {
            @Override
            public void onChanged(List<MarketListModel> marketListModels) {
                // Check if fragment is still attached to avoid crashes
                if (!isAdded() || getContext() == null) {
                    return;
                }

                try {
                    if (progressBar != null) {
                        progressBar.hideDiaolg();
                    }
                } catch (Exception e) {
                    // Handle exception
                }

                if (marketListModels != null) {
                    if (marketListModels.size() > 0) {
                        // Create a copy of the list for sorting to avoid
                        // ConcurrentModificationException
                        List<MarketListModel> sortedMarketList = new ArrayList<>(marketListModels);

                        // Sort by market opening time (earliest first)
                        Collections.sort(sortedMarketList, new Comparator<MarketListModel>() {
                            @Override
                            public int compare(MarketListModel a, MarketListModel b) {
                                int timeA = parseTimeToMinutes(a.getMarketOpenTime());
                                int timeB = parseTimeToMinutes(b.getMarketOpenTime());

                                // Sort by time first (earliest first)
                                if (timeA != timeB) {
                                    return Integer.compare(timeA, timeB);
                                }

                                // If times are equal, sort by market name
                                return a.getMarketName().compareToIgnoreCase(b.getMarketName());
                            }
                        });

                        marketList = sortedMarketList;

                        // Update UI immediately
                        if (adapter != null) {
                            adapter.setData(marketList);
                            adapter.notifyDataSetChanged();
                            // After data refresh: if user manually refreshed, jump to top; otherwise keep
                            // position
                            if (isManualRefresh) {
                                position = 0;
                                if (llm != null) {
                                    llm.scrollToPositionWithOffset(0, 0);
                                }
                                isManualRefresh = false;
                            } else {
                                restoreMarketListScroll();
                            }
                        }

                        AsyncTask.execute(new Runnable() {
                            @Override
                            public void run() {
                                MarketDetailsListTable marketDetailsListTable = new MarketDetailsListTable(
                                        marketListModels);
                                noteViewModel.InsertMarketDetailListTable(marketDetailsListTable);
                            }
                        });
                    }
                }
            }
        });

        mainViewModel.getwalletbalance().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                // Check if fragment is still attached to avoid crashes
                if (!isAdded() || getContext() == null) {
                    return;
                }

                if (s != null) {
                    // Only show wallet balance for active members
                    if (memberStatus != null && memberStatus.equalsIgnoreCase("Active")) {
                        txtWalletBalance.setText("Available Points :" + s);
                        txtWalletBalance.setVisibility(View.VISIBLE);
                    } else {
                        txtWalletBalance.setVisibility(View.GONE);
                    }
                }
            }
        });

        /*
         * mainViewModel.getsliderimages().observe(getViewLifecycleOwner(), new
         * Observer<List<BannerModel>>() {
         * 
         * @Override
         * public void onChanged(List<BannerModel> bannerModels) {
         * if (bannerModels != null && !bannerModels.isEmpty()) {
         * setupImageSlider(bannerModels);
         * }
         * }
         * });
         */
    }

    private void setupLocalImageSlider() {
        if (imageSlideshow == null)
            return;

        imageSlideshow.removeAllViews();
        int[] images = { R.drawable.local_banner_1, R.drawable.local_banner_2, R.drawable.local_banner_3 };

        for (int image : images) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(image);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT));
            imageSlideshow.addView(imageView);
        }

        imageSlideshow.setFlipInterval(3000);
        imageSlideshow.startFlipping();
    }

    private void setupImageSlider(List<BannerModel> list) {
        if (imageSlideshow == null || list == null || list.isEmpty())
            return;

        imageSlideshow.removeAllViews();
        // Replace "api/" with "offer_images/" for the image path
        String imageUrlBase = AppConstants.BASE_URL.replace("api/", "offer_images/");

        for (BannerModel model : list) {
            String imageUrl = model.getOfferimages();
            if (imageUrl != null && !imageUrl.isEmpty()) {
                // Check if it's already a full URL or needs prefix
                if (!imageUrl.startsWith("http")) {
                    imageUrl = imageUrlBase + imageUrl;
                }

                ImageView imageView = new ImageView(getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT));

                Glide.with(this)
                        .load(imageUrl)
                        .placeholder(R.drawable.slider3) // Use existing placeholder
                        .into(imageView);

                imageSlideshow.addView(imageView);
            }
        }

        if (imageSlideshow.getChildCount() > 0) {
            imageSlideshow.setVisibility(View.VISIBLE);
            imageSlideshow.setFlipInterval(3000);
            imageSlideshow.startFlipping();
        } else {
            imageSlideshow.setVisibility(View.GONE);
        }
    }

    private void setupMarqueeText() {
        if (view != null) {
            TextView marqueeText = view.findViewById(R.id.marqueeText);
            if (marqueeText != null) {
                marqueeText.setSelected(true);
                marqueeText.setFocusable(true);
                marqueeText.setFocusableInTouchMode(true);
            }
        }
    }

    private void startAddFundsBlinkingAnimation() {
        if (layout_addpoint != null && HomePageActivity.member_status.equalsIgnoreCase("Active")) {
            // Start the advanced blinking animation with multiple effects
            layout_addpoint.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.blink_advanced_animation));
        }
    }

    private void swaipRefreshMethod() {
        homePageSwipe.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                isManualRefresh = true;
                // Add null check to prevent crash
                if (progressBar != null) {
                    progressBar.showDialog();
                }
                homePageSwipe.setRefreshing(false);

                // Check member status before making API calls
                if (memberStatus != null && !memberStatus.isEmpty()) {
                    if (memberStatus.equalsIgnoreCase("Active")) {
                        // Member is active, proceed with all API calls
                        FetchDataRepository.getAdminDetails();
                        FetchDataRepository.getAdminDetailsall();
                        FetchDataRepository.getMemberDetail();
                        FetchDataRepository.marketListModel();
                        FetchDataRepository.getsliderimages();
                        FetchDataRepository.profileDetails();
                    } else {
                        // Member is not active (banned/inactive/pending), only call essential APIs
                        android.util.Log.w("HomeFragment",
                                "âš ï¸ Member status is not Active: " + memberStatus + ", limiting API calls");
                        FetchDataRepository.getAdminDetails();
                        FetchDataRepository.profileDetails(); // This will update member status

                        // Show message to user about account status
                        if (getContext() != null) {
                            android.widget.Toast.makeText(getContext(),
                                    "Your account status: " + memberStatus + ". Some features may be limited.",
                                    android.widget.Toast.LENGTH_LONG).show();
                        }
                    }
                } else {
                    // Member status unknown, proceed with limited calls
                    android.util.Log.w("HomeFragment", "âš ï¸ Member status unknown, making limited API calls");
                    FetchDataRepository.getAdminDetails();
                    FetchDataRepository.profileDetails();
                }
            }
        });
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // Observer setup already happens in mutablelivedata(); leaving hook here for
        // clarity.
    }

    private int getStatusPriority(String status) {
        if (status == null)
            return 2;
        if (status.equalsIgnoreCase("Active"))
            return 0; // running on top
        if (status.equalsIgnoreCase("Betting"))
            return 1; // mid
        if (status.equalsIgnoreCase("Removed"))
            return 2;
        if (status.equalsIgnoreCase("Close") || status.equalsIgnoreCase("Closed"))
            return 2; // bottom
        return 2;
    }

    /**
     * Parse market open time and return time in minutes for comparison
     * 
     * @param timeString Time string in format like "09:30 AM" or "21:30"
     * @return Time in minutes since midnight, or 0 if parsing fails
     */
    private int parseTimeToMinutes(String timeString) {
        if (timeString == null || timeString.trim().isEmpty()) {
            return 9999; // Put invalid times at end
        }

        try {
            timeString = timeString.trim();

            boolean isPM = timeString.toUpperCase().contains("PM");
            boolean isAM = timeString.toUpperCase().contains("AM");

            // Remove AM/PM and extract time
            String timeOnly = timeString.replaceAll("(?i)(AM|PM)", "").trim();

            String[] parts = timeOnly.split(":");
            if (parts.length >= 2) {
                int hours = Integer.parseInt(parts[0]);
                int minutes = Integer.parseInt(parts[1]);

                // Convert to 24-hour format
                if (isPM && hours != 12) {
                    hours += 12;
                } else if (isAM && hours == 12) {
                    hours = 0;
                }

                int result = hours * 60 + minutes;
                return result;
            }
        } catch (Exception e) {
            // Handle parsing error silently
        }

        return 9999; // Put invalid times at end
    }
}
