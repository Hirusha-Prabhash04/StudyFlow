package com.example.studyflow.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface StudyFlowDao {

    @Insert
    long insertTimetable(TimetableEntity item);

    @Query("SELECT * FROM timetable ORDER BY dayOfWeek, startTime")
    List<TimetableEntity> getAllTimetable();

    @Delete
    void deleteTimetable(TimetableEntity item);

    @Insert
    long insertAssignment(AssignmentEntity assignment);

    @Update
    void updateAssignment(AssignmentEntity assignment);

    @Query("SELECT * FROM assignments ORDER BY isCompleted ASC, dueDate ASC")
    List<AssignmentEntity> getAllAssignments();

    @Delete
    void deleteAssignment(AssignmentEntity assignment);

    @Insert
    long insertNote(NoteEntity note);

    @Query("SELECT * FROM notes ORDER BY timestamp DESC")
    List<NoteEntity> getAllNotes();

    @Delete
    void deleteNote(NoteEntity note);

    @Insert
    long insertFlashcard(FlashcardEntity flashcard);

    @Query("SELECT * FROM flashcards ORDER BY id DESC")
    List<FlashcardEntity> getAllFlashcards();

    @Delete
    void deleteFlashcard(FlashcardEntity flashcard);

    @Insert
    long insertStudySession(StudySessionEntity session);

    @Query("SELECT SUM(xpEarned) FROM study_sessions")
    int getTotalXp();

    @Query("SELECT SUM(durationMinutes) FROM study_sessions")
    int getTotalStudyMinutes();

    @Query("SELECT * FROM study_sessions ORDER BY timestamp DESC")
    List<StudySessionEntity> getAllStudySessions();

    @Query("DELETE FROM timetable")
    void clearTimetable();

    @Query("DELETE FROM assignments")
    void clearAssignments();

    @Query("DELETE FROM notes")
    void clearNotes();

    @Query("DELETE FROM flashcards")
    void clearFlashcards();

    @Query("DELETE FROM study_sessions")
    void clearStudySessions();
}
