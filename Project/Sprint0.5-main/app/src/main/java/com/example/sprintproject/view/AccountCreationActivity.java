package com.example.sprintproject.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.sprintproject.R;
import com.example.sprintproject.viewmodel.CreateAccountViewModel;
import com.example.sprintproject.enums.Role;
import com.google.android.material.button.MaterialButton;

public class AccountCreationActivity extends AppCompatActivity {

    private CreateAccountViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.account_creation);

        MaterialButton registerButton = findViewById(R.id.loginBtn);
        EditText nameInput = findViewById(R.id.nameInput);
        EditText emailInput = findViewById(R.id.emailInput);
        EditText passwordInput = findViewById(R.id.passwordInput);
        RadioGroup roleType = findViewById(R.id.roleGroup);

        viewModel = new ViewModelProvider(this).get(CreateAccountViewModel.class);

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewModel.setPassword(passwordInput.getText().toString());
                viewModel.setName(nameInput.getText().toString());

                int roleId = roleType.getCheckedRadioButtonId();
                if (roleId == R.id.userRole) {
                    viewModel.setRole(Role.STUDENT);
                } else if (roleId == R.id.staff) {
                    viewModel.setRole(Role.STAFF);
                }
                viewModel.setEmail(emailInput.getText().toString());

                viewModel.setId("1");

                viewModel.createAccount();

                Intent intent = new Intent(AccountCreationActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        Button signInButton = findViewById(R.id.backToSignInBtn);

        signInButton.setOnClickListener(view -> {
            Intent intent = new Intent(AccountCreationActivity.this, LoginActivity.class);
            startActivity(intent);
        });
    }
    public CreateAccountViewModel getViewModel() {
        return viewModel;
    }
}