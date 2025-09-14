package com.kolkataffplayResultAp.NavigationPackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.R;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChangePasswordFragment extends Fragment implements View.OnClickListener {

    View view;
    EditText edt_OldPassword, edt_NewPassword, edt_ConfirmNewPassword;
    TextView btnAddPoints;
    String oldPasswordString, newPasswordString, conPasswordString;
    SharedPreferences sharedPreferences;
    String memberId;
    ProgressBar progressBar;
 ScrollView layout;
 ImageView imgoldpass,imgnewpass,imgCnewpass;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_change_password, container, false);
        sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", Context.MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        progressBar = new ProgressBar(getActivity());
        init();
        return view;
    }

    private void init() {
        HomePageActivity.isHomeFragment = false;
        edt_OldPassword = view.findViewById(R.id.edt_OldPassword);
        edt_NewPassword = view.findViewById(R.id.edt_NewPassword);
        edt_ConfirmNewPassword = view.findViewById(R.id.edt_ConfirmNewPassword);
        btnAddPoints = view.findViewById(R.id.btnAddPoints);
        btnAddPoints.setOnClickListener(this);
        layout = view.findViewById(R.id.layout);
        layout.setOnClickListener(this);

        imgoldpass = view.findViewById(R.id.imgoldpass);
        imgoldpass.setOnClickListener(this);

        imgnewpass = view.findViewById(R.id.imgnewpass);
        imgnewpass.setOnClickListener(this);

        imgCnewpass= view.findViewById(R.id.imgCnewpass);
        imgCnewpass.setOnClickListener(this);
        //get All the string in edit text boxes

    }

    private void changePassword() {
        oldPasswordString = edt_OldPassword.getText().toString().trim();
        newPasswordString = edt_NewPassword.getText().toString().trim();
        conPasswordString = edt_ConfirmNewPassword.getText().toString().trim();

        if (oldPasswordString.isEmpty()) {
            edt_OldPassword.setError("Enter old password");
        } else if (newPasswordString.isEmpty()) {
            edt_NewPassword.setError("Enter new password");
        } else if (conPasswordString.isEmpty()) {
            edt_ConfirmNewPassword.setError("Enter confirm password");
        } else if (!newPasswordString.equalsIgnoreCase(conPasswordString)) {
            Toast.makeText(getContext(), "Both password can't match", Toast.LENGTH_SHORT).show();
        } else {
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.changePassword(memberId, oldPasswordString, newPasswordString);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()) {
                        progressBar.hideDiaolg();
                        String status = response.body().getStatus();
                        if (status.equalsIgnoreCase("success")) {
                            Toast.makeText(getContext(), "Password change successfully", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(getActivity(), HomePageActivity.class));
                        } else {
                            Toast.makeText(getContext(), status, Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(getContext(), "Password can't change", Toast.LENGTH_SHORT).show();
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

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnAddPoints) {
            changePassword();
        }
        if (v.getId() == R.id.layout) {

        }
        if (v.getId() == R.id.imgoldpass) {

            if(edt_OldPassword.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())){
                imgoldpass.setImageResource(R.drawable.ic_visibility);
                //Show Password
                edt_OldPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            }
            else{
                imgoldpass.setImageResource(R.drawable.ic_visibility_off);
                //Hide Password
                edt_OldPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }


        if (v.getId() == R.id.imgnewpass) {

            if(edt_NewPassword.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())){
                imgnewpass.setImageResource(R.drawable.ic_visibility);
                //Show Password
                edt_NewPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            }
            else{
                imgnewpass.setImageResource(R.drawable.ic_visibility_off);
                //Hide Password
                edt_NewPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }



        if (v.getId() == R.id.imgCnewpass) {

            if(edt_ConfirmNewPassword.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())){
                imgCnewpass.setImageResource(R.drawable.ic_visibility);
                //Show Password
                edt_ConfirmNewPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            }
            else{
                imgCnewpass.setImageResource(R.drawable.ic_visibility_off);
                //Hide Password
                edt_ConfirmNewPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
        }




    }
