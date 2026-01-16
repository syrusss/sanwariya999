package com.sanwariya999.NavigationPackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.R;


public class ContactUsFragment extends Fragment {

    TextView txtMobileNumber, txtWhatsappNumber;
    View view;
    LinearLayout layoutMobileNumber, layoutWhatsappNumber;
    String mobileNum, chatWhatsappNumber;
 LinearLayout layout;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_contact_us, container, false);
        init();
        return view;
    }

    private void init()
    {
        HomePageActivity.isHomeFragment = false;
        txtWhatsappNumber = view.findViewById(R.id.adminPhoneWhatsappNumberText);
        layoutWhatsappNumber = view.findViewById(R.id.adminWhatsappLayout);
        layoutMobileNumber = view.findViewById(R.id.adminPhoneNumberLayout);
        txtMobileNumber = view.findViewById(R.id.adminPhoneNumberText);
        layout= view.findViewById(R.id.layout);
        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        dail();
        chat();
    }


    public void dail() {
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("AppData", 0);
        mobileNum = sharedPreferences.getString("mobileNumber", "");
        txtMobileNumber.setText(mobileNum);
        final String mobileNumber = "tel:" + mobileNum;
        layoutMobileNumber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse(mobileNumber));
                startActivity(intent);
            }
        });
    }

    public void chat() {
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("AppData1", 0);
        chatWhatsappNumber = sharedPreferences.getString("whatesappNumber", "");
        txtWhatsappNumber.setText(chatWhatsappNumber);
//        txtWhatsappNumber.setText("0000000000");

        layoutWhatsappNumber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String toNum = "+91" + chatWhatsappNumber;
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(com.sanwariya999.Utils.AppConstants.WHATSAPP_API_URL + toNum));
                    startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "it may be dont have whatsapp application", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }


}

