/*
package com.kolkataffplayResultAp.NavigationPackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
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
import com.kolkataffplayResultAp.Activity.GameCategoriesActivity;
import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.Activity.MarketChartListActivity;
import com.kolkataffplayResultAp.Activity.PlayGaliDeshawarActivity;
import com.kolkataffplayResultAp.Activity.StarLineMarketActivity;
import com.kolkataffplayResultAp.Activity.WalletPageActivity;
import com.kolkataffplayResultAp.AdapterClasses.MarketListAdapter;
import com.kolkataffplayResultAp.AdapterClasses.SliderAdapterExample;
import com.kolkataffplayResultAp.Chat.ChatActivity;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Models.AdminDetaisModel;
import com.kolkataffplayResultAp.Models.BannerModel;
import com.kolkataffplayResultAp.Models.MarketListModel;
import com.kolkataffplayResultAp.Models.PaymentDetailsModel;
import com.kolkataffplayResultAp.Models.ReferDetailModel;
import com.kolkataffplayResultAp.Models.TabGameList;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.Mvvm.FetchDataRepository;
import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.RoomDatabase.MarketDetailsListTable;
import com.kolkataffplayResultAp.RoomDatabase.RoomViewModel;


import java.util.ArrayList;
import java.util.List;

import static android.content.Context.MODE_PRIVATE;

public class HomeFragment extends Fragment implements View.OnClickListener
{
      SwipeRefreshLayout homePageSwipe;
      public static List<MarketListModel> marketList = new ArrayList<>();
      public static LinearLayoutManager llm;
      public static MarketListAdapter adapter;
      public static RecyclerView marketListRecycler;
      public static ProgressBar progressBar;
      public static  int position;
      public static  LinearLayout roulatteGame;
      public static String status;
      public static View view;
      public static int count = 30;
      public static TextView timer,txtWalletBalance,btnAddPoint;
      public static  View.OnClickListener onClickListener;
      LinearLayout linear_layoutWhatsapp;
      RelativeLayout dailPhoneNumberLinearLayout;
 LinearLayout startLineLayout;
      public static  TextView chatWhatsappNumber;
      public static  TextView dailNumber;
      public static  String whatsappNumber,mobileNum;
      public static Context context;
      public static TextView txt_hometitle2;
      public static RainbowTextView txt_hometitle1;
      public static String titleString,subTitleString;
      public static String marketId, marketName, marketStatus;
      public static RoomViewModel noteViewModel;
      public static String paytmNumberString, googlePayNumString, phonePeNumString;
      public static String accountHolderNameString, accountNumberString, ifscCodeString,
              bankNameString, branchAddressString;
      public static List<PaymentDetailsModel> list1 = new ArrayList<>();
      public static LinearLayout front_market,galideshwar,btn_starline2,btn_starline3;;
      public static String memberId;
      public static  List<TabGameList> list = new ArrayList<>();
      public static  String memberStatus;
      public static TextView paddingUserTextView,userNamee,userMobileNumber;
      LinearLayout layout_addpoint;
      DataViewModel mainViewModel;
      SliderView sliderView;
      SliderAdapterExample sliderAdapterExample;
      public List<BannerModel> imageModelArrayList = new ArrayList<>();
      public List<AdminDetaisModel> adminDetaisModels = new ArrayList<>();
      FloatingActionButton fab;
    public String telegramid;
    LinearLayout layoutTelegram;
    TextView txt_gamename,gamename2,gamename3;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_home, container, false);
        onClickListener = this;
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        memberStatus = sharedPreferences.getString("CustomerStatus", "");
        progressBar = new ProgressBar(getActivity());
        context = getActivity();
        init();
        txtWalletBalance.setText(getString(R.string.available_funds, HomePageActivity.wallet_amt));
        serRecycleView();
        mutablelivedata();
//        roomdatabase();
        dail();
        chat();
        txt_hometitle1.setSelected(true);
        if(HomePageActivity.member_status.equalsIgnoreCase("Active"))
        {
            txt_hometitle2.setVisibility(View.VISIBLE);
            startLineLayout.setVisibility(View.VISIBLE);
            galideshwar.setVisibility(View.VISIBLE);
            layout_addpoint.setVisibility(View.VISIBLE);
            fab.setVisibility(View.GONE);
            btn_starline2.setVisibility(View.VISIBLE);
            btn_starline3.setVisibility(View.VISIBLE);
            btnAddPoint.setVisibility(View.VISIBLE);

        }
        else
        {
            txt_hometitle2.setVisibility(View.GONE);
            startLineLayout.setVisibility(View.GONE);
            galideshwar.setVisibility(View.VISIBLE);
            layout_addpoint.setVisibility(View.GONE);
            fab.setVisibility(View.GONE);
            btnAddPoint.setVisibility(View.GONE);
            btn_starline2.setVisibility(View.GONE);
            btn_starline3.setVisibility(View.GONE);
        }
        return view;
    }

    public void init()
    {

        sliderView = view.findViewById(R.id.imageSlider);
        sliderAdapterExample=new SliderAdapterExample(getActivity());
        sliderView.setSliderAdapter(sliderAdapterExample);
        sliderView.setIndicatorAnimation(IndicatorAnimationType.WORM);
        sliderView.setSliderTransformAnimation(SliderAnimations.SIMPLETRANSFORMATION);
        sliderView.setAutoCycleDirection(SliderView.AUTO_CYCLE_DIRECTION_BACK_AND_FORTH);
        sliderView.setIndicatorSelectedColor(Color.WHITE);
        sliderView.setIndicatorUnselectedColor(Color.GRAY);
        sliderView.setScrollTimeInSec(3); //set scroll delay in seconds :
        sliderView.startAutoCycle();
        setSliderimages();
        HomePageActivity.isHomeFragment = true;
        layoutTelegram= view.findViewById(R.id.layoutTelegram);
        layoutTelegram.setOnClickListener(this);
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        marketListRecycler = view.findViewById(R.id.marketListRecycler);
        roulatteGame = view.findViewById(R.id.roulatteGame);
        startLineLayout = view.findViewById(R.id.startLineLayout);
        galideshwar = view.findViewById(R.id.galideshwar);
        layout_addpoint= view.findViewById(R.id.layout_addpoint);
        paddingUserTextView= view.findViewById(R.id.paddingUserText);
        homePageSwipe = view.findViewById(R.id.homePageSwipe);
        txt_gamename= view.findViewById(R.id.txt_gamename);
        gamename2= view.findViewById(R.id.gamename2);
        gamename3= view.findViewById(R.id.gamename3);
        // Enforce required labels immediately (won't affect click/navigation)
        if (gamename2 != null) gamename2.setText(getString(R.string.home_add_funds));
        if (gamename3 != null) gamename3.setText(getString(R.string.home_kolkata_fatafat));
        layout_addpoint.setOnClickListener(this);
        startLineLayout.setOnClickListener(this);

        btnAddPoint= view.findViewById(R.id.btnAddPoint);
        btnAddPoint.setOnClickListener(this);

        roulatteGame.setOnClickListener(this);
        galideshwar.setOnClickListener(this::onClick);
        front_market = view.findViewById(R.id.front_market);
        txtWalletBalance=view.findViewById(R.id.txtWalletBalance);

        userNamee=view.findViewById(R.id.userNamee);
        userMobileNumber=view.findViewById(R.id.userMobileNumber);

        paddingUserTextView = view.findViewById(R.id.paddingUserText);
        linear_layoutWhatsapp = view.findViewById(R.id.linear_layoutWhatsapp);
        chatWhatsappNumber = view.findViewById(R.id.chatWhatsappNumber);
        dailPhoneNumberLinearLayout = view.findViewById(R.id.dailPhoneNumberLinearLayout);
        dailNumber = view.findViewById(R.id.dailNumber);
        txt_hometitle1 = view.findViewById(R.id.txt_hometitle1);
        txt_hometitle2 = view.findViewById(R.id.txt_hometitle2);
        swaipRefreshMethod();
        userNamee.setText(HomePageActivity.name);
        userMobileNumber.setText(HomePageActivity.mobile);

        btn_starline2 = view.findViewById(R.id.btn_starline2);
        btn_starline2.setOnClickListener(this);

        btn_starline3 = view.findViewById(R.id.btn_starline3);
        btn_starline3.setOnClickListener(this);

        noteViewModel.getmAllMarketList().observe(getActivity(), new Observer<List<MarketDetailsListTable>>() {
            @Override
            public void onChanged(List<MarketDetailsListTable> marketDetailsListTables) {
                if (marketDetailsListTables != null) {
                    if (marketDetailsListTables.size() > 0)
                    {
                        marketList = marketDetailsListTables.get(0).getMarketListModels();
                        adapter.setData(marketList);

                    }
                }
            }
        });

        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.getReferEarnDetail().observe(getActivity(), new Observer<List<ReferDetailModel>>() {
            @Override
            public void onChanged(List<ReferDetailModel> referDetailModels) {

            }
        });

         fab = view.findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent    intent=new Intent(getActivity(), ChatActivity.class);
                startActivity(intent);
            }
        });

    }

    public void serRecycleView()
    {
        llm = new LinearLayoutManager(getContext());
        marketListRecycler.setLayoutManager(llm);
        adapter = new MarketListAdapter(getContext(), marketList, onClickListener,memberStatus);
        marketListRecycler.setAdapter(adapter);

    }


    @Override
    public void onClick(View v)
    {
        if (v.getId() == R.id.game_list_linear_layout)
        {
            position = (Integer) v.getTag();
            marketId = String.valueOf(marketList.get(position).getMarketId());
            marketName = String.valueOf(marketList.get(position).getMarketName());
            marketStatus = String.valueOf(marketList.get(position).getMarketActiveStatus());
            if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("active"))
            {
                Intent intent = new Intent(context, GameCategoriesActivity.class);
                intent.putExtra("marketStatus", marketStatus);
                intent.putExtra("marketId", marketId);
                intent.putExtra("marketName", marketName);
                context.startActivity(intent);
            }
            else if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("Close"))
            {
                View view = (View) v.getTag(R.integer.game_list_recycler_position);
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.shake));
                Vibrator vibrator = (Vibrator) getActivity().getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(500);
                Toast.makeText(getActivity(), getString(R.string.market_closed), Toast.LENGTH_SHORT).show();
            }
            else if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("Betting"))
            {
                View view = (View) v.getTag(R.integer.game_list_recycler_position);
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.shake));
                Vibrator vibrator = (Vibrator) getActivity().getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(500);
                Toast.makeText(getActivity(), getString(R.string.betting_closed), Toast.LENGTH_SHORT).show();
            }
        }
        else if (v.getId() == R.id.roulatteGame)
        {

                if(HomePageActivity.member_status.equalsIgnoreCase("pending"))
                {
                   Toast.makeText(getActivity(),adminDetaisModels.get(0).getPending_account_message(),Toast.LENGTH_LONG).show();
                }
                else
                {
                    Intent intent = new Intent(getActivity(), PlayGaliDeshawarActivity.class);
                    startActivity(intent);
                }
        }
        else if (v.getId() == R.id.startLineLayout)
        {
            if(HomePageActivity.member_status.equalsIgnoreCase("pending"))
            {
                showToast(adminDetaisModels.get(0).getPending_account_message());            }
            else
            {
                Intent intent = new Intent(getActivity(), StarLineMarketActivity.class);
                intent.putExtra("MarketType","starline_market");
                startActivity(intent);
            }

        }
        else if (v.getId() == R.id.btn_starline2)
        {
            if (HomePageActivity.member_status.equalsIgnoreCase("pending")) {
                showToast(adminDetaisModels.get(0).getPending_account_message());
            } else {
                Intent intent = new Intent(getActivity(), StarLineMarketActivity.class);
                intent.putExtra("MarketType","starline_market_one");
                startActivity(intent);
            }

        }

        else if (v.getId() == R.id.btn_starline3)
        {
            if (HomePageActivity.member_status.equalsIgnoreCase("pending"))
            {
                showToast(adminDetaisModels.get(0).getPending_account_message());
            }
            else
            {
                Intent intent = new Intent(getActivity(), StarLineMarketActivity.class);
                intent.putExtra("MarketType","starline_market_two");
                startActivity(intent);
            }
        }
        else if (v.getId() == R.id.img_graph)
        {
            position = (Integer) v.getTag();
            marketId = String.valueOf(marketList.get(position).getMarketId());
            String activeStatus = String.valueOf(marketList.get(position).getMarketActiveStatus());
            if (activeStatus.equalsIgnoreCase("active")) {
                Intent intent = new Intent(getActivity(), MarketChartListActivity.class);
                intent.putExtra("MarketId", marketId);
                startActivity(intent);
            } else {
                View view = (View) v.getTag(R.integer.game_list_recycler_position);
                if (view != null) {
                    view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.shake));
                }
                Vibrator vibrator = (Vibrator) getActivity().getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(500);
                Toast.makeText(getActivity(), "Market is Closed", Toast.LENGTH_SHORT).show();
            }
        }
        else if (v.getId() == R.id.galideshwar)
        {
            if(HomePageActivity.member_status.equalsIgnoreCase("pending"))
            {
                showToast(adminDetaisModels.get(0).getPending_account_message());
            }
            else
            {
                Intent intent = new Intent(getActivity(), PlayGaliDeshawarActivity.class);
                startActivity(intent);
            }
        }
        else  if(v.getId() == R.id.layout_addpoint)
        {

            if(HomePageActivity.member_status.equalsIgnoreCase("pending"))
            {
                Toast.makeText(getActivity(),adminDetaisModels.get(0).getPending_account_message(),Toast.LENGTH_LONG).show();
            }
            else
            {
                Intent intent = new Intent(getActivity(), WalletPageActivity.class);
                startActivity(intent);
            }

        }else  if(v.getId() == R.id.layoutTelegram)
        {
            getTelegram();
        }
    }

    void getTelegram(){

        try {
            Intent telegramIntent = new Intent(Intent.ACTION_VIEW);
            telegramIntent.setData(Uri.parse("https://telegram.me/"+telegramid));
            startActivity(telegramIntent);
        }
        catch (Exception e)
        {
            Toast.makeText(getActivity(), getString(R.string.telegram_not_installed), Toast.LENGTH_SHORT).show();
        }
    }
    public void dail() {
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("AppData",0);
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

    public void chat()
    {
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("AppData1",0);
        chatWhatsappNumber.setText(whatsappNumber);
        linear_layoutWhatsapp.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                try {
                    String toNum = "+91" + whatsappNumber;
//                    String toNum = "+91" + "0000000000";
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse("http://api.whatsapp.com/send?phone=" + toNum));
                    startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), getString(R.string.whatsapp_not_installed), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }


    public void showToast(String message)
    {
        Toast.makeText(getActivity(),message , Toast.LENGTH_LONG).show();

    }


    public void mutablelivedata()
    {
        mainViewModel.fetchSavePaymentList().observe(getActivity(), new Observer<List<PaymentDetailsModel>>() {
            @Override
            public void onChanged(List<PaymentDetailsModel> paymentDetailsModels) {
                if (paymentDetailsModels != null) {
                    if (paymentDetailsModels.size() > 0) {
                        list1 = paymentDetailsModels;
                        paytmNumberString = paymentDetailsModels.get(0).getPaytmNum();
                        googlePayNumString = paymentDetailsModels.get(0).getGooglePayNum();
                        phonePeNumString = paymentDetailsModels.get(0).getPhonePayNum();
                        //member bank account account details
                        accountHolderNameString = paymentDetailsModels.get(0).getAccountHolderName();
                        accountNumberString = paymentDetailsModels.get(0).getAccountNum();
                        ifscCodeString = paymentDetailsModels.get(0).getIfscCode();
                        bankNameString = paymentDetailsModels.get(0).getBankName();
                        branchAddressString = paymentDetailsModels.get(0).getBranchName();
                    }
                }
            }
        });

        mainViewModel.getAdminDetailsall().observe(getActivity(), new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels1) {
                if(adminDetaisModels1!=null)
                {
                    if(adminDetaisModels1.size()>0)
                    {
                        adminDetaisModels=adminDetaisModels1;
                        txt_hometitle2.setSelected(true);
                        txt_hometitle1.setText(adminDetaisModels.get(0).getHome_title_message1());
                        mobileNum=adminDetaisModels1.get(0).getMobile();
                        whatsappNumber=adminDetaisModels1.get(0).getWhatsappNumber();
                        telegramid=adminDetaisModels.get(0).getTelegram_id();
                        txt_gamename.setText(adminDetaisModels1.get(0).getGamename().toUpperCase());
                        // Left bottom button → Add Funds
                        gamename2.setText(getString(R.string.home_add_funds));
                        // Right bottom button → Kolkata Fatafat
                        String game3Text = adminDetaisModels1.get(0).getGamename3().toUpperCase();
                        if (game3Text.contains("MUMBAI")) {
                            game3Text = "KOLKATA FATAFAT";
                        } else if (game3Text.contains("FF")) {
                            game3Text = game3Text.replace("FF", "FATAFAT");
                        }
                        gamename3.setText(game3Text);
                        if (HomePageActivity.member_status.equalsIgnoreCase("pending"))
                        {
                            txt_hometitle2.setText(adminDetaisModels.get(0).getPending_account_message());
                        }
                        else if (HomePageActivity.member_status.equalsIgnoreCase("Active"))
                        {
                            txt_hometitle2.setText(adminDetaisModels.get(0).getHome_title_message2());
//                            txt_hometitle2.setText(" KMB Games is one of the most trusted app in india....");
                        }
                        txt_hometitle2.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    }
                }
            }
        });
        mainViewModel.getMarketlistmodel().observe(getActivity(), new Observer<List<MarketListModel>>() {

            @Override
            public void onChanged(List<MarketListModel> marketListModels)

            {
try {
    progressBar.hideDiaolg();
}
catch (Exception e)
{

}

                if(marketListModels!=null)

                {
                    if(marketListModels.size()>0)
                    {

                        marketList = marketListModels;
                        marketId = marketList.get(0).getMarketId();
                        AsyncTask.execute(new Runnable() {
                            @Override
                            public void run() {

                                MarketDetailsListTable marketDetailsListTable = new MarketDetailsListTable(marketListModels);
                                noteViewModel.InsertMarketDetailListTable(marketDetailsListTable);
                            }
                        });
                    }
                }
            }
        });

        mainViewModel.getwalletbalance().observe(getActivity(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                if(s!=null)
                {
                    txtWalletBalance.setText(getString(R.string.available_points, s));
                }
            }
        });


    }


    public void setSliderimages()
    {
        imageModelArrayList.add(new BannerModel(R.drawable.slider));
        imageModelArrayList.add(new BannerModel(R.drawable.slider_two));
        imageModelArrayList.add(new BannerModel(R.drawable.slider_three));
        sliderAdapterExample.renewItems(imageModelArrayList);

    }

    private void swaipRefreshMethod()
    {
        homePageSwipe.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh()
            {
                progressBar.showDialog();
                homePageSwipe.setRefreshing(false);
                FetchDataRepository.getAdminDetails();
                FetchDataRepository.getAdminDetailsall();
                FetchDataRepository.getMemberDetail();
                FetchDataRepository.marketListModel();
                FetchDataRepository.getsliderimages();
                FetchDataRepository.profileDetails();
            }
        });
    }

    @Override
    public void onPause()
    {
        super.onPause();
        try
        {
            if(homePageSwipe != null)
            {
                homePageSwipe.setRefreshing(false);
                homePageSwipe.setEnabled(false);
            }
        }
        catch (Exception ignored) { }
        try { if (progressBar != null) progressBar.hideDiaolg(); } catch (Exception ignored) { }
    }

    @Override
    public void onResume()
    {
        super.onResume();
        try
        {
            if(homePageSwipe != null)
            {
                homePageSwipe.setEnabled(true);
            }
        }
        catch (Exception ignored) { }
    }

    @Override
    public void onDestroyView()
    {
        try
        {
            if(homePageSwipe != null)
            {
                homePageSwipe.setOnRefreshListener(null);
                homePageSwipe.setRefreshing(false);
            }
        }
        catch (Exception ignored) { }
        try { if (progressBar != null) progressBar.hideDiaolg(); } catch (Exception ignored) { }
        super.onDestroyView();
    }
}*/

