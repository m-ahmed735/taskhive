package com.nextsol.taskhive.presentation.auth;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.nextsol.taskhive.R;
import com.nextsol.taskhive.presentation.util.InputValidator;
import com.nextsol.taskhive.presentation.util.MessageUtils;

import java.util.Objects;

public class ForgetPasswordActivity extends AppCompatActivity  {

    private TextInputLayout emailAddressLayout;
    private TextInputLayout newPasswordLayout;
    private TextInputLayout confirmPasswordLayout;

    private TextInputEditText emailAddressEditText;
    private TextInputEditText newPasswordEditText;
    private TextInputEditText confirmPasswordEditText;

    private MaterialButton sendResetLinkButton;
    private MaterialButton resetPasswordButton;
    private ImageButton backButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forget_password);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        initializeClickListeners();
    }

    private void initializeViews()
    {
        emailAddressLayout = findViewById(R.id.email_address_layout);
        newPasswordLayout  = findViewById(R.id.new_password_layout);
        confirmPasswordLayout = findViewById(R.id.confirm_password_layout);

        emailAddressEditText = findViewById(R.id.email_address_edit_text);
        newPasswordEditText = findViewById(R.id.new_password_edit_text);
        confirmPasswordEditText = findViewById(R.id.confirm_password_edit_text);

        sendResetLinkButton = findViewById(R.id.send_reset_link_button);
        resetPasswordButton = findViewById(R.id.reset_password_button);
        backButton = findViewById(R.id.back_button);
    }

    private void initializeClickListeners()
    {
        sendResetLinkButton.setOnClickListener( view ->  sendResetPasswordLink());
        resetPasswordButton.setOnClickListener( view ->  resetPassword());
        backButton.setOnClickListener( view -> navigateToLogin());
    }

    private void sendResetPasswordLink() {
        clearErrors();

        String email = getEmailAddress();

        if (!InputValidator.isValidEmail(email)) {
            emailAddressLayout.setError("Please enter a valid email address");
            applyErrorEffect(emailAddressLayout);
            return;
        }

        MessageUtils.showToast(this, "Reset link sent to: " + email);
        // TODO: Trigger actual password reset functionality here
    }

    private void resetPassword() {
        clearErrors();

        String newPassword = getNewPassword();
        String confirmPassword = getConfirmPassword();

        boolean isValid = true;

        if (!InputValidator.isValidPassword(newPassword)) {
            newPasswordLayout.setError("Password must be at least 6 characters");
            isValid = false;
        }

        if (!InputValidator.isValidPassword(confirmPassword)) {
            confirmPasswordLayout.setError("Please confirm your password");
            isValid = false;
        }

        if (isValid && !InputValidator.doPasswordsMatch(newPassword, confirmPassword)) {
            confirmPasswordLayout.setError("Passwords do not match");
            isValid = false;
        }

        if (!isValid) return;

        MessageUtils.showLongToast(this, "Password reset successfully!");
        navigateToLogin();
    }
    private void navigateToLogin()
    {
        startActivity(new Intent(this, LoginActivity.class));
    }


    private String getEmailAddress()
    {
        return Objects.requireNonNull(emailAddressEditText.getText()).toString().trim();

    }
    private String getNewPassword()
    {
        return Objects.requireNonNull(newPasswordEditText.getText()).toString().trim();
    }
    private String getConfirmPassword()
    {
        return Objects.requireNonNull(confirmPasswordEditText.getText()).toString().trim();
    }

    private void clearErrors() {
        emailAddressLayout.setError(null);
        newPasswordLayout.setError(null);
        confirmPasswordLayout.setError(null);
    }

    private void applyErrorEffect(View view) {
        // Shake animation
        Animation shake = AnimationUtils.loadAnimation(this, R.anim.shake);
        view.startAnimation(shake);

        // Vibration (for devices that support it)
        Vibrator vibrator = (Vibrator) getSystemService(VIBRATOR_SERVICE);
        if (vibrator != null && vibrator.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(100, VibrationEffect.DEFAULT_AMPLITUDE));
            }
        }
    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();

        navigateToLogin();
    }
}