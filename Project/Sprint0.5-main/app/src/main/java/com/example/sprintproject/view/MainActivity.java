package com.example.sprintproject.view;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import com.example.sprintproject.model.User;
import com.example.sprintproject.viewmodel.MainViewModel;
import com.example.sprintproject.enums.Role;
import com.example.sprintproject.R;
import com.example.sprintproject.databinding.ActivityMainBinding;
import com.google.firebase.FirebaseApp;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    private MainViewModel viewModel;
    private User currentUser;
    private static final String PREPS ="appPrefs";
    private static final String IS_STAFF = "isStaff";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // initialize firebase
        FirebaseApp.initializeApp(this);
        // set up ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        viewModel.ensureUserLogin();
        observeUser();

        // navigation bar listener
        setupStudentNav();
        setupStaffNav();
    }

    private void fetchUserRole() {
        boolean isStaff = currentUser.getRole() == Role.STAFF;
        saveUserRole(isStaff);
        setNavMode(isStaff);
        if (isStaff) {
            binding.staffNavigationBar.setSelectedItemId(R.id.staff_feed);
            replaceFragment(new IssueFeed());
        } else {
            binding.bottomNavigationBar.setSelectedItemId(R.id.feed);
            replaceFragment(new IssueFeed());
        }
    }

    private void saveUserRole(boolean isStaff) {
        SharedPreferences preferences = getSharedPreferences(PREPS, MODE_PRIVATE);
        preferences.edit().putBoolean(IS_STAFF, isStaff).apply();
    }
    private void setNavMode(boolean isStaff) {
        if (isStaff) {
            binding.bottomNavigationBar.setVisibility(View.GONE);
            binding.staffNavigationBar.setVisibility(View.VISIBLE);
        } else {
            binding.bottomNavigationBar.setVisibility(View.VISIBLE);
            binding.staffNavigationBar.setVisibility(View.GONE);
        }
    }

    private void setupStudentNav() {
        binding.bottomNavigationBar.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.feed) {
                replaceFragment(new IssueFeed());
                return true;
            } else if (id == R.id.create) {
                replaceFragment(new IssueCreation());
                return true;
            } else if (id == R.id.profile) {
                replaceFragment(new ProfileFragment());
                return true;
            } else if (id == R.id.analytics) {
                replaceFragment(new Analytics());
                return true;
            }
            return false;
        });
    }

    private void setupStaffNav() {
        binding.staffNavigationBar.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.staff_feed) {
                replaceFragment(new IssueFeed());
                return true;
            } else if (id == R.id.staff_create) {
                replaceFragment(new IssueCreation());
                return true;
            } else if (id == R.id.staff_profile) {
                replaceFragment(new ProfileFragment());
                return true;
            } else if (id == R.id.staff_analytics) {
                replaceFragment(new Analytics());
                return true;
            } else if (id == R.id.staff) {
                replaceFragment(new staff_dashboard());
                return true;
            }
            return false;
        });
    }
    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        // replace the frame layout with fragment being pass in
        fragmentTransaction.replace(R.id.fragment_container, fragment);
        fragmentTransaction.commit();
    }
    @Override
    protected void onStart() {
        super.onStart();
    }

    private void observeUser() {
        viewModel.getUser().observe(this, user -> {
            this.currentUser = user;

            if (currentUser != null) {
                fetchUserRole();
            }
        });
    }
}
