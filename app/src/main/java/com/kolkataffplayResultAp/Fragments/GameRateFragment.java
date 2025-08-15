package com.kolkataffplayResultAp.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.AdapterClasses.GameRateAdapter;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.GameRateModel;
import com.kolkataffplayResultAp.R;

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
