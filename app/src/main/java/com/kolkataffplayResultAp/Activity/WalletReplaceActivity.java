package com.kolkataffplayResultAp.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.NavigationPackage.AddFundsFragment;
import com.kolkataffplayResultAp.NavigationPackage.ManageBankDetailsFragment;
import com.kolkataffplayResultAp.NavigationPackage.TransectionHistory;
import com.kolkataffplayResultAp.NavigationPackage.TransferMoneyFragment;
import com.kolkataffplayResultAp.NavigationPackage.WithdrawPointsFragment;
import com.kolkataffplayResultAp.R;

public class WalletReplaceActivity extends AppCompatActivity {
    TextView wallet_balanceToolbar;
    Toolbar toolbar;
    RelativeLayout wallet;
    DataViewModel mainViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallet_replace);
        setToolbar();

        String typeId;
        Intent intent = getIntent();
        typeId = intent.getStringExtra("typeId");
        int i = Integer.parseInt(typeId);
        if (i == 1)
        {
            AddFundsFragment fragment = new AddFundsFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceWallet,fragment).commit();
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Add Funds");
        }
        if (i == 2)
        {
            WithdrawPointsFragment fragment = new WithdrawPointsFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceWallet,fragment).commit();
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Withdraw Point");
        }
        if (i == 3)
        {
            TransferMoneyFragment fragment = new TransferMoneyFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceWallet,fragment).commit();
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Transfer Money");
        }
        if (i == 4)
        {
            TransectionHistory fragment = new TransectionHistory();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceWallet,fragment).commit();
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Wallet History");
        }
        if (i == 5)
        {
            ManageBankDetailsFragment fragment = new ManageBankDetailsFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceWallet,fragment).commit();
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Manage Bank Details");
        }
      /*  if (i == 1)
        {
            AddFundsFragment fragment = new AddFundsFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceWallet,fragment).commit();
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Add Funds");
        }
        if (i == 1)
        {
            AddFundsFragment fragment = new AddFundsFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceWallet,fragment).commit();
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Add Funds");
        }
        if (i == 1)
        {
            AddFundsFragment fragment = new AddFundsFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.replaceWallet,fragment).commit();
            ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText("Add Funds");
        }*/

    }

    public void setToolbar()
    {
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);

        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        wallet= toolbar.findViewById(R.id.wallet);
        wallet.setVisibility(View.GONE);

    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

//    public void mutablelivedata() {
//        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
//        mainViewModel.profileDetails().observe(this, new Observer<List<ProfileDetailsModal>>() {
//            @Override
//            public void onChanged(List<ProfileDetailsModal> profileDetailsModals) {
//                if (profileDetailsModals != null) {
//                    if (profileDetailsModals.size() > 0) {
//                        ProfileDetailListTable profileDetailListTable = new ProfileDetailListTable(profileDetailsModals);
//                        wallet_balanceToolbar.setText(profileDetailListTable.getProfileDetailsModals().get(0).getMember_wallet_balance());
//                    }
//                }
//            }
//        });
//    }
}
