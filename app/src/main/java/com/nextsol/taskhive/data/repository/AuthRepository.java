package com.nextsol.taskhive.data.repository;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.nextsol.taskhive.data.local.Models.UserModel;

public class AuthRepository {

    private final FirebaseAuth firebaseAuth;
    private final FirebaseFirestore firestore;

    public AuthRepository() {
        firebaseAuth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();
    }

    // Sign up user with Firebase Auth
    public void registerUser(String email, String password, OnAuthResultListener listener) {
        firebaseAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        listener.onSuccess(firebaseAuth.getCurrentUser());
                    } else {
                        listener.onFailure(task.getException());
                    }
                });
    }

    // Login user with Firebase Auth
    public void loginUser(String email, String password, OnAuthResultListener listener) {
        firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        listener.onSuccess(firebaseAuth.getCurrentUser());
                    } else {
                        listener.onFailure(task.getException());
                    }
                });
    }

    // Save user details to Firestore
    public void saveUserToFirestore(UserModel user, OnFirestoreResultListener listener) {
        firestore.collection("users")
                .document(user.getUid())
                .set(user)
                .addOnSuccessListener(unused -> listener.onSuccess())
                .addOnFailureListener(listener::onFailure);
    }
    // Fetch user details from Firestore by UID
    public void getUserDetails(String uid, OnUserDetailsFetchedListener listener) {
        firestore.collection("users")
                .document(uid)
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        UserModel user = documentSnapshot.toObject(UserModel.class);
                        listener.onSuccess(user);
                    } else {
                        listener.onFailure(new Exception("User data not found"));
                    }
                })
                .addOnFailureListener(listener::onFailure);
    }

    public interface OnUserDetailsFetchedListener {
        void onSuccess(UserModel user);
        void onFailure(Exception e);
    }


    public interface OnAuthResultListener {
        void onSuccess(FirebaseUser user);
        void onFailure(Exception e);
    }

    public interface OnFirestoreResultListener {
        void onSuccess();
        void onFailure(Exception e);
    }
}

