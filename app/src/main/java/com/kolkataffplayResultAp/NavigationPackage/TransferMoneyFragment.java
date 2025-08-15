package com.kolkataffplayResultAp.NavigationPackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.AdminDetaisModel;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;

public class TransferMoneyFragment extends Fragment implements View.OnClickListener {

    View view;
    EditText transferMobileEdt, transferPonitsEdt;
    String mobileNumString, pointString;
    TextView transferPointsBtn;
    String memberId;
    ProgressBar progressBar;
    RelativeLayout parentRelativeLayout;
    RelativeLayout transferMonyMainLayout,layout;
    AppCompatButton transferOkay;
    DataViewModel mainViewModel;
    int minimumtransferamount=0,maximumtransferamount=0;
    TextView txt_minamount;
    String transferstatus="";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_transfer_money, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        progressBar = new ProgressBar(getActivity());

        parentRelativeLayout = view.findViewById(R.id.parentRelativeLayoutTransnfer);
        transferOkay = view.findViewById(R.id.succesBtnTransfer);
        transferOkay.setOnClickListener(this);
        mutablelivedata();
        init();

        return view;
    }

    private void init()
    {
        HomePageActivity.isHomeFragment = false;
        transferMobileEdt = view.findViewById(R.id.transferMobileEdt);
        txt_minamount = view.findViewById(R.id.txt_minamount);
        transferPonitsEdt = view.findViewById(R.id.transferPonitsEdt);
        transferPointsBtn = view.findViewById(R.id.transferPointsBtn);
        transferMonyMainLayout = view.findViewById(R.id.transferMonyMainLayout);
        layout = view.findViewById(R.id.layout);
        layout.setOnClickListener(this);
        transferPointsBtn.setOnClickListener(this);
    }


    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        mainViewModel.getAdminDetailsall().observe(getActivity(), new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels)
            {
                if(adminDetaisModels!=null)
                {
                    if(adminDetaisModels.size()>0)
                    {
                        try
                        {
                            minimumtransferamount=Integer.parseInt(adminDetaisModels.get(0).getMinimum_transfer());
                            maximumtransferamount=Integer.parseInt(adminDetaisModels.get(0).getMaximum_transfer());
                            txt_minamount.setText("Minimum Deposit Amount \u20B9"+minimumtransferamount);

                        }
                        catch (Exception e)
                        {

                        }
                    }
                }
            }
        });

    }

    @Override
    public void onClick(View v)
    {
        if (v.getId() == R.id.transferPointsBtn) {
             if(HomePageActivity.transferstatus.equalsIgnoreCase("Active"))
             {
                 transferPoints();
             }
             else
             {
                 Toast.makeText(getActivity(),"You transfer has been deactivated.Please Contact Admin to reactivate your transfer",Toast.LENGTH_LONG).show();
             }


        } else if (v.getId() == R.id.succesBtnTransfer) {
            transferMonyMainLayout.setVisibility(View.VISIBLE);
            parentRelativeLayout.setVisibility(View.GONE);
            transferMobileEdt.setText("");
            transferPonitsEdt.setText("");
        }
        else if (v.getId() == R.id.layout) {

        }
    }

    private void transferPoints() {
        mobileNumString = transferMobileEdt.getText().toString().trim();
        pointString = transferPonitsEdt.getText().toString().trim();
        if (mobileNumString.isEmpty()) {
            transferMobileEdt.setError("Please enter mobile number");
        } else if (mobileNumString.length() != 10) {
            Toast.makeText(getContext(), "Enter valid phone number", Toast.LENGTH_SHORT).show();
        } else if (pointString.isEmpty()) {
            transferPonitsEdt.setError("Please enter point");
        }
        else if (Integer.parseInt(pointString)<minimumtransferamount) {
            Toast.makeText(getContext(), "Minimum Transfer Amount is \u20B9"+minimumtransferamount, Toast.LENGTH_SHORT).show();
        }
        else if (Integer.parseInt(pointString)>maximumtransferamount) {
            Toast.makeText(getContext(), "Maximum Transfer Amount is \u20B9"+maximumtransferamount, Toast.LENGTH_SHORT).show();
        }
//        else if (pointString.length() != 0) {
//            Toast.makeText(getContext(), "Enter valid points", Toast.LENGTH_SHORT).show();
//        }
        else {
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.moneyTransfer(memberId, mobileNumString, pointString);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()) {
                        String status = response.body().getStatus();
                        String newAmount = response.body().getNewWalletAmount();
                        if (status.equalsIgnoreCase("success")) {

                            Toast.makeText(getContext(), "Points Transfer Successfully", Toast.LENGTH_SHORT).show();
//                            transferMonyMainLayout.setVisibility(View.GONE);

                            transferMonyMainLayout.setVisibility(View.GONE);
                            parentRelativeLayout.setVisibility(View.VISIBLE);

                        } else {
                            Toast.makeText(getContext(), status, Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(getContext(), "Point can't transfer", Toast.LENGTH_SHORT).show();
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
}
