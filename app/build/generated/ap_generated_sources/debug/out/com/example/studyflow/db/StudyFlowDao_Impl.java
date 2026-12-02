package com.example.studyflow.db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class StudyFlowDao_Impl implements StudyFlowDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TimetableEntity> __insertionAdapterOfTimetableEntity;

  private final EntityInsertionAdapter<AssignmentEntity> __insertionAdapterOfAssignmentEntity;

  private final EntityInsertionAdapter<NoteEntity> __insertionAdapterOfNoteEntity;

  private final EntityInsertionAdapter<FlashcardEntity> __insertionAdapterOfFlashcardEntity;

  private final EntityInsertionAdapter<StudySessionEntity> __insertionAdapterOfStudySessionEntity;

  private final EntityDeletionOrUpdateAdapter<TimetableEntity> __deletionAdapterOfTimetableEntity;

  private final EntityDeletionOrUpdateAdapter<AssignmentEntity> __deletionAdapterOfAssignmentEntity;

  private final EntityDeletionOrUpdateAdapter<NoteEntity> __deletionAdapterOfNoteEntity;

  private final EntityDeletionOrUpdateAdapter<FlashcardEntity> __deletionAdapterOfFlashcardEntity;

  private final EntityDeletionOrUpdateAdapter<AssignmentEntity> __updateAdapterOfAssignmentEntity;

  private final SharedSQLiteStatement __preparedStmtOfClearTimetable;

  private final SharedSQLiteStatement __preparedStmtOfClearAssignments;

  private final SharedSQLiteStatement __preparedStmtOfClearNotes;

  private final SharedSQLiteStatement __preparedStmtOfClearFlashcards;

  private final SharedSQLiteStatement __preparedStmtOfClearStudySessions;

  public StudyFlowDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTimetableEntity = new EntityInsertionAdapter<TimetableEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `timetable` (`id`,`subjectName`,`dayOfWeek`,`startTime`,`endTime`,`roomNumber`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final TimetableEntity entity) {
        statement.bindLong(1, entity.id);
        if (entity.subjectName == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.subjectName);
        }
        if (entity.dayOfWeek == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.dayOfWeek);
        }
        if (entity.startTime == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.startTime);
        }
        if (entity.endTime == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.endTime);
        }
        if (entity.roomNumber == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.roomNumber);
        }
      }
    };
    this.__insertionAdapterOfAssignmentEntity = new EntityInsertionAdapter<AssignmentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `assignments` (`id`,`title`,`subject`,`dueDate`,`priority`,`progressPercentage`,`isCompleted`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final AssignmentEntity entity) {
        statement.bindLong(1, entity.id);
        if (entity.title == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.title);
        }
        if (entity.subject == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.subject);
        }
        if (entity.dueDate == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.dueDate);
        }
        if (entity.priority == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.priority);
        }
        statement.bindLong(6, entity.progressPercentage);
        final int _tmp = entity.isCompleted ? 1 : 0;
        statement.bindLong(7, _tmp);
      }
    };
    this.__insertionAdapterOfNoteEntity = new EntityInsertionAdapter<NoteEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `notes` (`id`,`title`,`subject`,`content`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final NoteEntity entity) {
        statement.bindLong(1, entity.id);
        if (entity.title == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.title);
        }
        if (entity.subject == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.subject);
        }
        if (entity.content == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.content);
        }
        statement.bindLong(5, entity.timestamp);
      }
    };
    this.__insertionAdapterOfFlashcardEntity = new EntityInsertionAdapter<FlashcardEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `flashcards` (`id`,`subject`,`question`,`answer`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final FlashcardEntity entity) {
        statement.bindLong(1, entity.id);
        if (entity.subject == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.subject);
        }
        if (entity.question == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.question);
        }
        if (entity.answer == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.answer);
        }
      }
    };
    this.__insertionAdapterOfStudySessionEntity = new EntityInsertionAdapter<StudySessionEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `study_sessions` (`id`,`subject`,`durationMinutes`,`xpEarned`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final StudySessionEntity entity) {
        statement.bindLong(1, entity.id);
        if (entity.subject == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.subject);
        }
        statement.bindLong(3, entity.durationMinutes);
        statement.bindLong(4, entity.xpEarned);
        statement.bindLong(5, entity.timestamp);
      }
    };
    this.__deletionAdapterOfTimetableEntity = new EntityDeletionOrUpdateAdapter<TimetableEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `timetable` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final TimetableEntity entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__deletionAdapterOfAssignmentEntity = new EntityDeletionOrUpdateAdapter<AssignmentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `assignments` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final AssignmentEntity entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__deletionAdapterOfNoteEntity = new EntityDeletionOrUpdateAdapter<NoteEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `notes` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final NoteEntity entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__deletionAdapterOfFlashcardEntity = new EntityDeletionOrUpdateAdapter<FlashcardEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `flashcards` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final FlashcardEntity entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfAssignmentEntity = new EntityDeletionOrUpdateAdapter<AssignmentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `assignments` SET `id` = ?,`title` = ?,`subject` = ?,`dueDate` = ?,`priority` = ?,`progressPercentage` = ?,`isCompleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final AssignmentEntity entity) {
        statement.bindLong(1, entity.id);
        if (entity.title == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.title);
        }
        if (entity.subject == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.subject);
        }
        if (entity.dueDate == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.dueDate);
        }
        if (entity.priority == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.priority);
        }
        statement.bindLong(6, entity.progressPercentage);
        final int _tmp = entity.isCompleted ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.id);
      }
    };
    this.__preparedStmtOfClearTimetable = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM timetable";
        return _query;
      }
    };
    this.__preparedStmtOfClearAssignments = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM assignments";
        return _query;
      }
    };
    this.__preparedStmtOfClearNotes = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM notes";
        return _query;
      }
    };
    this.__preparedStmtOfClearFlashcards = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM flashcards";
        return _query;
      }
    };
    this.__preparedStmtOfClearStudySessions = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM study_sessions";
        return _query;
      }
    };
  }

  @Override
  public long insertTimetable(final TimetableEntity item) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfTimetableEntity.insertAndReturnId(item);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public long insertAssignment(final AssignmentEntity assignment) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfAssignmentEntity.insertAndReturnId(assignment);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public long insertNote(final NoteEntity note) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfNoteEntity.insertAndReturnId(note);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public long insertFlashcard(final FlashcardEntity flashcard) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfFlashcardEntity.insertAndReturnId(flashcard);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public long insertStudySession(final StudySessionEntity session) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfStudySessionEntity.insertAndReturnId(session);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteTimetable(final TimetableEntity item) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfTimetableEntity.handle(item);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAssignment(final AssignmentEntity assignment) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfAssignmentEntity.handle(assignment);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteNote(final NoteEntity note) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfNoteEntity.handle(note);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteFlashcard(final FlashcardEntity flashcard) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfFlashcardEntity.handle(flashcard);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateAssignment(final AssignmentEntity assignment) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfAssignmentEntity.handle(assignment);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void clearTimetable() {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfClearTimetable.acquire();
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfClearTimetable.release(_stmt);
    }
  }

  @Override
  public void clearAssignments() {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfClearAssignments.acquire();
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfClearAssignments.release(_stmt);
    }
  }

  @Override
  public void clearNotes() {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfClearNotes.acquire();
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfClearNotes.release(_stmt);
    }
  }

  @Override
  public void clearFlashcards() {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfClearFlashcards.acquire();
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfClearFlashcards.release(_stmt);
    }
  }

  @Override
  public void clearStudySessions() {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfClearStudySessions.acquire();
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfClearStudySessions.release(_stmt);
    }
  }

  @Override
  public List<TimetableEntity> getAllTimetable() {
    final String _sql = "SELECT * FROM timetable ORDER BY dayOfWeek, startTime";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfSubjectName = CursorUtil.getColumnIndexOrThrow(_cursor, "subjectName");
      final int _cursorIndexOfDayOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "dayOfWeek");
      final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
      final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
      final int _cursorIndexOfRoomNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "roomNumber");
      final List<TimetableEntity> _result = new ArrayList<TimetableEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final TimetableEntity _item;
        final String _tmpSubjectName;
        if (_cursor.isNull(_cursorIndexOfSubjectName)) {
          _tmpSubjectName = null;
        } else {
          _tmpSubjectName = _cursor.getString(_cursorIndexOfSubjectName);
        }
        final String _tmpDayOfWeek;
        if (_cursor.isNull(_cursorIndexOfDayOfWeek)) {
          _tmpDayOfWeek = null;
        } else {
          _tmpDayOfWeek = _cursor.getString(_cursorIndexOfDayOfWeek);
        }
        final String _tmpStartTime;
        if (_cursor.isNull(_cursorIndexOfStartTime)) {
          _tmpStartTime = null;
        } else {
          _tmpStartTime = _cursor.getString(_cursorIndexOfStartTime);
        }
        final String _tmpEndTime;
        if (_cursor.isNull(_cursorIndexOfEndTime)) {
          _tmpEndTime = null;
        } else {
          _tmpEndTime = _cursor.getString(_cursorIndexOfEndTime);
        }
        final String _tmpRoomNumber;
        if (_cursor.isNull(_cursorIndexOfRoomNumber)) {
          _tmpRoomNumber = null;
        } else {
          _tmpRoomNumber = _cursor.getString(_cursorIndexOfRoomNumber);
        }
        _item = new TimetableEntity(_tmpSubjectName,_tmpDayOfWeek,_tmpStartTime,_tmpEndTime,_tmpRoomNumber);
        _item.id = _cursor.getInt(_cursorIndexOfId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<AssignmentEntity> getAllAssignments() {
    final String _sql = "SELECT * FROM assignments ORDER BY isCompleted ASC, dueDate ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
      final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
      final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
      final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
      final int _cursorIndexOfProgressPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercentage");
      final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
      final List<AssignmentEntity> _result = new ArrayList<AssignmentEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final AssignmentEntity _item;
        final String _tmpTitle;
        if (_cursor.isNull(_cursorIndexOfTitle)) {
          _tmpTitle = null;
        } else {
          _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
        }
        final String _tmpSubject;
        if (_cursor.isNull(_cursorIndexOfSubject)) {
          _tmpSubject = null;
        } else {
          _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        }
        final String _tmpDueDate;
        if (_cursor.isNull(_cursorIndexOfDueDate)) {
          _tmpDueDate = null;
        } else {
          _tmpDueDate = _cursor.getString(_cursorIndexOfDueDate);
        }
        final String _tmpPriority;
        if (_cursor.isNull(_cursorIndexOfPriority)) {
          _tmpPriority = null;
        } else {
          _tmpPriority = _cursor.getString(_cursorIndexOfPriority);
        }
        final int _tmpProgressPercentage;
        _tmpProgressPercentage = _cursor.getInt(_cursorIndexOfProgressPercentage);
        final boolean _tmpIsCompleted;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
        _tmpIsCompleted = _tmp != 0;
        _item = new AssignmentEntity(_tmpTitle,_tmpSubject,_tmpDueDate,_tmpPriority,_tmpProgressPercentage,_tmpIsCompleted);
        _item.id = _cursor.getInt(_cursorIndexOfId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<NoteEntity> getAllNotes() {
    final String _sql = "SELECT * FROM notes ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
      final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
      final int _cursorIndexOfContent = CursorUtil.getColumnIndexOrThrow(_cursor, "content");
      final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
      final List<NoteEntity> _result = new ArrayList<NoteEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final NoteEntity _item;
        final String _tmpTitle;
        if (_cursor.isNull(_cursorIndexOfTitle)) {
          _tmpTitle = null;
        } else {
          _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
        }
        final String _tmpSubject;
        if (_cursor.isNull(_cursorIndexOfSubject)) {
          _tmpSubject = null;
        } else {
          _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        }
        final String _tmpContent;
        if (_cursor.isNull(_cursorIndexOfContent)) {
          _tmpContent = null;
        } else {
          _tmpContent = _cursor.getString(_cursorIndexOfContent);
        }
        final long _tmpTimestamp;
        _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
        _item = new NoteEntity(_tmpTitle,_tmpSubject,_tmpContent,_tmpTimestamp);
        _item.id = _cursor.getInt(_cursorIndexOfId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<FlashcardEntity> getAllFlashcards() {
    final String _sql = "SELECT * FROM flashcards ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
      final int _cursorIndexOfQuestion = CursorUtil.getColumnIndexOrThrow(_cursor, "question");
      final int _cursorIndexOfAnswer = CursorUtil.getColumnIndexOrThrow(_cursor, "answer");
      final List<FlashcardEntity> _result = new ArrayList<FlashcardEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final FlashcardEntity _item;
        final String _tmpSubject;
        if (_cursor.isNull(_cursorIndexOfSubject)) {
          _tmpSubject = null;
        } else {
          _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        }
        final String _tmpQuestion;
        if (_cursor.isNull(_cursorIndexOfQuestion)) {
          _tmpQuestion = null;
        } else {
          _tmpQuestion = _cursor.getString(_cursorIndexOfQuestion);
        }
        final String _tmpAnswer;
        if (_cursor.isNull(_cursorIndexOfAnswer)) {
          _tmpAnswer = null;
        } else {
          _tmpAnswer = _cursor.getString(_cursorIndexOfAnswer);
        }
        _item = new FlashcardEntity(_tmpSubject,_tmpQuestion,_tmpAnswer);
        _item.id = _cursor.getInt(_cursorIndexOfId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int getTotalXp() {
    final String _sql = "SELECT SUM(xpEarned) FROM study_sessions";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int getTotalStudyMinutes() {
    final String _sql = "SELECT SUM(durationMinutes) FROM study_sessions";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<StudySessionEntity> getAllStudySessions() {
    final String _sql = "SELECT * FROM study_sessions ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
      final int _cursorIndexOfDurationMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "durationMinutes");
      final int _cursorIndexOfXpEarned = CursorUtil.getColumnIndexOrThrow(_cursor, "xpEarned");
      final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
      final List<StudySessionEntity> _result = new ArrayList<StudySessionEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final StudySessionEntity _item;
        final String _tmpSubject;
        if (_cursor.isNull(_cursorIndexOfSubject)) {
          _tmpSubject = null;
        } else {
          _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        }
        final int _tmpDurationMinutes;
        _tmpDurationMinutes = _cursor.getInt(_cursorIndexOfDurationMinutes);
        final int _tmpXpEarned;
        _tmpXpEarned = _cursor.getInt(_cursorIndexOfXpEarned);
        final long _tmpTimestamp;
        _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
        _item = new StudySessionEntity(_tmpSubject,_tmpDurationMinutes,_tmpXpEarned,_tmpTimestamp);
        _item.id = _cursor.getInt(_cursorIndexOfId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
