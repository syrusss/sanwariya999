package com.kolkataffplayResultAp.TabFragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.kolkataffplayResultAp.R;

public class NoGamesFragment extends Fragment {
    
    private String marketName;
    
    public NoGamesFragment() {
        // Required empty public constructor
    }
    
    public NoGamesFragment(String marketName) {
        this.marketName = marketName;
    }
    
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_no_games, container, false);
        
        TextView messageText = view.findViewById(R.id.noGamesMessage);
        if (marketName != null) {
            messageText.setText("No games are currently available for " + marketName + " market.\n\nPlease try another market or check back later.");
        } else {
            messageText.setText("No games are currently available for this market.\n\nPlease try another market or check back later.");
        }
        
        return view;
    }
}