package com.kolkataffplayResultAp.NavigationPackage;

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
import com.kolkataffplayResultAp.Activity.GameCategoriesActivity;
import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.Activity.MarketChartListActivity;
import com.kolkataffplayResultAp.Activity.PlayGaliDeshawarActivity;
import com.kolkataffplayResultAp.Activity.StarLineMarketActivity;
import com.kolkataffplayResultAp.Activity.WalletPageActivity;
import com.kolkataffplayResultAp.Activity.WalletReplaceActivity;
import com.kolkataffplayResultAp.AdapterClasses.MarketListAdapter;
import com.kolkataffplayResultAp.Chat.ChatActivity;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Models.AdminDetaisModel;
import com.kolkataffplayResultAp.Models.BannerModel;
import com.kolkataffplayResultAp.Models.MarketListModel;
import com.kolkataffplayResultAp.Models.PaymentDetailsModel;
import com.kolkataffplayResultAp.Models.ReferDetailModel;
import com.kolkataffplayResultAp.Models.TabGameList;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.Mvvm.FetchDataRepository;
import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.RoomDatabase.MarketDetailsListTable;
import com.kolkataffplayResultAp.RoomDatabase.RoomViewModel;
import android.widget.ViewFlipper;

import java.util.ArrayList;
import java.util.List;

