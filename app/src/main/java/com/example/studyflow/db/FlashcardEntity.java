package com.example.studyflow.db;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "flashcards")
public class FlashcardEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String subject;
    @NonNull
    public String question;
    public String answer;

    public FlashcardEntity(String subject, @NonNull String question, String answer) {
        this.subject = subject;
        this.question = question;
        this.answer = answer;
    }
}
