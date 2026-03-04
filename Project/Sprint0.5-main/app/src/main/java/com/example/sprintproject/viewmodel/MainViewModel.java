package com.example.sprintproject.viewmodel;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.sprintproject.model.AuthenticateModel;
import com.example.sprintproject.model.User;

public class MainViewModel extends ViewModel {
    private MutableLiveData<User> userData;
    private MutableLiveData<String> errorData;
    private AuthenticateModel authenticateModel;

    public MainViewModel() {
        authenticateModel = new AuthenticateModel();
        userData = new MutableLiveData<>();
    }

    public void ensureUserLogin() {
        authenticateModel.getCurrentUser((User user, String error) -> {
            if (userData != null) {
                userData.setValue(user);
            } else {
                Log.e("MainViewModelError", error);
            }
        });
    }
    public LiveData<User> getUser() {
        return userData;
    }
}
