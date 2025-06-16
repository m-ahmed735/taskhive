package com.nextsol.taskhive.presentation.teacher;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;
import com.google.firebase.auth.FirebaseAuth;
import com.nextsol.taskhive.R;
import com.nextsol.taskhive.data.local.Models.TaskModel;
import com.nextsol.taskhive.data.local.Models.TeacherTaskModel;
import com.nextsol.taskhive.data.repository.TaskRepository;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

import com.nextsol.taskhive.presentation.util.MessageUtils;

public class CreateTaskActivity extends AppCompatActivity {

    private TextInputEditText inputTitle, inputDescription, inputDueDate, inputDueTime;
    private AutoCompleteTextView inputClass;
    private MaterialButton btnCreate;

    private Calendar selectedDateTime = Calendar.getInstance();
    private TaskRepository taskRepository;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_task);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inputTitle = findViewById(R.id.input_title);
        inputDescription = findViewById(R.id.input_description);
        inputClass = findViewById(R.id.input_class);
        inputDueDate = findViewById(R.id.input_due_date);
        inputDueTime = findViewById(R.id.input_due_time);
        btnCreate = findViewById(R.id.btn_create_task);

        taskRepository = new TaskRepository();

        setupDropdown();
        setupDatePicker();
        setupTimePicker();

        btnCreate.setOnClickListener(v -> submitTask());
    }

    private void setupDropdown() {
        String[] classes = {"BSCS-8A", "BSCS-8B", "BSIT-7A"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, classes);
        inputClass.setAdapter(adapter);
    }

    private void setupDatePicker() {
        inputDueDate.setOnClickListener(v -> {
            MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                    .setTitleText("Select Due Date")
                    .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                    .build();

            datePicker.show(getSupportFragmentManager(), "DATE_PICKER");
            datePicker.addOnPositiveButtonClickListener(selection -> {
                selectedDateTime.setTimeInMillis(selection);
                inputDueDate.setText(new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(selection));
            });
        });
    }

    private void setupTimePicker() {
        inputDueTime.setOnClickListener(v -> {
            MaterialTimePicker timePicker = new MaterialTimePicker.Builder()
                    .setTimeFormat(TimeFormat.CLOCK_12H)
                    .setHour(12)
                    .setMinute(0)
                    .setTitleText("Select Due Time")
                    .build();

            timePicker.show(getSupportFragmentManager(), "TIME_PICKER");
            timePicker.addOnPositiveButtonClickListener(dialog -> {
                selectedDateTime.set(Calendar.HOUR_OF_DAY, timePicker.getHour());
                selectedDateTime.set(Calendar.MINUTE, timePicker.getMinute());

                int hour = timePicker.getHour();
                int minute = timePicker.getMinute();

                String amPm = hour >= 12 ? "PM" : "AM";
                int hour12Format = (hour % 12 == 0) ? 12 : (hour % 12);

                inputDueTime.setText(String.format(Locale.getDefault(), "%02d:%02d %s", hour12Format, minute, amPm));
            });

        });
    }

    private void submitTask() {
        String title = inputTitle.getText().toString().trim();
        String description = inputDescription.getText().toString().trim();
        String className = inputClass.getText().toString().trim();

        if (title.isEmpty() || className.isEmpty()) {
            MessageUtils.showSnackBar(btnCreate, "Title and class are required");
            return;
        }

        TeacherTaskModel newTask = new TeacherTaskModel(
                UUID.randomUUID().toString(),
                title,
                description,
                className,
                selectedDateTime.getTimeInMillis(),
                Objects.requireNonNull(FirebaseAuth.getInstance().getCurrentUser()).getUid()
        );

        taskRepository.createTask(newTask, new TaskRepository.OnTaskCreatedListener() {
            @Override
            public void onSuccess() {
                Toast.makeText(CreateTaskActivity.this, "Task Created!", Toast.LENGTH_SHORT).show();
                finish();
            }

            @Override
            public void onFailure(String error) {
                MessageUtils.showSnackBar(btnCreate, "Error: " + error);
            }
        });
    }
}