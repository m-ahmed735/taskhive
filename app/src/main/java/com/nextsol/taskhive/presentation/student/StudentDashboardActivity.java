package com.nextsol.taskhive.presentation.student;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;


import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.nextsol.taskhive.R;
import com.nextsol.taskhive.data.local.Adapters.AnnouncementAdapter;
import com.nextsol.taskhive.data.local.Adapters.GradedTaskAdapter;
import com.nextsol.taskhive.data.local.Adapters.QuickStatAdapter;
import com.nextsol.taskhive.data.local.Adapters.TaskAdapter;
import com.nextsol.taskhive.data.local.Models.Announcement;
import com.nextsol.taskhive.data.local.Models.GradedTask;
import com.nextsol.taskhive.data.local.Models.QuickStat;
import com.nextsol.taskhive.data.local.Models.Task;
import com.nextsol.taskhive.presentation.auth.LoginActivity;
import com.nextsol.taskhive.presentation.student.fragments.NotificationFragment;
import com.nextsol.taskhive.presentation.student.fragments.ProfileFragment;
import com.nextsol.taskhive.presentation.student.fragments.StudentHomeFragment;

public class StudentDashboardActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private BottomNavigationView bottomNavigationView;
    private TextView toolbarTitle;
    private ImageView menuIcon, notificationIcon, profileIcon;
    private View notificationBadge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right,0);
            return insets;

        });

        setupViews();
        setupListeners();
        setupBottomNavigation();
    }

    private void setupViews() {
        toolbar = findViewById(R.id.toolbar);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        toolbarTitle = findViewById(R.id.toolbar_title);
        menuIcon = findViewById(R.id.menu_icon);
        notificationIcon = findViewById(R.id.notification_icon);
        profileIcon = findViewById(R.id.profile_icon);
        notificationBadge = findViewById(R.id.notification_badge);
    }

    private void setupListeners() {
        menuIcon.setOnClickListener(v -> {
            // Handle drawer or menu toggle here
            // Example: Toast.makeText(this, "Menu Clicked", Toast.LENGTH_SHORT).show();
        });

        notificationIcon.setOnClickListener(v -> {
            loadFragment(new NotificationFragment(), "Notifications");
            bottomNavigationView.setSelectedItemId(R.id.nav_notifications);
        });

        profileIcon.setOnClickListener(v -> {
            loadFragment(new ProfileFragment(), "Profile");
            bottomNavigationView.setSelectedItemId(R.id.nav_profile);
        });
    }

    private void setupBottomNavigation() {
        loadFragment(new StudentHomeFragment(), "Home");
      //  bottomNavigationView.inflateMenu(R.id.bott);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            String title = "";

            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                selectedFragment = new StudentHomeFragment();
                title = "Home";
            } else if (itemId == R.id.nav_notifications) {
                selectedFragment = new NotificationFragment();
                title = "Notifications";
            } else if (itemId == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
                title = "Profile";
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment, title);
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment, String title) {
        getSupportFragmentManager().beginTransaction()
                .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                .replace(R.id.fragment_container, fragment)
                .commit();
        toolbarTitle.setText(title);
    }

    @Override
    public void onBackPressed() {
        // Optional: Handle back stack or default behavior
        Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.fragment_container);
        if (!(currentFragment instanceof StudentHomeFragment)) {
            bottomNavigationView.setSelectedItemId(R.id.nav_home);
        } else {
            super.onBackPressed();
        }
    }
}

