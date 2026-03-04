package com.example.sprintproject.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.sprintproject.model.User;
import com.example.sprintproject.model.AuthenticateModel;
import com.example.sprintproject.enums.Role;

public class CreateAccountViewModel extends ViewModel {
    private MutableLiveData<String> email;
    private MutableLiveData<String> password;
    private MutableLiveData<String> name;
    private MutableLiveData<Role> role;
    private  MutableLiveData<String> id;
    private AuthenticateModel authenticateModel;

    public CreateAccountViewModel() {
        email = new MutableLiveData<>();
        password = new MutableLiveData<>();
        name = new MutableLiveData<>();
        role = new MutableLiveData<>();
        id = new MutableLiveData<>();
        authenticateModel = new AuthenticateModel();
    }

    public void setPassword(String password) {
        this.password.setValue(password);
    }

    public void setRole(Role role) {
        this.role.setValue(role);
    }

    public void setName(String name) {
        this.name.setValue(name);
    }

    public void setEmail(String email) {
        this.email.setValue(email);
    }

    public void setId(String id) {
        this.id.setValue(id);
    }

    public void createAccount() {
        String emailStr = email.getValue();
        String passStr = password.getValue();
        String nameStr = name.getValue();
        Role roleEnum = role.getValue();

        User newUser = new User(nameStr, emailStr, passStr, roleEnum, null);

        authenticateModel.saveNewUser(newUser);
    }
}
