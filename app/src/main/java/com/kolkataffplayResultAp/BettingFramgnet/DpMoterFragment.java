package com.kolkataffplayResultAp.BettingFramgnet;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.kolkataffplayResultAp.R;


public class DpMoterFragment extends Fragment {
    String marketId, gameId, gameChoiceId, marketName, marketStatus;

    public DpMoterFragment(String marketId, String gameId, String gameChoiceId, String marketName, String marketStatus) {
        this.marketId = marketId;
        this.gameId = gameId;
        this.gameChoiceId = gameChoiceId;
        this.marketName = marketName;
        this.marketStatus = marketStatus;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_dp_moter, container, false);
    }
}
