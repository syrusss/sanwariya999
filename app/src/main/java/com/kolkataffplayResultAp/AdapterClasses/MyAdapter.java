package com.kolkataffplayResultAp.AdapterClasses;

import android.content.Context;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.kolkataffplayResultAp.Models.TabGameList;
import com.kolkataffplayResultAp.TabFragments.CategoriesGameFragment;
import com.kolkataffplayResultAp.TabFragments.JantariFragment;
import com.kolkataffplayResultAp.TabFragments.OpenGameFragment;

import java.util.ArrayList;
import java.util.List;


public class MyAdapter extends FragmentPagerAdapter {

    private Context myContext;
    int totalTabs;
    List<TabGameList> list = new ArrayList<>();
    String marketId;
    String gameId = "";
    String marketName = "";
    String marketStatus = "";

    public MyAdapter(Context context, FragmentManager fm, int totalTabs, List<TabGameList> list, String marketId, String marketName, String marketStatus) {
        super(fm);
        myContext = context;
        this.totalTabs = totalTabs;
        this.list = list;
        this.marketId = marketId;
        this.marketName = marketName;
        this.marketStatus= marketStatus;
    }


    @Override
    public Fragment getItem(int position) {
        gameId = list.get(position).getMarket_game_id();
        if (gameId.equalsIgnoreCase("1")) {
            CategoriesGameFragment categoriesGameFragment = new CategoriesGameFragment(marketId, list.get(position).getMarket_game_id(), marketName, marketStatus);
            return categoriesGameFragment;
        } if (gameId.equalsIgnoreCase("2")) {
            OpenGameFragment openGameFragment = new OpenGameFragment(marketId, list.get(position).getMarket_game_id(), marketName, marketStatus);
            return openGameFragment;
        } else if (gameId.equalsIgnoreCase("3") || gameId.equalsIgnoreCase("4")) {
            JantariFragment jantariFragment = new JantariFragment(marketId, list.get(position).getMarket_game_id(), marketName, marketStatus);
            return jantariFragment;
        }

        return null;
    }

    @Override
    public int getCount() {
        return totalTabs;
    }


    @Override
    public CharSequence getPageTitle(int position) {
        String title = null;
        if (position == 0)
            title = list.get(position).getTab_game_name();
        else if (position == 1)
            title = list.get(position).getTab_game_name();
        else if (position == 2)
            title = list.get(position).getTab_game_name();
        return title;


    }
}
