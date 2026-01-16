package com.sanwariya999.Fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.Activity.StarLineMarketActivity;
import com.sanwariya999.AdapterClasses.GameRateAdapter;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.GameRateModel;
import com.sanwariya999.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GameRateFragment extends Fragment {
    View view;
    List<GameRateModel> list = new ArrayList<>();
    RecyclerView recyclerViewRateList;
    String status;
    LinearLayoutManager llm;
    GameRateAdapter adapter;
    ProgressBar progressBar;
  LinearLayout layout;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_game_rate, container, false);
        init();
        return view;
    }

    private void init() {
        HomePageActivity.isHomeFragment = false;
        recyclerViewRateList = view.findViewById(R.id.recyclerViewRateList);
        layout= view.findViewById(R.id.layout);
        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
        
        // Setup Play Starline card click listener
        CardView cardPlayStarline = view.findViewById(R.id.cardPlayStarline);
        if (cardPlayStarline != null) {
            cardPlayStarline.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (HomePageActivity.member_status != null && HomePageActivity.member_status.equalsIgnoreCase("pending")) {
                        Toast.makeText(getContext(), "Your account is pending. Please contact support.", Toast.LENGTH_SHORT).show();
                    } else {
                        Intent intent = new Intent(getActivity(), StarLineMarketActivity.class);
                        intent.putExtra("MarketType", "starline_market");
                        intent.putExtra("fromGameRate", true);
                        startActivity(intent);
                    }
                }
            });
        }
        
        // Setup Play Jackpot card click listener
        CardView cardPlayJackpot = view.findViewById(R.id.cardPlayJackpot);
        if (cardPlayJackpot != null) {
            cardPlayJackpot.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (HomePageActivity.member_status != null && HomePageActivity.member_status.equalsIgnoreCase("pending")) {
                        Toast.makeText(getContext(), "Your account is pending. Please contact support.", Toast.LENGTH_SHORT).show();
                    } else {
                        Intent intent = new Intent(getActivity(), StarLineMarketActivity.class);
                        intent.putExtra("MarketType", "starline_market_one");
                        intent.putExtra("fromGameRate", true);
                        startActivity(intent);
                    }
                }
            });
        }
        
        progressBar = new ProgressBar(getActivity());
        gameRate();
    }

    private void gameRate() {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getGameRateList();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        list = response.body().getGameRateList();
                        llm = new LinearLayoutManager(getContext());
                        recyclerViewRateList.setLayoutManager(llm);
                        adapter = new GameRateAdapter(list, getContext());
                        recyclerViewRateList.setHasFixedSize(true);
                        recyclerViewRateList.setLayoutManager(new GridLayoutManager(getActivity(),2));
                        recyclerViewRateList.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(getContext(), "No Any List", Toast.LENGTH_SHORT).show();
                    }
                }
                progressBar.hideDiaolg();
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
            }
        });
    }
}

