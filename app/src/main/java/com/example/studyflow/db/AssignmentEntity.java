package com.example.studyflow.db;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "assignments")
public class AssignmentEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String title;
    public String subject;
    public String dueDate;
    public String priority;
    public int progressPercentage;
    public boolean isCompleted;

    public AssignmentEntity(@NonNull String title, String subject, String dueDate, String priority, int progressPercentage, boolean isCompleted) {
        this.title = title;
        this.subject = subject;
        this.dueDate = dueDate;
        this.priority = priority;
        this.progressPercentage = progressPercentage;
        this.isCompleted = isCompleted;
    }
}
