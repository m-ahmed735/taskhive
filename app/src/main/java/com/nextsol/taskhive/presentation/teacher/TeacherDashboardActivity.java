package com.nextsol.taskhive.presentation.teacher;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.nextsol.taskhive.R;
import com.nextsol.taskhive.presentation.teacher.fragments.TeacherCalendarFragment;

import com.nextsol.taskhive.presentation.teacher.fragments.TeacherProfileFragment;
import com.nextsol.taskhive.presentation.teacher.fragments.TeacherSubmissionsFragment;
import com.nextsol.taskhive.presentation.teacher.fragments.TeacherTasksFragment;


public class TeacherDashboardActivity extends AppCompatActivity {

    private MaterialToolbar toolbar;
    private FloatingActionButton fab;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
      //  EdgeToEdge.enable(this);
        setContentView(R.layout.activity_teacher_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setupToolbar();
        setupBottomNavigation();
        setupFab();

        // Show the default fragment
        loadFragment(new TeacherTasksFragment());

    }
    private void initializeViews() {
        toolbar = findViewById(R.id.toolbar);
        fab = findViewById(R.id.fab_create_task);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("TaskHive");
    }

    private void setupBottomNavigation() {
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_tasks) {
                fab.setVisibility(View.VISIBLE);
                loadFragment(new TeacherTasksFragment());
                return true;
            } else if (itemId == R.id.nav_submissions) {
                fab.setVisibility(View.GONE);
                loadFragment(new TeacherSubmissionsFragment());
                return true;
            } else if (itemId == R.id.nav_calendar) {
                fab.setVisibility(View.GONE);
                loadFragment(new TeacherCalendarFragment());
                return true;
            } else if (itemId == R.id.nav_profile) {
                fab.setVisibility(View.GONE);
                loadFragment(new TeacherProfileFragment());
                return true;
            }
            return false;
        });
    }

    private void setupFab() {
        fab.setOnClickListener(v -> {
            // TODO: Open activity or dialog to create new task
            startActivity(new Intent(TeacherDashboardActivity.this, CreateTaskActivity.class));
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}