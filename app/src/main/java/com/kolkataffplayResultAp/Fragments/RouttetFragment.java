package com.kolkataffplayResultAp.Fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Activity.BettingRouletteActivity;
import com.kolkataffplayResultAp.Activity.RouletteTransactionHistoryActivity;
import com.kolkataffplayResultAp.Activity.RouletteWinnigNumberHistory;
import com.kolkataffplayResultAp.AdapterClasses.RouttetGameAdapter;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.ProfileDetailsModal;
import com.kolkataffplayResultAp.Models.RouttetGameModel;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.RoomDatabase.ProfileDetailListTable;
import com.kolkataffplayResultAp.RoomDatabase.RoomViewModel;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RouttetFragment extends Fragment implements View.OnClickListener{

    View view;
    RecyclerView recyclerView;
    LinearLayoutManager llm;
    List<RouttetGameModel> list = new ArrayList<>();
    RouttetGameAdapter adapter;
    ProgressBar progressBar;
    String status;
    View.OnClickListener onClickListener;
    int position;
    TextView rouletteWinningNumber;
    String batOpenTime,batCloseTime,duration;
    TextView historyRouletteBid;
    DataViewModel mainViewModel;
    private RoomViewModel noteViewModel;
    public static TextView wallet_balanceToolbar;
    TextView toolbarTitle;
    public RouttetFragment()
    {

    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_routtet, container, false);
        init();
        mutablelivedata();

        return view;
    }
    public void init()
    {
        Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        //in this backpres
        toolbar.setNavigationIcon(R.drawable.ic_baseline_arrow_back_24);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        toolbarTitle = toolbar.findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("Roulette Game");
        noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);

        onClickListener=this::onClick;
        progressBar = new ProgressBar(getActivity());
        recyclerView = view.findViewById(R.id.routtetRecyclerView);
        historyRouletteBid = view.findViewById(R.id.historyRouletteBid);
        rouletteWinningNumber = view.findViewById(R.id.rouletteWinningNumber);
        historyRouletteBid.setOnClickListener(this);
        rouletteWinningNumber.setOnClickListener(this);

        getGameList();
    }

    private void getGameList() {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getRouttetGameList();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    progressBar.hideDiaolg();
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        list = response.body().getRouttetGameList();
                        llm = new LinearLayoutManager(getContext());
                        recyclerView.setLayoutManager(llm);
                        adapter = new RouttetGameAdapter(getContext(), list,onClickListener);
                        recyclerView.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(getContext(), "List Can't Fetch", Toast.LENGTH_SHORT).show();
                    }
                }
            }
            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
            }
        });

    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.routtetTopLayout) {
            position = (Integer) v.getTag();
            batOpenTime = String.valueOf(list.get(position).getGameOpenTime());
            batCloseTime = String.valueOf(list.get(position).getGameCloseTime());
            duration = String.valueOf(list.get(position).getDuration());
            String  gamdid = String.valueOf(list.get(position).getGameid());
            if (list.get(position).getGameActiveStatus().equalsIgnoreCase("Active")) {
                Intent intent = new Intent(getActivity(), BettingRouletteActivity.class);
                intent.putExtra("batOpenTime",batOpenTime);
                intent.putExtra("batCloseTime",batCloseTime);
                intent.putExtra("duration",duration);
                intent.putExtra("gamdid",gamdid);

                startActivity(intent);
                //TODO go next Activity
            } else if (list.get(position).getGameActiveStatus().equalsIgnoreCase("Close")) {
                Toast.makeText(getContext(), "Betting Open Coming Soon Please Wait", Toast.LENGTH_LONG).show();
                //Todo set message close game
            } else if (list.get(position).getGameActiveStatus().equalsIgnoreCase("Removed")) {
                //Todo game removed by status removed
            }
        }
        else if (v.getId() == R.id.rouletteWinningNumber){
            Intent intent = new Intent(getActivity(), RouletteWinnigNumberHistory.class);
            startActivity(intent);
        }

        else if (v.getId() == R.id.historyRouletteBid){
            Intent intent = new Intent(getActivity(), RouletteTransactionHistoryActivity.class);
            startActivity(intent);
        }
    }

 public void mutablelivedata() {
    mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);

    mainViewModel.profileDetails().observe(getViewLifecycleOwner(), new Observer<List<ProfileDetailsModal>>() {
        @Override
        public void onChanged(List<ProfileDetailsModal> profileDetailsModals) {
            if (profileDetailsModals != null && profileDetailsModals.size() > 0) {
                ProfileDetailListTable profileDetailListTable = new ProfileDetailListTable(profileDetailsModals);
                noteViewModel.InsertProfileDetailList(profileDetailListTable);
            }
        }
    });

    mainViewModel.getwalletbalance().observe(getViewLifecycleOwner(), new Observer<String>() {
        @Override
        public void onChanged(String s) {
            if (s != null) {
                wallet_balanceToolbar.setText("\u20B9" + s);
            }
        }
    });
}





}
