package com.example.studyflow.db;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "study_sessions")
public class StudySessionEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String subject;
    public int durationMinutes;
    public int xpEarned;
    public long timestamp;

    public StudySessionEntity(String subject, int durationMinutes, int xpEarned, long timestamp) {
        this.subject = subject;
        this.durationMinutes = durationMinutes;
        this.xpEarned = xpEarned;
        this.timestamp = timestamp;
    }
}
