package com.dalyanacarvajal.moneytracker;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.dalyanacarvajal.moneytracker.R;
import com.dalyanacarvajal.moneytracker.databinding.ActivityMainBinding;
import com.dalyanacarvajal.moneytracker.ui.fragments.ContactsFragment;
import com.dalyanacarvajal.moneytracker.ui.fragments.AddEditContactFragment;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setTitle("Gestor de Contactos");

        setupBottomNavigation();
        loadContactsFragment();
    }

    private void setupBottomNavigation() {
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_contacts) {
                loadContactsFragment();
                return true;
            } else if (itemId == R.id.navigation_add) {
                loadAddContactFragment();
                return true;
            }
            return false;
        });
    }

    private void loadContactsFragment() {
        ContactsFragment fragment = new ContactsFragment();
        replaceFragment(fragment, false);
    }

    private void loadAddContactFragment() {
        AddEditContactFragment fragment = new AddEditContactFragment();
        replaceFragment(fragment, true);
    }

    private void replaceFragment(Fragment fragment, boolean addToBackStack) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);

        if (addToBackStack) {
            transaction.addToBackStack(null);
        }

        transaction.commit();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}