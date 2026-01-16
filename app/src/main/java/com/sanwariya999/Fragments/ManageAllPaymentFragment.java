package com.sanwariya999.Fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.ManagePaymentActivity.ManageGooglePayActivity;
import com.sanwariya999.ManagePaymentActivity.ManagePaytmActivity;
import com.sanwariya999.ManagePaymentActivity.ManagePhonePayActivity;
import com.sanwariya999.R;

import static android.content.Context.MODE_PRIVATE;


public class ManageAllPaymentFragment extends Fragment implements View.OnClickListener {
    View view;
    String memberId;
    String status;
    TextView txtManagePaytm, txtManageGooglePay, txtManagePhonePe;
 RelativeLayout layout;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_manage_all_payment, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        init();
        return view;
    }

    public void init() {
        HomePageActivity.isHomeFragment=false;
        txtManagePaytm = view.findViewById(R.id.txtManagePaytm);
        txtManageGooglePay = view.findViewById(R.id.txtManageGooglePay);
        txtManagePhonePe = view.findViewById(R.id.txtManagePhonePe);
        layout=view.findViewById(R.id.layout);
        layout.setOnClickListener(this);
        txtManagePaytm.setOnClickListener(this);
        txtManageGooglePay.setOnClickListener(this);
        txtManagePhonePe.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.txtManagePaytm) {
            Intent intent = new Intent(getActivity(), ManagePaytmActivity.class);
            startActivity(intent);
        } else if (view.getId() == R.id.txtManageGooglePay) {
            Intent intent1 = new Intent(getActivity(), ManageGooglePayActivity.class);
            startActivity(intent1);
        } else if (view.getId() == R.id.txtManagePhonePe) {
            Intent intent2 = new Intent(getActivity(), ManagePhonePayActivity.class);
            startActivity(intent2);
        } else if (view.getId() == R.id.layout) {
            // Do nothing
        }
    }
}

