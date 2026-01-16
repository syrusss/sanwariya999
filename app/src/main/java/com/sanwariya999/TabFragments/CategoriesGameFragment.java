package com.sanwariya999.TabFragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.sanwariya999.Activity.ReplaceActivity;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Models.GameListModel;
import com.sanwariya999.R;

import java.util.List;

import android.app.ActivityManager;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.RequestBuilder;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class CategoriesGameFragment extends Fragment implements View.OnClickListener {

    View view;
    ImageView imgSingleDigit, imgJodiDigit, imgSinglePanna, imgDoublePanna, imgTriplePanna,imgHalfSangam,imgFullSangam;
    ImageView imgSPMotor, imgDPMotor, imgSPDPTP, imgOddEven, imgPanaFamily;
    String  marketId,gameId,gameChoiceId,marketName,marketStatus;
    List<GameListModel> list;
    ProgressBar progressBar;
    String status="market";
    String status1="market";


    public CategoriesGameFragment() {
        // Required empty public constructor for system recreation
    }

    public CategoriesGameFragment(String marketId,String gameId, String marketName, String marketStatus) {
        this.marketId = marketId;
        this.gameId = gameId;
        this.marketName = marketName;
        this.marketStatus = marketStatus;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_categories_game, container, false);
        init();
//        loadImage();
        return view;
    }

    public void init() {

        //find all id
        progressBar = new ProgressBar(getActivity());
        imgSingleDigit = view.findViewById(R.id.imgSingleDigit);
        imgJodiDigit = view.findViewById(R.id.imgJodiDigit);
        imgSinglePanna = view.findViewById(R.id.imgSinglePanna);
        imgDoublePanna = view.findViewById(R.id.imgDoublePanna);
        imgTriplePanna = view.findViewById(R.id.imgTriplePanna);
        imgHalfSangam = view.findViewById(R.id.imgHalfSangam);
        imgFullSangam = view.findViewById(R.id.imgFullSangam);
        imgSPMotor = view.findViewById(R.id.imgSPMotor);
        imgDPMotor = view.findViewById(R.id.imgDPMotor);
        imgSPDPTP = view.findViewById(R.id.imgSPDPTP);
        imgOddEven = view.findViewById(R.id.imgOddEven);
        imgPanaFamily = view.findViewById(R.id.imgPanaFamily);

        find();
        // Conditionally load category icons with size cap on low-RAM devices
        try {
            ActivityManager am = (ActivityManager) requireContext().getSystemService(Activity.ACTIVITY_SERVICE);
            boolean lowRam = android.os.Build.VERSION.SDK_INT >= 19 && am != null && am.isLowRamDevice();
            RequestManager rm = Glide.with(this);

            loadIcon(rm, lowRam, R.drawable.single_digit, imgSingleDigit);
            loadIcon(rm, lowRam, R.drawable.jodi_digit, imgJodiDigit);
            loadIcon(rm, lowRam, R.drawable.single_paana, imgSinglePanna);
            loadIcon(rm, lowRam, R.drawable.double_paana, imgDoublePanna);
            loadIcon(rm, lowRam, R.drawable.triple_paana, imgTriplePanna);
            loadIcon(rm, lowRam, R.drawable.half_sangam, imgHalfSangam);
            loadIcon(rm, lowRam, R.drawable.full_sangam, imgFullSangam);
            // New motor games - using dedicated motor icons
            loadIcon(rm, lowRam, R.drawable.spmotor, imgSPMotor);
            loadIcon(rm, lowRam, R.drawable.dpmotor, imgDPMotor);
            loadIcon(rm, lowRam, R.drawable.spdptp, imgSPDPTP);
            loadIcon(rm, lowRam, R.drawable.odd_even, imgOddEven);
            loadIcon(rm, lowRam, R.drawable.pana_family, imgPanaFamily);
        } catch (Exception ignored) {
        }
    }
    public void find()
    {
        //apply onClick Listener
        imgSingleDigit.setOnClickListener(this);
        imgJodiDigit.setOnClickListener(this);
        imgSinglePanna.setOnClickListener(this);
        imgDoublePanna.setOnClickListener(this);
        imgTriplePanna.setOnClickListener(this);
        imgHalfSangam.setOnClickListener(this);
        imgFullSangam.setOnClickListener(this);
        imgSPMotor.setOnClickListener(this);
        imgDPMotor.setOnClickListener(this);
        imgSPDPTP.setOnClickListener(this);
        imgOddEven.setOnClickListener(this);
        imgPanaFamily.setOnClickListener(this);
    }

    private void loadIcon(RequestManager rm, boolean lowRam, int resId, ImageView target) {
        if (target == null) return;
        RequestBuilder<Drawable> rb = rm.load(resId).fitCenter();
        if (lowRam) {
            rb = rb.override(512, 512);
        }
        rb.into(target);
    }


    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.imgSingleDigit) {
            Intent intent = new Intent(getActivity(), ReplaceActivity.class);
            intent.putExtra("typeId", "3");
            intent.putExtra("marketId",marketId);
            intent.putExtra("gameId",gameId);
            intent.putExtra("gameChoiceId",1);
            intent.putExtra("gameicon","");
            intent.putExtra("marketName",marketName);
            intent.putExtra("marketStatus",marketStatus);
            intent.putExtra("status",status1);
            startActivity(intent);
        } else if (view.getId() == R.id.imgJodiDigit) {
            Intent intent1 = new Intent(getActivity(), ReplaceActivity.class);
            intent1.putExtra("typeId", "4");
            intent1.putExtra("marketId",marketId);
            intent1.putExtra("gameId",gameId);
            intent1.putExtra("gameChoiceId",2);
            intent1.putExtra("gameicon","");
            intent1.putExtra("marketName",marketName);
            intent1.putExtra("marketStatus",marketStatus);
            intent1.putExtra("status",status1);
            startActivity(intent1);
        } else if (view.getId() == R.id.imgSinglePanna) {
            Intent intent12 = new Intent(getActivity(), ReplaceActivity.class);
            intent12.putExtra("typeId", "5");
            intent12.putExtra("marketId",marketId);
            intent12.putExtra("gameId",gameId);
            intent12.putExtra("gameChoiceId",3);
            intent12.putExtra("gameicon","");
            intent12.putExtra("marketName",marketName);
            intent12.putExtra("marketStatus",marketStatus);
            intent12.putExtra("status",status1);
            startActivity(intent12);
        } else if (view.getId() == R.id.imgDoublePanna) {
            Intent intent3 = new Intent(getActivity(), ReplaceActivity.class);
            intent3.putExtra("typeId", "6");
            intent3.putExtra("marketId",marketId);
            intent3.putExtra("gameId",gameId);
            intent3.putExtra("gameChoiceId",4);
            intent3.putExtra("gameicon","");
            intent3.putExtra("marketName",marketName);
            intent3.putExtra("marketStatus",marketStatus);
            intent3.putExtra("status",status1);
            startActivity(intent3);
        } else if (view.getId() == R.id.imgTriplePanna) {
            Intent intent4 = new Intent(getActivity(), ReplaceActivity.class);
            intent4.putExtra("typeId", "7");
            intent4.putExtra("marketId",marketId);
            intent4.putExtra("gameId",gameId);
            intent4.putExtra("gameChoiceId",5);
            intent4.putExtra("gameicon","");
            intent4.putExtra("marketName",marketName);
            intent4.putExtra("marketStatus",marketStatus);
            intent4.putExtra("status",status1);
            startActivity(intent4);
        } else if (view.getId() == R.id.imgHalfSangam) {
            Intent intent5 = new Intent(getActivity(), ReplaceActivity.class);
            intent5.putExtra("typeId", "9");
            intent5.putExtra("marketId",marketId);
            intent5.putExtra("gameId",gameId);
            intent5.putExtra("gameChoiceId",6);
            intent5.putExtra("gameicon","");
            intent5.putExtra("marketName",marketName);
            intent5.putExtra("marketStatus",marketStatus);
            intent5.putExtra("status",status1);
            startActivity(intent5);
        } else if (view.getId() == R.id.imgFullSangam) {
            Intent intent6 = new Intent(getActivity(), ReplaceActivity.class);
            intent6.putExtra("typeId", "10");
            intent6.putExtra("marketId",marketId);
            intent6.putExtra("gameId",gameId);
            intent6.putExtra("gameChoiceId",7);
            intent6.putExtra("gameicon","");
            intent6.putExtra("marketName",marketName);
            intent6.putExtra("marketStatus",marketStatus);
            intent6.putExtra("status",status1);
            startActivity(intent6);
        } else if (view.getId() == R.id.imgSPMotor) {
            Intent intent7 = new Intent(getActivity(), ReplaceActivity.class);
            intent7.putExtra("typeId", "12");
            intent7.putExtra("marketId",marketId);
            intent7.putExtra("gameId",gameId);
            intent7.putExtra("gameChoiceId",8);
            intent7.putExtra("gameicon","");
            intent7.putExtra("marketName",marketName);
            intent7.putExtra("marketStatus",marketStatus);
            intent7.putExtra("status",status1);
            startActivity(intent7);
        } else if (view.getId() == R.id.imgDPMotor) {
            Intent intent8 = new Intent(getActivity(), ReplaceActivity.class);
            intent8.putExtra("typeId", "13");
            intent8.putExtra("marketId",marketId);
            intent8.putExtra("gameId",gameId);
            intent8.putExtra("gameChoiceId",11);
            intent8.putExtra("gameicon","");
            intent8.putExtra("marketName",marketName);
            intent8.putExtra("marketStatus",marketStatus);
            intent8.putExtra("status",status1);
            startActivity(intent8);
        } else if (view.getId() == R.id.imgSPDPTP) {
            Intent intent9 = new Intent(getActivity(), ReplaceActivity.class);
            intent9.putExtra("typeId", "14");
            intent9.putExtra("marketId",marketId);
            intent9.putExtra("gameId",gameId);
            intent9.putExtra("gameChoiceId",10);
            intent9.putExtra("gameicon","");
            intent9.putExtra("marketName",marketName);
            intent9.putExtra("marketStatus",marketStatus);
            intent9.putExtra("status",status1);
            startActivity(intent9);
        } else if (view.getId() == R.id.imgOddEven) {
            Intent intent10 = new Intent(getActivity(), ReplaceActivity.class);
            intent10.putExtra("typeId", "15");
            intent10.putExtra("marketId",marketId);
            intent10.putExtra("gameId",gameId);
            intent10.putExtra("gameChoiceId",9);  // Fixed: Odd/Even CID = 9
            intent10.putExtra("gameicon","");
            intent10.putExtra("marketName",marketName);
            intent10.putExtra("marketStatus",marketStatus);
            intent10.putExtra("status",status1);
            startActivity(intent10);
        } else if (view.getId() == R.id.imgPanaFamily) {
            Intent intent11 = new Intent(getActivity(), ReplaceActivity.class);
            intent11.putExtra("typeId", "16");
            intent11.putExtra("marketId",marketId);
            intent11.putExtra("gameId",gameId);
            intent11.putExtra("gameChoiceId",12);
            intent11.putExtra("gameicon","");
            intent11.putExtra("marketName",marketName);
            intent11.putExtra("marketStatus",marketStatus);
            intent11.putExtra("status",status1);
            startActivity(intent11);
        }
    }
    public void loadImage() {
        progressBar.showDialog();
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getGameDetails();
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                if (response.isSuccessful()) {
                    progressBar.hideDiaolg();
                    String status = response.body().getStatus();
                    if (status.equalsIgnoreCase("success")) {
                        list = response.body().getGameList();
//                        Glide.with(getActivity()).load(AppConfig.BASE_URL + list.get(0).getGameIcon()).into(imgSingleDigit);
//                        Glide.with(getActivity()).load(AppConfig.BASE_URL + list.get(1).getGameIcon()).into(imgJodiDigit);
//                        Glide.with(getActivity()).load(AppConfig.BASE_URL + list.get(2).getGameIcon()).into(imgSinglePanna);
//                        Glide.with(getActivity()).load(AppConfig.BASE_URL + list.get(3).getGameIcon()).into(imgDoublePanna);
//                        Glide.with(getActivity()).load(AppConfig.BASE_URL + list.get(4).getGameIcon()).into(imgTriplePanna);
//                        Glide.with(getActivity()).load(AppConfig.BASE_URL + list.get(5).getGameIcon()).into(imgHalfSangam);
//                        Glide.with(getActivity()).load(AppConfig.BASE_URL + list.get(6).getGameIcon()).into(imgFullSangam);


                    } else {
                        Toast.makeText(getActivity(), "Game Not Avialable", Toast.LENGTH_SHORT).show();
                    }
                }
               
            }
            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                Toast.makeText(getActivity(), "Netwrok Connection Failure", Toast.LENGTH_SHORT).show();
                progressBar.hideDiaolg();
            }
        });
    }

}

