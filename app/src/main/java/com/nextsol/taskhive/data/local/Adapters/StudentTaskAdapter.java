package com.nextsol.taskhive.data.local.Adapters;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nextsol.taskhive.R;
import com.nextsol.taskhive.data.local.Models.TeacherTaskModel;
import com.nextsol.taskhive.data.local.Models.TaskSubmissionModel;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class StudentTaskAdapter extends RecyclerView.Adapter<StudentTaskAdapter.TaskViewHolder> {

    private final OnSubmitClickListener listener;
    private final Context context;
    private final List<TeacherTaskModel> tasks;
    private final List<TaskSubmissionModel> submissions;
    private final String studentId;

    public StudentTaskAdapter(Context context, List<TeacherTaskModel> tasks, List<TaskSubmissionModel> submissions,String studentId,OnSubmitClickListener listener) {
        this.context = context;
        this.tasks = tasks;
        this.submissions = submissions;
        this.studentId = studentId;
        this.listener = listener;
    }
    public interface OnSubmitClickListener {
        void onSubmitClicked(TeacherTaskModel task);
    }


    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_graded_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TeacherTaskModel task = tasks.get(position);

        holder.title.setText(task.getTitle());
        holder.className.setText(task.getClassName());


        String dueDate = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                .format(task.getDueDateMillis());
        holder.dueDate.setText("Due: " + dueDate);

        TaskSubmissionModel submission = getSubmissionForTask(task.getTaskId());

        if (submission != null) {
            if (submission.getMarks() >-1) {
                holder.status.setText("Marked");
                holder.marks.setVisibility(View.VISIBLE);
                holder.marks.setText("Marks: " + submission.getMarks() + " / 100" );
                holder.submitBtn.setVisibility(View.GONE);
            } else {
                holder.status.setText("Submitted");
                holder.marks.setVisibility(View.GONE);
                holder.submitBtn.setVisibility(View.GONE);
            }
        } else {
            holder.status.setText("Not Submitted");
            holder.marks.setVisibility(View.GONE);
            holder.submitBtn.setVisibility(View.VISIBLE);
            holder.submitBtn.setOnClickListener(v -> listener.onSubmitClicked(task));

        }
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    private TaskSubmissionModel getSubmissionForTask(String taskId) {
        for (TaskSubmissionModel sub : submissions) {
            if (sub.getTaskId().equals(taskId) && sub.getStudentId().equals(studentId)) {
                return sub;
            }
        }
        return null;
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {

        TextView title, className, dueDate, status, marks;
        Button submitBtn;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.text_task_title);
            className = itemView.findViewById(R.id.text_class_name);
            dueDate = itemView.findViewById(R.id.text_graded_date);
            status = itemView.findViewById(R.id.task_status);
            marks = itemView.findViewById(R.id.task_marks);
            submitBtn = itemView.findViewById(R.id.btn_submit_task);
        }
    }
}
