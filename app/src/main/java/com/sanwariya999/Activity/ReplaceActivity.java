package com.sanwariya999.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import android.content.Intent;
import android.os.Bundle;

import com.sanwariya999.BettingFramgnet.DoubleDigitFragment;
import com.sanwariya999.BettingFramgnet.DoublePanaFragment;
import com.sanwariya999.BettingFramgnet.FullSangamFragment;
import com.sanwariya999.BettingFramgnet.HalfSangamFragment;
import com.sanwariya999.BettingFramgnet.SingleDigitFragment;
import com.sanwariya999.BettingFramgnet.SinglePanaFragment;
import com.sanwariya999.BettingFramgnet.TriplePanaFragment;
import com.sanwariya999.BettingFramgnet.SPMotorFragment;
import com.sanwariya999.BettingFramgnet.DPMotorFragment;
import com.sanwariya999.BettingFramgnet.SPDPTPFragment;
import com.sanwariya999.BettingFramgnet.OddEvenFragment;
import com.sanwariya999.BettingFramgnet.PanaFamilyFragment;
import com.sanwariya999.Fragments.ForgatePasswordFragment;
import com.sanwariya999.Fragments.RouttetFragment;
import com.sanwariya999.NavigationPackage.AddFundsFragment;
import com.sanwariya999.R;

public class ReplaceActivity extends AppCompatActivity {
    String  marketId,gameId,gameChoiceId,marketName, marketStatus,status ,bettingTimeStarLine;
    public  static String  gameicon;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_replace);
        String typeId;
        Intent intent = getIntent();
        marketId = intent.getStringExtra("marketId");
        gameId = intent.getStringExtra("gameId");
        // Fix for gameChoiceId - handle both Integer and String types
        Object gameChoiceIdObj = intent.hasExtra("gameChoiceId") ? intent.getExtras().get("gameChoiceId") : null;
        if (gameChoiceIdObj != null) {
            if (gameChoiceIdObj instanceof String) {
                gameChoiceId = (String) gameChoiceIdObj;
            } else if (gameChoiceIdObj instanceof Integer) {
                gameChoiceId = String.valueOf(gameChoiceIdObj);
            } else {
                gameChoiceId = String.valueOf(gameChoiceIdObj);
            }
        }
        marketName = intent.getStringExtra("marketName");
        marketStatus = intent.getStringExtra("marketStatus");
        typeId = intent.getStringExtra("typeId");
        gameicon= intent.getStringExtra("gameicon");
        status = intent.getStringExtra("status");
        bettingTimeStarLine = intent.getStringExtra("bettingTimeStarLine");
        int i = Integer.parseInt(typeId);
        if (i == 1)
        {
//            RegistrationFragment fragment = new RegistrationFragment();
//            FragmentManager fragmentManager = getSupportFragmentManager();
//            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 2)
        {
            ForgatePasswordFragment fragment = new ForgatePasswordFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 3)
        {
            SingleDigitFragment fragment = new SingleDigitFragment(marketId,gameId,gameChoiceId,marketName,marketStatus,status,bettingTimeStarLine);
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 4)
        {
            DoubleDigitFragment fragment = new DoubleDigitFragment(marketId,gameId,gameChoiceId,marketName,marketStatus);
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 5)
        {
            SinglePanaFragment fragment = new SinglePanaFragment(marketId,gameId,gameChoiceId,marketName,marketStatus,status,bettingTimeStarLine);
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 6)
        {
//            if (status.equalsIgnoreCase("market")){
                DoublePanaFragment fragment = new DoublePanaFragment(marketId,gameId,gameChoiceId,marketName,marketStatus,status,bettingTimeStarLine);
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
//            }
//            else if(status.equalsIgnoreCase("starLineMarket")){
//                DoublePanaFragment fragment = new DoublePanaFragment("Null","Null","Null","Null",marketStatus,status,bettingTimeStarLine);
//                FragmentManager fragmentManager = getSupportFragmentManager();
//                fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
//            }

        }
        else if(i == 7)
        {
            TriplePanaFragment fragment = new TriplePanaFragment(marketId,gameId,gameChoiceId,marketName,marketStatus,status,bettingTimeStarLine);
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }

        else if(i == 8)
        {
            RouttetFragment fragment = new RouttetFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 9)
        {
            HalfSangamFragment fragment = new HalfSangamFragment(marketId,gameId,gameChoiceId,marketName,marketStatus);
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 10)
        {
            FullSangamFragment fragment = new FullSangamFragment(marketId,gameId,gameChoiceId,marketName,marketStatus);
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 11)
        {
            AddFundsFragment fragment = new AddFundsFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 12)
        {
            SPMotorFragment fragment = new SPMotorFragment(marketId,gameId,gameChoiceId,marketName,marketStatus,status,bettingTimeStarLine);
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 13)
        {
            DPMotorFragment fragment = new DPMotorFragment(marketId,gameId,gameChoiceId,marketName,marketStatus,status,bettingTimeStarLine);
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 14)
        {
            SPDPTPFragment fragment = new SPDPTPFragment(marketId,gameId,gameChoiceId,marketName,marketStatus,status,bettingTimeStarLine);
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 15)
        {
            OddEvenFragment fragment = new OddEvenFragment(marketId,gameId,gameChoiceId,marketName,marketStatus,status,bettingTimeStarLine);
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }
        else if(i == 16)
        {
            PanaFamilyFragment fragment = new PanaFamilyFragment(marketId,gameId,gameChoiceId,marketName,marketStatus,status,bettingTimeStarLine);
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceMainActivity,fragment).commit();
        }








    }
}


