package com.example.sprintproject.view;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.sprintproject.R;
import com.example.sprintproject.viewmodel.SplashViewModel;

public class SplashActivity extends AppCompatActivity {

    private SplashViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_screen); // Corrected layout reference

        // Initialize the ViewModel
        viewModel = new ViewModelProvider(this).get(SplashViewModel.class);

        // START the logic
        viewModel.startTimer();

        // OBSERVE the logic: When isFinished becomes true, switch screens
        viewModel.isFinished().observe(this, finished -> {
            if (finished) {
                Intent intent = new Intent(SplashActivity.this, StartActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
