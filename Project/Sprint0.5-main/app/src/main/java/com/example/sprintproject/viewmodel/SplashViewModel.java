package com.example.sprintproject.viewmodel;

import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SplashViewModel extends ViewModel {

    private final MutableLiveData<Boolean> isFinished = new MutableLiveData<>(false);

    public LiveData<Boolean> isFinished() {
        return isFinished;
    }

    public void startTimer() {
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            isFinished.setValue(true);
        }, 3000);
    }

}
