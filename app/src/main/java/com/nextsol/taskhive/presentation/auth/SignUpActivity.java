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
import com.nextsol.taskhive.presentation.common.SignUpRoleSelectionActivity;
import com.nextsol.taskhive.presentation.util.MessageUtils;
import com.nextsol.taskhive.presentation.util.InputValidator;

import java.util.Objects;

public class SignUpActivity extends AppCompatActivity implements View.OnClickListener {

    private TextInputLayout regNoLayout;
    private TextInputLayout nameLayout;
    private TextInputLayout emailLayout;
    private TextInputLayout passwordLayout;
    private TextInputEditText regNoEditText;
    private TextInputEditText nameEditText;
    private TextInputEditText emailEditText;
    private TextInputEditText passwordEditText;
    private MaterialButton signUpButton;
    private MaterialButton loginOptionButton;
    private View rootView;

    private String userRole;
    private AuthRepository authRepository;

    private String registrationNo;
    private String emailAddress;
    private String password;
    private String userName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        rootView = findViewById(android.R.id.content);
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
        regNoLayout = findViewById(R.id.reg_no_layout);
        nameLayout  = findViewById(R.id.name_layout);
        emailLayout = findViewById(R.id.gmail_layout);
        passwordLayout = findViewById(R.id.password_layout);

        regNoEditText = findViewById(R.id.reg_no_edit_text);
        nameEditText  = findViewById(R.id.name_edit_text);
        emailEditText = findViewById(R.id.gmail_edit_text);
        passwordEditText = findViewById(R.id.password_edit_text);

        signUpButton  = findViewById(R.id.sign_up_button);
        loginOptionButton = findViewById(R.id.login_option_button);

        authRepository = new AuthRepository();
        userRole = getIntent().getStringExtra("role");
    }

    private void initializeClickListeners()
    {
        signUpButton.setOnClickListener(this);
        loginOptionButton.setOnClickListener(this);
    }


    private void signUp()
    {
        if(validateCredentials())
        {
            registerUser();
        }
        else
        {
            showSnackBar(rootView,"Invalid credentials");
        }
    }
    private void navigateToLogin()
    {
        Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
        startActivity(intent);
    }

    private boolean validateCredentials()
    {
        registrationNo =  Objects.requireNonNull(regNoEditText.getText()).toString().trim();
        emailAddress   =  Objects.requireNonNull(emailEditText.getText()).toString().trim();
        password       =  Objects.requireNonNull(passwordEditText.getText()).toString().trim();
        userName       =  Objects.requireNonNull(nameEditText.getText()).toString().trim();
        if (Objects.equals(userRole, "student"))
        { return (isStudentValidRegistrationNumber(registrationNo) && isValidPassword(password) && isValidName(userName)); }
        else if (Objects.equals(userRole, "teacher"))
        { return (isTeacherValidRegistrationNumber(registrationNo) && isValidPassword(password) && isValidName(userName)); }

        return false;
    }

    private void registerUser()
    {
        String regNo = registrationNo + "@gmail.com";
        authRepository.registerUser(regNo, password, new AuthRepository.OnAuthResultListener() {
            @Override
            public void onSuccess(FirebaseUser firebaseUser) {
                // Create user model and store to Firestore
                UserModel user = new UserModel(firebaseUser.getUid(),regNo, userName, emailAddress, userRole);

                authRepository.saveUserToFirestore(user, new AuthRepository.OnFirestoreResultListener() {
                    @Override
                    public void onSuccess() {
                        showSnackBar(rootView, "User created successfully");
                        navigateToLogin();
                    }

                    @Override
                    public void onFailure(Exception e) {
                        showSnackBar(rootView, "Error saving user : " + e.getMessage());
                    }
                });
            }

            @Override
            public void onFailure(Exception e) {
                showSnackBar(rootView, "Signup failed : " + e.getMessage());
            }
        });
    }


    @Override
    public void onClick(View view)
    {

        int viewId = view.getId();

        if(viewId == R.id.sign_up_button) { signUp(); }
        else if(viewId == R.id.login_option_button) { navigateToLogin(); }
    }


}