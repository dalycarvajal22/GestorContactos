package com.dalyanacarvajal.moneytracker;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.dalyanacarvajal.moneytracker.R;
import com.dalyanacarvajal.moneytracker.ui.fragments.AddEditTransactionFragment;
import com.dalyanacarvajal.moneytracker.ui.fragments.DashboardFragment;
import com.dalyanacarvajal.moneytracker.ui.fragments.TransactionsFragment;
import com.dalyanacarvajal.moneytracker.ui.viewmodels.TransactionViewModel;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;
    private TransactionViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar ViewModel
        viewModel = new ViewModelProvider(this).get(TransactionViewModel.class);

        setupBottomNavigation();
        loadDashboardFragment();
    }



    private void setupBottomNavigation() {
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_dashboard) {
                loadDashboardFragment();
                return true;
            } else if (itemId == R.id.navigation_transactions) {
                loadTransactionsFragment();
                return true;
            } else if (itemId == R.id.navigation_add) {
                loadAddTransactionFragment();
                return true;
            }
            return false;
        });
    }

    private void loadDashboardFragment() {
        DashboardFragment fragment = new DashboardFragment();
        replaceFragment(fragment);
    }

    private void loadTransactionsFragment() {
        TransactionsFragment fragment = new TransactionsFragment();
        replaceFragment(fragment);
    }

    private void loadAddTransactionFragment() {
        AddEditTransactionFragment fragment = new AddEditTransactionFragment();
        replaceFragment(fragment);
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
}