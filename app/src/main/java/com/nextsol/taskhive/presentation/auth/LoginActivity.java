package com.nextsol.taskhive.presentation.auth;

import static com.nextsol.taskhive.presentation.util.InputValidator.isStudentValidRegistrationNumber;
import static com.nextsol.taskhive.presentation.util.InputValidator.isTeacherValidRegistrationNumber;
import static com.nextsol.taskhive.presentation.util.InputValidator.isValidName;
import static com.nextsol.taskhive.presentation.util.InputValidator.isValidPassword;
import static com.nextsol.taskhive.presentation.util.MessageUtils.showSnackBar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseUser;
import com.nextsol.taskhive.R;
import com.nextsol.taskhive.data.local.Models.UserModel;
import com.nextsol.taskhive.data.repository.AuthRepository;
import com.nextsol.taskhive.databinding.ActivityStudentDashboardBinding;
import com.nextsol.taskhive.presentation.common.SignUpRoleSelectionActivity;
import com.nextsol.taskhive.presentation.student.StudentDashboardActivity;
import com.nextsol.taskhive.presentation.teacher.TeacherDashboardActivity;
import com.nextsol.taskhive.presentation.util.SessionManager;

import java.util.Objects;


public class LoginActivity extends AppCompatActivity implements View.OnClickListener {

    private TextInputLayout regNoLayout;
    private TextInputLayout passwordLayout;
    private TextInputEditText regNoEditText;
    private TextInputEditText passwordEditText;
    private MaterialButton loginButton;
    private MaterialButton signupOptionButton;
    private MaterialButton forgotPasswordButton;
    private View rootView;

    private String registrationNo;
    private String password;
    private String userRole;
    private AuthRepository authRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        rootView = findViewById(android.R.id.content);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        initializeClickListeners();
    }
    public void initializeViews()
    {

        regNoLayout = findViewById(R.id.reg_no_layout);
        passwordLayout = findViewById(R.id.password_layout);

        regNoEditText = findViewById(R.id.reg_no_edit_text);
        passwordEditText = findViewById(R.id.password_edit_text);

        loginButton = findViewById(R.id.login_button);
        forgotPasswordButton = findViewById(R.id.forgot_password_button);
        signupOptionButton = findViewById(R.id.sign_up_option_button);
        authRepository = new AuthRepository();
    }

    public void initializeClickListeners()
    {
        loginButton.setOnClickListener(this);
        forgotPasswordButton.setOnClickListener(this);
        signupOptionButton.setOnClickListener(this);
    }

    private void login()
    {
        if(validateCredentials())
        {
            if(isStudentValidRegistrationNumber(registrationNo)) { userRole = "student"; }
            else if(isTeacherValidRegistrationNumber(registrationNo)) { userRole = "teacher"; }
            String regNo = registrationNo + "@gmail.com";
            authRepository.loginUser(regNo, password,new AuthRepository.OnAuthResultListener() {
                @Override
                public void onSuccess(FirebaseUser firebaseUser) {

                    String uid = firebaseUser.getUid();
                    authRepository.getUserDetails(uid, new AuthRepository.OnUserDetailsFetchedListener() {
                        @Override
                        public void onSuccess(UserModel user) {
                            // Store in session
                            SessionManager sessionManager = new SessionManager(getApplicationContext());
                            sessionManager.saveSession(user.getUid(), user.getName(), user.getRole());

                            // Navigate to dashboard
                            navigateToDashboard(user.getRole());
                        }

                        @Override
                        public void onFailure(Exception e) {
                            showSnackBar(rootView, "Failed to load user details: " + e.getMessage());
                        }
                    });
                    navigateToDashboard(firebaseUser.getUid());
                }

                @Override
                public void onFailure(Exception e) {
                    showSnackBar(rootView, "Login failed : " + e.getMessage());
                }
            });

        }
        else
        {
            showSnackBar(rootView,"Invalid credentials");
        }
    }

    private boolean validateCredentials()
    {
        registrationNo =  Objects.requireNonNull(regNoEditText.getText()).toString().trim();
        password       =  Objects.requireNonNull(passwordEditText.getText()).toString().trim();

        return ((isStudentValidRegistrationNumber(registrationNo) || isTeacherValidRegistrationNumber(registrationNo)) && isValidPassword(password));

    }
    private void navigateToDashboard(String userId)
    {
        if(Objects.equals(userRole, "student"))
        {
            navigateToStudentDashboard(userId);
        }
        else if (Objects.equals(userRole, "teacher"))
        {
            navigateToTeacherDashboard(userId);
        }
    }
    private void navigateToSignUp()
    {
        Intent intent = new Intent(LoginActivity.this, SignUpRoleSelectionActivity.class);
        startActivity(intent);
    }
    private void navigateToForgetPassword()
    {
        Intent intent = new Intent(LoginActivity.this, ForgetPasswordActivity.class);
        startActivity(intent);
    }
    private void navigateToStudentDashboard(String userId)
    {
        Intent intent = new Intent(this, StudentDashboardActivity.class);
        intent.putExtra("userId" , userId);
        startActivity(intent);
    }
    private void navigateToTeacherDashboard(String userId)
    {
        Intent intent = new Intent(this, TeacherDashboardActivity.class);
        intent.putExtra("userId" , userId);
        startActivity(intent);
    }
    private void forgetPassword()
    {
        navigateToForgetPassword();
    }
    @Override
    public void onClick(View view) {

        int viewId = view.getId();

        if(viewId == R.id.login_button) { login(); }
        else if(viewId == R.id.sign_up_option_button) { navigateToSignUp(); }
        else if(viewId == R.id.forgot_password_button) { forgetPassword(); }
    }
}