import static android.content.Context.MODE_PRIVATE;

public class HomeFragment extends Fragment implements View.OnClickListener
{
    SwipeRefreshLayout homePageSwipe;
    public static List<MarketListModel> marketList = new ArrayList<>();
    public static LinearLayoutManager llm;
    public static MarketListAdapter adapter;
    public static RecyclerView marketListRecycler;
    public static ProgressBar progressBar;
    public static  int position;
    public static  LinearLayout roulatteGame;
    public static String status;
    public static View view;
    public static int count = 30;
    public static TextView timer,txtWalletBalance,btnAddPoint;
    public static  View.OnClickListener onClickListener;
    LinearLayout linear_layoutWhatsapp;
    RelativeLayout dailPhoneNumberLinearLayout;
    LinearLayout startLineLayout;
    public static  TextView chatWhatsappNumber;
    public static  TextView dailNumber;
    public static  String whatsappNumber,mobileNum;
    public static Context context;
    public static TextView txt_hometitle2;
    public static TextView txt_hometitle1; // Changed from RainbowTextView
    public static String titleString,subTitleString;
    public static String marketId, marketName, marketStatus;
    public static RoomViewModel noteViewModel;
    public static String paytmNumberString, googlePayNumString, phonePeNumString;
    public static String accountHolderNameString, accountNumberString, ifscCodeString,
            bankNameString, branchAddressString;
    public static List<PaymentDetailsModel> list1 = new ArrayList<>();
    public static LinearLayout front_market,galideshwar,btn_starline2;
    public static String memberId;
    public static  List<TabGameList> list = new ArrayList<>();
    public static  String memberStatus;
    public static TextView paddingUserTextView,userNamee,userMobileNumber;
    LinearLayout layout_addpoint;
    DataViewModel mainViewModel;
    ViewFlipper imageSlideshow; // Changed from SliderView
    public List<BannerModel> imageModelArrayList = new ArrayList<>();
    public List<AdminDetaisModel> adminDetaisModels = new ArrayList<>();
    FloatingActionButton fab;
    public String telegramid;
    LinearLayout layoutTelegram;
    TextView txt_gamename,gamename2,gamename3;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_home, container, false);
        onClickListener = this;
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        memberStatus = sharedPreferences.getString("CustomerStatus", "");
        progressBar = new ProgressBar(getActivity());
        context = getActivity();
        init();
        txtWalletBalance.setText("Available Funds : ₹"+HomePageActivity.wallet_amt);
        serRecycleView();
        mutablelivedata();