/*
    private void initializeComponents()
    {
        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Initialize UI elements
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        // Remove default title as we have a custom TextView for it
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        textGreeting = findViewById(R.id.text_greeting);
        notificationBadge = findViewById(R.id.notification_badge);
       // If included

        recyclerQuickStats = findViewById(R.id.recycler_quick_stats);
        recyclerUpcomingDeadlines = findViewById(R.id.recycler_upcoming_deadlines);
        recyclerRecentlyGraded = findViewById(R.id.recycler_recently_graded);
        recyclerAnnouncements = findViewById(R.id.recycler_announcements); // If included
        bottomNavigationView = findViewById(R.id.bottom_navigation);


    }

    private void setAdapters()
    {
        // Quick Stats
        recyclerQuickStats.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        quickStatAdapter = new QuickStatAdapter(new ArrayList<>());
        recyclerQuickStats.setAdapter(quickStatAdapter);

        String hh = "df";
        // Upcoming Deadlines
        /*recyclerUpcomingDeadlines.setLayoutManager(new LinearLayoutManager(this));
        upcomingTaskAdapter = new TaskAdapter(new ArrayList<>(), task -> {
            // Handle task item click (e.g., open TaskDetailsActivity)
            Intent intent = new Intent(StudentDashboardActivity.this, TaskDetailsActivity.class);
           // intent.putExtra("taskId",); // Assuming Task model has an ID
            startActivity(intent);
        });
        recyclerUpcomingDeadlines.setAdapter(upcomingTaskAdapter);



        recyclerRecentlyGraded.setLayoutManager(new LinearLayoutManager(this));
        gradedTaskAdapter = new GradedTaskAdapter(new ArrayList<>(), gradedTask -> {
            // Handle graded task item click (e.g., open TaskDetailsActivity with grade focus)
            Intent intent = new Intent(StudentDashboardActivity.this, TaskDetailsActivity.class);
            intent.putExtra("taskId", gradedTask.getTaskId()); // Assuming GradedTask model has Task ID
            intent.putExtra("showGrade", true); // Hint to show grade section
            startActivity(intent);
        });
        recyclerRecentlyGraded.setAdapter(gradedTaskAdapter);

        // Latest Announcements (Optional)
        if (recyclerAnnouncements != null) {
            recyclerAnnouncements.setLayoutManager(new LinearLayoutManager(this));
            announcementAdapter = new AnnouncementAdapter(new ArrayList<>(), announcement -> {
                // Handle announcement item click
                // Intent intent = new Intent(StudentDashboardActivity.this, AnnouncementDetailsActivity.class);
                // intent.putExtra("announcementId", announcement.getId());
                // startActivity(intent);
                Toast.makeText(StudentDashboardActivity.this, "Announcement: " + announcement.getTitle(), Toast.LENGTH_SHORT).show();
            });
            recyclerAnnouncements.setAdapter(announcementAdapter);
        }
    }

    private void setListeners()
    {
        menuIcon.setOnClickListener(v -> openNavigationDrawer()); // Implement this method
        notificationIcon.setOnClickListener(v -> {
            startActivity(new Intent(StudentDashboardActivity.this, NotificationsActivity.class));
            // Clear badge once notifications are viewed
            notificationBadge.setVisibility(View.GONE);
        });
        profileIcon.setOnClickListener(v -> startActivity(new Intent(StudentDashboardActivity.this, StudentProfileActivity.class)));

        btnViewAllUpcoming.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, MyTasksActivity.class);
            intent.putExtra("filter", "upcoming");
            startActivity(intent);
        });
        btnViewAllGraded.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, MyTasksActivity.class);
            intent.putExtra("filter", "graded");
            startActivity(intent);
        });
        if (btnViewAllAnnouncements != null) {
            btnViewAllAnnouncements.setOnClickListener(v -> {
                startActivity(new Intent(StudentDashboardActivity.this, AnnouncementsActivity.class));
            });
        }


        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                // Already on dashboard, do nothing or refresh
                return true;
            } else if (itemId == R.id.nav_tasks) {
                startActivity(new Intent(StudentDashboardActivity.this, MyTasksActivity.class));
                return true;
            } else if (itemId == R.id.nav_notifications) {
                startActivity(new Intent(StudentDashboardActivity.this, NotificationsActivity.class));
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(StudentDashboardActivity.this, StudentProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    private void loadStudentData() {
        FirebaseUser user = mAuth.getCurrentUser();
        /*
        if (user != null) {
            // Fetch student's full name from Firestore 'users' collection
            db.collection("users").document(user.getUid())
                    .get()
                    .addOnSuccessListener(documentSnapshot -> {
                        if (documentSnapshot.exists()) {
                            String studentName = documentSnapshot.getString("name");
                            if (studentName != null && !studentName.isEmpty()) {
                                textGreeting.setText("Hello, " + studentName.split(" ")[0] + "!"); // Show first name only
                            } else {
                                textGreeting.setText("Hello, Student!");
                            }
                        } else {
                            textGreeting.setText("Hello, User!");
                        }
                    })
                    .addOnFailureListener(e -> {
                        textGreeting.setText("Hello, User!");
                        Toast.makeText(this, "Failed to load user data.", Toast.LENGTH_SHORT).show();
                    });
        } else {
            // Handle case where user is not logged in (redirect to login)
            startActivity(new Intent(StudentDashboardActivity.this, LoginActivity.class));
            finish();
        }


    }



    private void loadQuickStats() {
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) return;

        String studentId = user.getUid();
        List<QuickStat> stats = new ArrayList<>();

        // Example: Query for 'due soon' tasks (e.g., due in next 7 days)
        db.collection("tasks")
                .whereEqualTo("assignedTo", studentId)
                .whereLessThanOrEqualTo("dueDate", System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000L) // Next 7 days
                .whereEqualTo("status", "assigned") // Not yet submitted
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    int dueSoonCount = queryDocumentSnapshots.size();
                    stats.add(new QuickStat("Due Soon", dueSoonCount, R.drawable.ic_clock));

                    // Example: Query for 'overdue' tasks
                    db.collection("tasks")
                            .whereEqualTo("assignedTo", studentId)
                            .whereLessThan("dueDate", System.currentTimeMillis())
                            .whereEqualTo("status", "assigned")
                            .get()
                            .addOnSuccessListener(overdueSnapshots -> {
                                int overdueCount = overdueSnapshots.size();
                                stats.add(new QuickStat("Overdue", overdueCount, R.drawable.ic_warning)); // You need ic_warning
                                quickStatAdapter.updateData(stats);
                            });
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error loading quick stats.", Toast.LENGTH_SHORT).show();
                    quickStatAdapter.updateData(stats); // Show what we have
                });
    }

    private void loadUpcomingDeadlines() {
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) return;

        String studentId = user.getUid();
        // Fetch tasks assigned to this student that are not yet submitted and ordered by due date
        db.collection("tasks")
                .whereEqualTo("assignedTo", studentId)
                .whereEqualTo("status", "assigned") // Assuming 'assigned' status means not yet submitted
                .orderBy("dueDate")
                .limit(5) // Limit to top 5 upcoming tasks
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    List<Task> tasks = new ArrayList<>();
                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                        tasks.add(document.toObject(Task.class)); // Map Firestore document to your Task model
                    }
                    upcomingTaskAdapter.updateData(tasks);
                    if (tasks.isEmpty()) {
                        // Show an empty state message (e.g., a TextView)
                        // findViewById(R.id.text_no_upcoming_tasks).setVisibility(View.VISIBLE);
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error loading upcoming tasks.", Toast.LENGTH_SHORT).show();
                });
    }

    private void loadRecentlyGradedTasks() {
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) return;

        String studentId = user.getUid();
        // Fetch submitted tasks for this student that have been graded, ordered by graded date descending
        db.collection("submissions")
                .whereEqualTo("studentId", studentId)
                .whereEqualTo("status", "graded")
                .orderBy("gradedAt", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .limit(5) // Limit to top 5 recently graded
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    List<GradedTask> gradedTasks = new ArrayList<>();
                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                        // You'll likely need to fetch Task details for the title, etc., based on taskId in submission
                        GradedTask gradedTask = document.toObject(GradedTask.class);
                        // This is simplified: in reality, you might fetch task details separately
                        // For now, assume GradedTask model has enough info for display
                        gradedTasks.add(gradedTask);
                    }
                    gradedTaskAdapter.updateData(gradedTasks);
                    if (gradedTasks.isEmpty()) {
                        // Show empty state
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error loading graded tasks.", Toast.LENGTH_SHORT).show();
                });
    }

    private void loadLatestAnnouncements() {
        // This is an optional section. Adjust based on your needs.
        // Fetch announcements, perhaps from a 'announcements' collection
        // Limit to 3 latest global or course-specific announcements
        if (recyclerAnnouncements == null) return; // Skip if section not enabled in layout
        db.collection("announcements")
                .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .limit(3)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    List<Announcement> announcements = new ArrayList<>();
                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                        announcements.add(document.toObject(Announcement.class));
                    }
                    announcementAdapter.updateData(announcements);
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error loading announcements.", Toast.LENGTH_SHORT).show();
                });
    }

    private void checkUnreadNotifications() {
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) return;

        // Query your 'notifications' collection for unread notifications for this user
        db.collection("notifications")
                .whereEqualTo("userId", user.getUid())
                .whereEqualTo("read", false)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    int unreadCount = queryDocumentSnapshots.size();
                    if (unreadCount > 0) {
                        notificationBadge.setText(String.valueOf(unreadCount));
                        notificationBadge.setVisibility(View.VISIBLE);
                    } else {
                        notificationBadge.setVisibility(View.GONE);
                    }
                })
                .addOnFailureListener(e -> {
                    // Log error, but don't prevent dashboard from loading
                });
    }

    private void openNavigationDrawer() {
        // Implement opening your Navigation Drawer here
        // This typically involves a DrawerLayout in your activity_student_dashboard.xml
        // For example:
        // DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        // drawerLayout.openDrawer(GravityCompat.START);
        Toast.makeText(this, "Navigation Drawer will open", Toast.LENGTH_SHORT).show();
    }
    private void loadData()
    {
        loadStudentData();


        loadQuickStats();
        loadUpcomingDeadlines();
        loadRecentlyGradedTasks();
        loadLatestAnnouncements(); // If included
        checkUnreadNotifications();

    }


    @Override
    protected void onResume() {
        super.onResume();
         Refresh data when returning to the dashboard

       loadQuickStats();
        loadUpcomingDeadlines();
        loadRecentlyGradedTasks();
        loadLatestAnnouncements();
        checkUnreadNotifications();

    }

 */


