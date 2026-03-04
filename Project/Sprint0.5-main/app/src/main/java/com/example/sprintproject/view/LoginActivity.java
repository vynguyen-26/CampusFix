package com.example.sprintproject.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.sprintproject.R;
import com.example.sprintproject.viewmodel.LoginViewModel;
import com.google.android.material.button.MaterialButton;
import com.example.sprintproject.enums.Role;

public class LoginActivity extends AppCompatActivity {
    private LoginViewModel viewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        // initialize viewModel
        viewModel = new ViewModelProvider(this).get(LoginViewModel.class);

        // grab UI components from layout
        MaterialButton loginBtn = findViewById(R.id.loginBtn);
        MaterialButton createAccountBtn = findViewById(R.id.create_account_button);
        EditText emailInput = findViewById(R.id.emailInput);
        EditText passwordInput = findViewById(R.id.passwordInput);
        MaterialButton forgotPasswordBtn = findViewById(R.id.forgotPasswordBtn);

        observeLoginResult();

        loginBtn.setOnClickListener(view -> {

            String email = (emailInput.getText()).toString();
            String password = (passwordInput.getText()).toString();

            viewModel.attemptLogin(email, password);
        });

        createAccountBtn.setOnClickListener(view -> {
            Intent intent = new Intent(LoginActivity.this, AccountCreationActivity.class);
            startActivity(intent);
        });
    }

    private void observeLoginResult() {
        viewModel.getLoginSuccess().observe(this, role -> {
            if (role != null) {
                Intent intent;
                if (role == Role.STAFF) {
                    intent = new Intent(LoginActivity.this, MainActivity.class);
                } else {
                    intent = new Intent(LoginActivity.this, MainActivity.class);
                }
                startActivity(intent);
                finish();
            }
        });

        viewModel.getErrorMessage().observe(this, error -> {
            if (error != null) {
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onStart() {
        super.onStart();
    }
}