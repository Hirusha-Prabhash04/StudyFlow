package com.example.studyflow.db;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "notes")
public class NoteEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String title;
    public String subject;
    public String content;
    public long timestamp;

    public NoteEntity(@NonNull String title, String subject, String content, long timestamp) {
        this.title = title;
        this.subject = subject;
        this.content = content;
        this.timestamp = timestamp;
    }
}
