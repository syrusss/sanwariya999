package com.kolkataffplayResultAp.NavigationPackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.AdapterClasses.TransectionHistoryAdapter;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Models.TransectionHistoryModel;
import com.kolkataffplayResultAp.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;
public class TransectionHistory extends Fragment {
    RecyclerView recyclerView;
    TransectionHistoryAdapter adapter;
    LinearLayoutManager llm;
    List<TransectionHistoryModel> list = new ArrayList<>();
    ProgressBar progressBar;
    String status;
    TransectionHistoryModel model;



    String memberId;
    View view;
    RelativeLayout layout;
    TextView txt;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_transection_history, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        init();
        return view;

    }

    private void init()
    {
        HomePageActivity.isHomeFragment = false;
        progressBar = new ProgressBar(getActivity());
        recyclerView = view.findViewById(R.id.transectionHistoryRecycler);
        getListWinningHistory();
        txt = view.findViewById(R.id.txt_history);
        layout=view.findViewById(R.id.layout);
        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
    }

    private void getListWinningHistory()
    {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.GetTransactionHistory(memberId);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()){
                    progressBar.hideDiaolg();
                    status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")){
                        list = response.body().getTransectionHistoryList();
                        llm = new LinearLayoutManager(getContext());
                        recyclerView.setLayoutManager(llm);
                        adapter = new TransectionHistoryAdapter(getContext(),list);
                        recyclerView.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                    }
                    else {
                        txt.setText(getString(R.string.msg_no_any_transactions));
                        txt.setVisibility(View.VISIBLE);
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
}
