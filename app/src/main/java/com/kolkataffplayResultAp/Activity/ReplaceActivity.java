package com.kolkataffplayResultAp.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import android.content.Intent;
import android.os.Bundle;

import com.kolkataffplayResultAp.BettingFramgnet.DoubleDigitFragment;
import com.kolkataffplayResultAp.BettingFramgnet.DoublePanaFragment;
import com.kolkataffplayResultAp.BettingFramgnet.FullSangamFragment;
import com.kolkataffplayResultAp.BettingFramgnet.HalfSangamFragment;
import com.kolkataffplayResultAp.BettingFramgnet.SingleDigitFragment;
import com.kolkataffplayResultAp.BettingFramgnet.SinglePanaFragment;
import com.kolkataffplayResultAp.BettingFramgnet.TriplePanaFragment;
import com.kolkataffplayResultAp.Fragments.ForgatePasswordFragment;
import com.kolkataffplayResultAp.Fragments.RouttetFragment;
import com.kolkataffplayResultAp.NavigationPackage.AddFundsFragment;
import com.kolkataffplayResultAp.R;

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
