package com.nextsol.taskhive.presentation.common;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.nextsol.taskhive.R;
import com.nextsol.taskhive.presentation.auth.LoginActivity;

public class LoginRoleSelectionActivity extends AppCompatActivity implements View.OnClickListener {

    private MaterialButton studentRoleButton;
    private MaterialButton teacherRoleButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_role_selection);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        initializeListeners();
    }

    private void  initializeViews()
    {
        studentRoleButton = findViewById(R.id.role_student);
        teacherRoleButton = findViewById(R.id.role_teacher);
    }

    private void initializeListeners()
    {
        studentRoleButton.setOnClickListener(this);
        teacherRoleButton.setOnClickListener(this);
    }

    private void navigateToLogin(String role)
    {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.putExtra("role", role);
        startActivity(intent);
    }
    @Override
    public void onClick(View view) {

        int viewId = view.getId();

        if (viewId == R.id.role_teacher) { navigateToLogin("teacher"); }
        else if(viewId == R.id.role_student) { navigateToLogin("student"); }

    }
}