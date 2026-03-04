package com.example.sprintproject.model;

import android.util.Log;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.example.sprintproject.enums.Role;

public class AuthenticateModel {
    private static final String ERROR_NO_USER = "You do not have an account";
    private static final String ERR_WRONG_PW = "Password is incorrect.";
    private FirebaseDatabase db;
    private FirebaseAuth auth;
    public AuthenticateModel() {
        db = FirebaseDatabase.getInstance();
        auth = FirebaseAuth.getInstance();
    }

    // method used by AccountCreationActivity.java to create new user
    public void saveNewUser(User user) {

        auth.createUserWithEmailAndPassword(user.getEmail(), user.getPassword())
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser fbUser = FirebaseAuth.getInstance().getCurrentUser();
                        User userWithId = new User(user.getName(), user.getEmail(), user.getPassword(), user.getRole(), fbUser.getUid());
                        DatabaseReference ref = db.getReference("users");
                        ref.child(userWithId.getId()).setValue(userWithId)
                                .addOnSuccessListener(v -> {
                                    Log.d("Firebase", "User saved successfully");
                                }).addOnFailureListener(e -> {
                                    Log.e("Firebase", "Error saving user");
                                });
                    }
                })
                .addOnFailureListener(e -> {
                    Log.e("Firebase", e.getMessage());
                });

    }

    public interface AuthCallback {
        void onResult(Role role, String error);
    }

    public interface AuthUserCallback {
        void onResult(User user, String error);
    }

    // method used by LoginActivity.java to authenticate user login
    public void checkUserCredentials(String email, String password, AuthCallback callback) {
        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Log.d("Firebase", "Login successful");
                        FirebaseUser fbUser = auth.getCurrentUser();

                        if (fbUser != null) {
                            db.getReference().child("users")
                                    .child(fbUser.getUid())
                                    .get()
                                    .addOnSuccessListener(dataSnapshot -> {
                                        if (!dataSnapshot.exists()) {
                                            // Case 1: User does not exist at all if email does not match
                                            callback.onResult(null, ERROR_NO_USER);
                                        } else {
                                            User user = dataSnapshot.getValue(User.class);
                                            callback.onResult(user.getRole(), null);
                                        }
                                    });
                        } else {
                            // there is no current user, throw error
                            callback.onResult(null, ERROR_NO_USER);
                        }
                    }
                });


    }

    public void getCurrentUser(AuthUserCallback callback) {
        FirebaseUser fbUser = auth.getCurrentUser();

        if (fbUser != null) {
            db.getReference().child("users")
                    .child(fbUser.getUid())
                    .get()
                    .addOnSuccessListener(dataSnapshot -> {
                        if (!dataSnapshot.exists()) {
                            // Case 1: User does not exist at all if email does not match
                            callback.onResult(null, ERROR_NO_USER);
                        } else {
                            User user = dataSnapshot.getValue(User.class);
                            callback.onResult(user, null);
                        }
                    });
        }
    }
}