//        roomdatabase();
        dail();
        chat();
        txt_hometitle1.setSelected(true);
        if(HomePageActivity.member_status.equalsIgnoreCase("Active"))
        {
            txt_hometitle2.setVisibility(View.VISIBLE);
            startLineLayout.setVisibility(View.VISIBLE);
            galideshwar.setVisibility(View.VISIBLE);
            layout_addpoint.setVisibility(View.VISIBLE);
            fab.setVisibility(View.GONE);
            btn_starline2.setVisibility(View.VISIBLE);
            btnAddPoint.setVisibility(View.VISIBLE);

        }
        else
        {
            txt_hometitle2.setVisibility(View.GONE);
            startLineLayout.setVisibility(View.GONE);
            galideshwar.setVisibility(View.VISIBLE);
            layout_addpoint.setVisibility(View.GONE);
            fab.setVisibility(View.GONE);
            btnAddPoint.setVisibility(View.GONE);
            btn_starline2.setVisibility(View.GONE);
        }
        
        // Setup marquee text after view is fully created
        setupMarqueeText();
        
        // Start blinking animation for Add Funds button
        startAddFundsBlinkingAnimation();
        
        return view;
    }

    public void init()
    {
        // Initialize ImageSlideshow
        imageSlideshow = view.findViewById(R.id.imageSlider);
        setupImageSlider();

        HomePageActivity.isHomeFragment = true;
        layoutTelegram= view.findViewById(R.id.layoutTelegram);
        layoutTelegram.setOnClickListener(this);
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
        marketListRecycler = view.findViewById(R.id.marketListRecycler);
        roulatteGame = view.findViewById(R.id.roulatteGame);
        startLineLayout = view.findViewById(R.id.startLineLayout);
        galideshwar = view.findViewById(R.id.galideshwar);
        layout_addpoint= view.findViewById(R.id.layout_addpoint);
        paddingUserTextView= view.findViewById(R.id.paddingUserText);
        homePageSwipe = view.findViewById(R.id.homePageSwipe);
        txt_gamename= view.findViewById(R.id.txt_gamename);
        gamename2= view.findViewById(R.id.gamename2);
        gamename3= view.findViewById(R.id.gamename3);
        layout_addpoint.setOnClickListener(this);
        startLineLayout.setOnClickListener(this);

        btnAddPoint= view.findViewById(R.id.btnAddPoint);
        btnAddPoint.setOnClickListener(this);

        roulatteGame.setOnClickListener(this);
        galideshwar.setOnClickListener(this::onClick);
        front_market = view.findViewById(R.id.front_market);
        txtWalletBalance=view.findViewById(R.id.txtWalletBalance);

        userNamee=view.findViewById(R.id.userNamee);
        userMobileNumber=view.findViewById(R.id.userMobileNumber);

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

        noteViewModel.getmAllMarketList().observe(getActivity(), new Observer<List<MarketDetailsListTable>>() {
            @Override
            public void onChanged(List<MarketDetailsListTable> marketDetailsListTables) {
                if (marketDetailsListTables != null) {
                    if (marketDetailsListTables.size() > 0)
                    {
                        marketList = marketDetailsListTables.get(0).getMarketListModels();
                        adapter.setData(marketList);

                    }
                }
            }
        });

        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.getReferEarnDetail().observe(getActivity(), new Observer<List<ReferDetailModel>>() {
            @Override
            public void onChanged(List<ReferDetailModel> referDetailModels) {

            }
        });

        fab = view.findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent    intent=new Intent(getActivity(), ChatActivity.class);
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
                Color.parseColor("#9400D3")  // Violet
        };

        Shader textShader = new LinearGradient(
                0, 0,
                textView.getPaint().measureText(textView.getText().toString()), 0,
                colors, null,
                Shader.TileMode.CLAMP
        );

        textView.getPaint().setShader(textShader);
    }

    public void serRecycleView()
    {
        llm = new LinearLayoutManager(getContext());
        marketListRecycler.setLayoutManager(llm);
        adapter = new MarketListAdapter(getContext(), marketList, onClickListener,memberStatus);
        marketListRecycler.setAdapter(adapter);
    }

    @Override
    public void onClick(View v)
    {
        if (v.getId() == R.id.game_list_linear_layout)
        {
            position = (Integer) v.getTag();
            marketId = String.valueOf(marketList.get(position).getMarketId());
            marketName = String.valueOf(marketList.get(position).getMarketName());
            marketStatus = String.valueOf(marketList.get(position).getMarketActiveStatus());
            if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("active"))
            {
                Intent intent = new Intent(context, GameCategoriesActivity.class);
                intent.putExtra("marketStatus", marketStatus);
                intent.putExtra("marketId", marketId);
                intent.putExtra("marketName", marketName);
                context.startActivity(intent);
            }
            else if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("Close"))
            {
                View view = (View) v.getTag(R.integer.game_list_recycler_position);
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.shake));
                Vibrator vibrator = (Vibrator) getActivity().getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(500);
                Toast.makeText(getActivity(), "Market is Closed", Toast.LENGTH_SHORT).show();
            }
            else if (marketList.get(position).getMarketActiveStatus().equalsIgnoreCase("Betting"))
            {
                View view = (View) v.getTag(R.integer.game_list_recycler_position);
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.shake));
                Vibrator vibrator = (Vibrator) getActivity().getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(500);
                Toast.makeText(getActivity(), "Betting Closed", Toast.LENGTH_SHORT).show();
            }
        }
        else if (v.getId() == R.id.roulatteGame)
        {
            if(HomePageActivity.member_status.equalsIgnoreCase("pending"))
            {
                Toast.makeText(getActivity(),adminDetaisModels.get(0).getPending_account_message(),Toast.LENGTH_LONG).show();
            }
            else
            {
                Intent intent = new Intent(getActivity(), PlayGaliDeshawarActivity.class);
                startActivity(intent);
            }
        }
        else if (v.getId() == R.id.startLineLayout)
        {
            if(HomePageActivity.member_status.equalsIgnoreCase("pending"))
            {
                showToast(adminDetaisModels.get(0).getPending_account_message());
            }
            else
            {
                Intent intent = new Intent(getActivity(), StarLineMarketActivity.class);
                intent.putExtra("MarketType","starline_market");
                startActivity(intent);
            }
        }
        else if (v.getId() == R.id.btn_starline2)
        {
            if (HomePageActivity.member_status.equalsIgnoreCase("pending")) {
                showToast(adminDetaisModels.get(0).getPending_account_message());
            } else {
                Intent intent = new Intent(getActivity(), StarLineMarketActivity.class);
                intent.putExtra("MarketType","starline_market_one");
                startActivity(intent);
            }
        }
        
        else if (v.getId() == R.id.img_graph)
        {
            position = (Integer) v.getTag();
            marketId = String.valueOf(marketList.get(position).getMarketId());
            Intent intent = new Intent(getActivity(), MarketChartListActivity.class);
            intent.putExtra("MarketId", marketId);
            startActivity(intent);
        }
        else if (v.getId() == R.id.galideshwar)
        {
            if(HomePageActivity.member_status.equalsIgnoreCase("pending"))
            {
                showToast(adminDetaisModels.get(0).getPending_account_message());
            }
            else
            {
                Intent intent = new Intent(getActivity(), PlayGaliDeshawarActivity.class);
                startActivity(intent);
            }
        }
        else if(v.getId() == R.id.layout_addpoint)
        {
            // Stop blinking animation when button is clicked
            if (layout_addpoint != null) {
                layout_addpoint.clearAnimation();
            }
            
            if(HomePageActivity.member_status.equalsIgnoreCase("pending"))
            {
                Toast.makeText(getActivity(),adminDetaisModels.get(0).getPending_account_message(),Toast.LENGTH_LONG).show();
            }
            else
            {
                Intent intent = new Intent(getActivity(), WalletReplaceActivity.class);
                intent.putExtra("typeId","1");
                startActivity(intent);
            }
        }
        else if(v.getId() == R.id.layoutTelegram)
        {
            getTelegram();
        }
        else if(v.getId() == R.id.btnAddPoint)
        {
            // Stop blinking animation when button is clicked
            if (layout_addpoint != null) {
                layout_addpoint.clearAnimation();
            }
            
            if(HomePageActivity.member_status.equalsIgnoreCase("pending"))
            {
                Toast.makeText(getActivity(),adminDetaisModels.get(0).getPending_account_message(),Toast.LENGTH_LONG).show();
            }
            else
            {
                Intent intent = new Intent(getActivity(), WalletReplaceActivity.class);
                intent.putExtra("typeId","1");
                startActivity(intent);
            }
        }
    }

    void getTelegram(){
        try {
            Intent telegramIntent = new Intent(Intent.ACTION_VIEW);
            telegramIntent.setData(Uri.parse("https://telegram.me/"+telegramid));
            startActivity(telegramIntent);
        }
        catch (Exception e)
        {
            Toast.makeText(getActivity(), "Telegram not Installed", Toast.LENGTH_SHORT).show();
        }
    }

    public void dail() {
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("AppData",0);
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

    public void chat()
    {
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("AppData1",0);
        chatWhatsappNumber.setText(whatsappNumber);
        linear_layoutWhatsapp.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                try {
                    String toNum = "+91" + whatsappNumber;
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse("http://api.whatsapp.com/send?phone=" + toNum));
                    startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "it may be dont have whatsapp application", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void showToast(String message)
    {
        Toast.makeText(getActivity(),message , Toast.LENGTH_LONG).show();
    }

    public void mutablelivedata()
    {
        mainViewModel.fetchSavePaymentList().observe(getActivity(), new Observer<List<PaymentDetailsModel>>() {
            @Override
            public void onChanged(List<PaymentDetailsModel> paymentDetailsModels) {
                if (paymentDetailsModels != null) {
                    if (paymentDetailsModels.size() > 0) {
                        list1 = paymentDetailsModels;
                        paytmNumberString = paymentDetailsModels.get(0).getPaytmNum();
                        googlePayNumString = paymentDetailsModels.get(0).getGooglePayNum();
                        phonePeNumString = paymentDetailsModels.get(0).getPhonePayNum();
                        //member bank account account details
                        accountHolderNameString = paymentDetailsModels.get(0).getAccountHolderName();
                        accountNumberString = paymentDetailsModels.get(0).getAccountNum();
                        ifscCodeString = paymentDetailsModels.get(0).getIfscCode();
                        bankNameString = paymentDetailsModels.get(0).getBankName();
                        branchAddressString = paymentDetailsModels.get(0).getBranchName();
                    }
                }
            }
        });

        mainViewModel.getAdminDetailsall().observe(getActivity(), new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels1) {
                if(adminDetaisModels1!=null)
                {
                    if(adminDetaisModels1.size()>0)
                    {
                        adminDetaisModels=adminDetaisModels1;
                        txt_hometitle2.setSelected(true);
                        txt_hometitle1.setText(adminDetaisModels.get(0).getHome_title_message1());
                        mobileNum=adminDetaisModels1.get(0).getMobile();
                        whatsappNumber=adminDetaisModels1.get(0).getWhatsappNumber();
                        telegramid=adminDetaisModels.get(0).getTelegram_id();
                        txt_gamename.setText(adminDetaisModels1.get(0).getGamename().toUpperCase());
                        // Force left bottom button to show "ADD FUNDS"
                        gamename2.setText(getString(R.string.home_add_funds));
                        // Force right bottom button to show "KOLKATA FATAFAT"
                        gamename3.setText(getString(R.string.home_kolkata_fatafat));

                        // Re-apply rainbow effect after text change
                        applyRainbowEffect(txt_hometitle1);

                        if (HomePageActivity.member_status.equalsIgnoreCase("pending"))
                        {
                            txt_hometitle2.setText(adminDetaisModels.get(0).getPending_account_message());
                        }
                        else if (HomePageActivity.member_status.equalsIgnoreCase("Active"))
                        {
                            txt_hometitle2.setText(adminDetaisModels.get(0).getHome_title_message2());
                        }
                        txt_hometitle2.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    }
                }
            }
        });

        mainViewModel.getMarketlistmodel().observe(getActivity(), new Observer<List<MarketListModel>>() {
            @Override
            public void onChanged(List<MarketListModel> marketListModels)
            {
                System.out.println("🔍 HomeFragment: Market data received - " + (marketListModels != null ? marketListModels.size() : "null"));
                
                try {
                    progressBar.hideDiaolg();
                }
                catch (Exception e)
                {
                    // Handle exception
                }

                if(marketListModels!=null)
                {
                    if(marketListModels.size()>0)
                    {
                        System.out.println("🔍 HomeFragment: Setting market list with " + marketListModels.size() + " items");
                        marketList = marketListModels;
                        marketId = marketList.get(0).getMarketId();
                        
                        // Update UI immediately
                        if (adapter != null) {
                            adapter.setData(marketList);
                            adapter.notifyDataSetChanged();
                        }
                        
                        AsyncTask.execute(new Runnable() {
                            @Override
                            public void run() {
                                MarketDetailsListTable marketDetailsListTable = new MarketDetailsListTable(marketListModels);
                                noteViewModel.InsertMarketDetailListTable(marketDetailsListTable);
                            }
                        });
                    } else {
                        System.out.println("❌ HomeFragment: Market list is empty");
                    }
                } else {
                    System.out.println("❌ HomeFragment: Market list is null");
                }
            }
        });

        mainViewModel.getwalletbalance().observe(getActivity(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                if(s!=null)
                {
                    txtWalletBalance.setText("Available Points :"+s);
                }
            }
        });
    }

    private void setupImageSlider() {
        // Add new Anna banner image to ViewFlipper
        int[] images = {R.drawable.anna_banner};

        for (int image : images) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(image);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 
                ViewGroup.LayoutParams.MATCH_PARENT));
            imageSlideshow.addView(imageView);
        }

        // Auto flip disabled - static display
        // imageSlideshow.setFlipInterval(3000);
        // imageSlideshow.startFlipping();

        // Add animations
        // imageSlideshow.setInAnimation(getContext(), android.R.anim.slide_in_left);
        // imageSlideshow.setOutAnimation(getContext(), android.R.anim.slide_out_right);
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

    private void swaipRefreshMethod()
    {
        homePageSwipe.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh()
            {
                progressBar.showDialog();
                homePageSwipe.setRefreshing(false);
                FetchDataRepository.getAdminDetails();
                FetchDataRepository.getAdminDetailsall();
                FetchDataRepository.getMemberDetail();
                FetchDataRepository.marketListModel();
                FetchDataRepository.getsliderimages();
                FetchDataRepository.profileDetails();
            }
        });
    }}
