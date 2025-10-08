package com.kalyan786.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import android.content.Intent;
import android.os.Bundle;

import com.kalyan786.BettingFramgnet.DoubleDigitFragment;
import com.kalyan786.BettingFramgnet.DoublePanaFragment;
import com.kalyan786.BettingFramgnet.FullSangamFragment;
import com.kalyan786.BettingFramgnet.HalfSangamFragment;
import com.kalyan786.BettingFramgnet.SingleDigitFragment;
import com.kalyan786.BettingFramgnet.SinglePanaFragment;
import com.kalyan786.BettingFramgnet.TriplePanaFragment;
import com.kalyan786.Fragments.ForgatePasswordFragment;
import com.kalyan786.Fragments.RouttetFragment;
import com.kalyan786.NavigationPackage.AddFundsFragment;
import com.kalyan786.R;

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
        gameChoiceId = intent.getStringExtra("gameChoiceId");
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








    }
}


