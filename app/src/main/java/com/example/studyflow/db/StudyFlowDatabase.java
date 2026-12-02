package com.example.studyflow.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {
        TimetableEntity.class,
        AssignmentEntity.class,
        NoteEntity.class,
        FlashcardEntity.class,
        StudySessionEntity.class
}, version = 1, exportSchema = false)
public abstract class StudyFlowDatabase extends RoomDatabase {

    public abstract StudyFlowDao studyFlowDao();

    private static volatile StudyFlowDatabase INSTANCE;
    public static final ExecutorService databaseExecutor = Executors.newFixedThreadPool(4);

    public static StudyFlowDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (StudyFlowDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            StudyFlowDatabase.class,
                            "studyflow.db"
                    ).build();
                }
            }
        }
        return INSTANCE;
    }
}
