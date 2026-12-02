package com.example.studyflow.db;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "timetable")
public class TimetableEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String subjectName;
    public String dayOfWeek;
    public String startTime;
    public String endTime;
    public String roomNumber;

    public TimetableEntity(@NonNull String subjectName, String dayOfWeek, String startTime, String endTime, String roomNumber) {
        this.subjectName = subjectName;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.roomNumber = roomNumber;
    }
}
