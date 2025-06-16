package com.nextsol.taskhive.presentation.student.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.nextsol.taskhive.R;
import com.nextsol.taskhive.data.local.Adapters.StudentTaskAdapter;
import com.nextsol.taskhive.data.local.Models.TeacherTaskModel;
import com.nextsol.taskhive.data.local.Models.TaskSubmissionModel;
import com.nextsol.taskhive.data.repository.SubmissionRepository;
import com.nextsol.taskhive.data.repository.TaskRepository;
import com.nextsol.taskhive.data.local.Adapters.TaskAdapter;
import com.nextsol.taskhive.presentation.student.SubmitTaskActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StudentHomeFragment extends Fragment {

    private TextView greetingText;
    private Spinner classFilterSpinner;
    private RecyclerView tasksRecyclerView;
    private StudentTaskAdapter taskAdapter;

    private TaskRepository taskRepository;
    private SubmissionRepository submissionRepository;

    private List<TeacherTaskModel> allTasks = new ArrayList<>();
    private List<TeacherTaskModel> filteredTasks = new ArrayList<>();
    private List<TaskSubmissionModel> studentSubmissions = new ArrayList<>();

    private String currentStudentId = "21-arid-735"; // Replace with actual student ID from auth/session

    public StudentHomeFragment() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_student_home, container, false);

        greetingText = view.findViewById(R.id.text_greeting);
        classFilterSpinner = view.findViewById(R.id.spinner_course_selector); // Must be added to layout
        tasksRecyclerView = view.findViewById(R.id.recycler_task_list);

        taskAdapter = new StudentTaskAdapter(requireContext(), filteredTasks, studentSubmissions, currentStudentId,new StudentTaskAdapter.OnSubmitClickListener() {
            @Override
            public void onSubmitClicked(TeacherTaskModel task) {

                Intent intent = new Intent(requireContext(), SubmitTaskActivity.class);
                intent.putExtra("taskId", task.getTaskId());
                intent.putExtra("taskTitle", task.getTitle());
                intent.putExtra("className", task.getClassName());
                intent.putExtra("teacherId", task.getTeacherId());
                startActivity(intent);
                // Open submission dialog/fragment/activity here
            }
        });
        tasksRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        tasksRecyclerView.setAdapter(taskAdapter);

        taskRepository = new TaskRepository();
        submissionRepository = new SubmissionRepository();

        fetchTasksAndSubmissions();

        return view;
    }

    private void fetchTasksAndSubmissions() {
        taskRepository.getAllTasks(new TaskRepository.OnTasksRetrievedListener() {
            @Override
            public void onSuccess(List<TeacherTaskModel> tasks) {
                allTasks.clear();
                allTasks.addAll(tasks);
                setupSpinner();

                // Fetch submissions after tasks
                submissionRepository.getSubmissionsForStudent(currentStudentId, new SubmissionRepository.OnSubmissionsRetrievedListener() {
                    @Override
                    public void onSuccess(List<TaskSubmissionModel> submissions) {
                        studentSubmissions.clear();
                        studentSubmissions.addAll(submissions);
                        filterTasksByClass(getSelectedClass());
                    }

                    @Override
                    public void onFailure(String error) {
                        Toast.makeText(getContext(), "Failed to load submissions", Toast.LENGTH_SHORT).show();
                    }
                });
            }

            @Override
            public void onFailure(String error) {
                Toast.makeText(getContext(), "Failed to load tasks", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupSpinner() {
        Set<String> classSet = new HashSet<>();
        for (TeacherTaskModel task : allTasks) {
            classSet.add(task.getClassName());
        }
        List<String> classList = new ArrayList<>(classSet);

        if (classList.isEmpty()) {
            classList.add("No Classes Found");
        }

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, classList);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        classFilterSpinner.setAdapter(spinnerAdapter);

        classFilterSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterTasksByClass(classList.get(position));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // No action needed
            }
        });
    }

    private String getSelectedClass() {
        return classFilterSpinner.getSelectedItem() != null ? classFilterSpinner.getSelectedItem().toString() : "";
    }

    private void filterTasksByClass(String className) {
        filteredTasks.clear();
        for (TeacherTaskModel task : allTasks) {
            if (task.getClassName().equals(className)) {
                filteredTasks.add(task);
            }
        }
        taskAdapter.notifyDataSetChanged();
    }
}
