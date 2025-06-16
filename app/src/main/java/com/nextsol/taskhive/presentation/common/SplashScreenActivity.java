package com.nextsol.taskhive.presentation.common;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.airbnb.lottie.LottieAnimationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.nextsol.taskhive.R;
import com.nextsol.taskhive.databinding.ActivitySplashScreenBinding;
import com.nextsol.taskhive.presentation.auth.LoginActivity;
import com.nextsol.taskhive.presentation.student.StudentDashboardActivity;
import com.nextsol.taskhive.presentation.teacher.TeacherDashboardActivity;

public class SplashScreenActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 2500; // 2.5 seconds
    private ActivitySplashScreenBinding binding;
    private FirebaseAuth firebaseAuth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
       // setContentView(R.layout.activity_splash_screen);
        binding = ActivitySplashScreenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        firebaseAuth = FirebaseAuth.getInstance();

        // Optional: play animation manually (already autoPlay set in XML)
        LottieAnimationView animationView = binding.loadingAnimation;
        animationView.playAnimation();

        // Delay to simulate loading
        new Handler(Looper.getMainLooper()).postDelayed(this::checkUser, SPLASH_DELAY);
    }

    private void checkUser() {
        FirebaseUser user = firebaseAuth.getCurrentUser();

        startActivity(new Intent(this, LoginActivity.class));
        /*
        if (user != null && user.getEmail() != null) {
            String email = user.getEmail().toLowerCase();

            if (email.startsWith("uiit")) {
                startActivity(new Intent(this, TeacherDashboardActivity.class));
            } else {
                startActivity(new Intent(this, StudentDashboardActivity.class));
            }
        } else {
            // Not logged in
            startActivity(new Intent(this, LoginActivity.class));
        }

         */

        finish(); // Close SplashActivity
    }
}