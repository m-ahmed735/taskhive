package com.nextsol.taskhive.presentation.teacher.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.firebase.auth.FirebaseAuth;
import com.nextsol.taskhive.data.local.Adapters.TaskAdapter;
import com.nextsol.taskhive.data.local.Models.TeacherTaskModel;
import com.nextsol.taskhive.data.repository.TaskRepository;
import com.nextsol.taskhive.databinding.FragmentTeacherTasksBinding;
import com.nextsol.taskhive.presentation.student.TaskDetailsActivity;

import java.util.List;

public class TeacherTasksFragment extends Fragment {

    private FragmentTeacherTasksBinding binding;
    private TaskAdapter taskAdapter;
    private TaskRepository taskRepository;

    public TeacherTasksFragment() {
        // Required empty public constructor
    }

    public static TeacherTasksFragment newInstance() {
        return new TeacherTasksFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentTeacherTasksBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        taskRepository = new TaskRepository();


        setupRecyclerView();
        setupFilterDropdown();
        loadTasks(); // 👈 Load all tasks for current teacher
    }

    private void setupRecyclerView() {
        binding.recyclerViewTasks.setLayoutManager(new LinearLayoutManager(getContext()));
        taskAdapter = new TaskAdapter(); // Make sure it's using TeacherTaskModel
        binding.recyclerViewTasks.setAdapter(taskAdapter);

        taskAdapter.setOnTaskClickListener(task -> {
            Intent intent = new Intent(getContext(), TaskDetailsActivity.class);
            intent.putExtra("taskId", task.getTaskId());
            intent.putExtra("title", task.getTitle());
            intent.putExtra("description", task.getDescription());
            intent.putExtra("className", task.getClassName());
            intent.putExtra("dueDateMillis", task.getDueDateMillis());
            intent.putExtra("teacherId", task.getTeacherId());
            startActivity(intent);
        });
    }

    private void setupFilterDropdown() {
        String[] classes = {"All", "BSCS-8A", "BSCS-8B"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_dropdown_item_1line,
                classes
        );
        binding.dropdownFilter.setAdapter(adapter);

        binding.dropdownFilter.setOnClickListener(v -> binding.dropdownFilter.showDropDown());
        binding.dropdownFilter.setOnItemClickListener((parent, view, position, id) -> {
            String selectedClass = (String) parent.getItemAtPosition(position);
            if (selectedClass.equals("All")) {
                loadTasks();
            } else {
                filterTasksByClass(selectedClass);
            }
        });
    }

    private void loadTasks() {
        binding.emptyView.setVisibility(View.GONE);

        String teacherId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        taskRepository.getTasksForTeacher(teacherId, new TaskRepository.OnTasksRetrievedListener() {
            @Override
            public void onSuccess(List<TeacherTaskModel> tasks) {
                if (tasks.isEmpty()) {
                    binding.emptyView.setVisibility(View.VISIBLE);
                } else {
                    binding.emptyView.setVisibility(View.GONE);
                }
                taskAdapter.setTasks(tasks);
            }

            @Override
            public void onFailure(String error) {
                binding.emptyView.setText("Error loading tasks: " + error);
                binding.emptyView.setVisibility(View.VISIBLE);
                Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void filterTasksByClass(String className) {
        // You can implement this if needed by filtering locally:
        // OR add Firestore query by className in repository.
        // For now, we can filter from already loaded list if needed.
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
