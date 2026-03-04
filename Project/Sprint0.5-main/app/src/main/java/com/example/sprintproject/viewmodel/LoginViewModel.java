package com.example.sprintproject.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.sprintproject.model.AuthenticateModel;
import com.example.sprintproject.enums.Role;

public class LoginViewModel extends ViewModel {

    //We need mutableLiveData to observe data possibly observed by the view.
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();
    private final MutableLiveData<Role> loginSuccess = new MutableLiveData<>();
    private AuthenticateModel auth = new AuthenticateModel();

    public LoginViewModel() {

    }

    public void attemptLogin(String email, String password) {
        if (email == null || email.trim().isEmpty()) {
            errorMessage.setValue("Please enter a valid email");
            return;
        }

        if (password == null || password.trim().isEmpty()) {
            errorMessage.setValue("Please enter a valid password");
            return;
        }

        auth.checkUserCredentials(email.trim(), password, (role, error) -> {
            if (error != null) {
                errorMessage.setValue(error);
            } else {
                loginSuccess.setValue(role);
            }
        });
    }

    // getters for the Activity to result of login
    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }
    public LiveData<Role> getLoginSuccess() {
        return  loginSuccess;
    }

}
