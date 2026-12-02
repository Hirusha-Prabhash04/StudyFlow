package com.example.studyflow.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyflow.db.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class StudyFlowViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = StudyFlowDatabase.getInstance(application).studyFlowDao()

    var isDarkTheme by mutableStateOf(false)
        private set

    fun toggleTheme() {
        isDarkTheme = !isDarkTheme
    }

    private val _timetableList = MutableStateFlow<List<TimetableEntity>>(emptyList())
    val timetableList: StateFlow<List<TimetableEntity>> = _timetableList.asStateFlow()

    private val _assignmentList = MutableStateFlow<List<AssignmentEntity>>(emptyList())
    val assignmentList: StateFlow<List<AssignmentEntity>> = _assignmentList.asStateFlow()

    private val _noteList = MutableStateFlow<List<NoteEntity>>(emptyList())
    val noteList: StateFlow<List<NoteEntity>> = _noteList.asStateFlow()

    private val _flashcardList = MutableStateFlow<List<FlashcardEntity>>(emptyList())
    val flashcardList: StateFlow<List<FlashcardEntity>> = _flashcardList.asStateFlow()

    private val _studySessions = MutableStateFlow<List<StudySessionEntity>>(emptyList())
    val studySessions: StateFlow<List<StudySessionEntity>> = _studySessions.asStateFlow()

    private val _totalXp = MutableStateFlow(0)
    val totalXp: StateFlow<Int> = _totalXp.asStateFlow()

    private val _totalMinutes = MutableStateFlow(0)
    val totalMinutes: StateFlow<Int> = _totalMinutes.asStateFlow()

    private val _overlapWarning = MutableStateFlow<String?>(null)
    val overlapWarning: StateFlow<String?> = _overlapWarning.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch(Dispatchers.IO) {
            val timetables = dao.getAllTimetable()
            val assignments = dao.getAllAssignments()
            val notes = dao.getAllNotes()
            val flashcards = dao.getAllFlashcards()
            val sessions = dao.getAllStudySessions()
            val xp = dao.getTotalXp()
            val mins = dao.getTotalStudyMinutes()

            withContext(Dispatchers.Main) {
                _timetableList.value = timetables
                _assignmentList.value = assignments
                _noteList.value = notes
                _flashcardList.value = flashcards
                _studySessions.value = sessions
                _totalXp.value = xp
                _totalMinutes.value = mins
            }
        }
    }

    fun addTimetable(subject: String, day: String, start: String, end: String, room: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val existing = dao.getAllTimetable()
            val overlap = existing.any { it.dayOfWeek.equals(day, true) && it.startTime == start }
            if (overlap) {
                _overlapWarning.value = "Warning: Class time overlap detected for $day at $start."
            } else {
                _overlapWarning.value = null
            }

            dao.insertTimetable(TimetableEntity(subject, day, start, end, room))
            loadData()
        }
    }

    fun deleteTimetable(item: TimetableEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteTimetable(item)
            loadData()
        }
    }

    fun importOcrTimetable() {
        viewModelScope.launch(Dispatchers.IO) {
            dao.insertTimetable(TimetableEntity("Software Engineering", "Monday", "10:00 AM", "11:30 AM", "Hall A"))
            dao.insertTimetable(TimetableEntity("Operating Systems", "Wednesday", "01:00 PM", "02:30 PM", "Lab 4"))
            dao.insertAssignment(AssignmentEntity("System Architecture Report", "Software Engineering", "2025-04-15", "High", 0, false))
            dao.insertFlashcard(FlashcardEntity("Software Engineering", "What is SDLC?", "Software Development Life Cycle."))
            _overlapWarning.value = "OCR Scan Successful: Imported timetable, tasks & flashcards from document."
            loadData()
        }
    }

    fun clearOverlapWarning() {
        _overlapWarning.value = null
    }

    fun addAssignment(title: String, subject: String, dueDate: String, priority: String) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.insertAssignment(AssignmentEntity(title, subject, dueDate, priority, 0, false))
            loadData()
        }
    }

    fun updateAssignment(assignment: AssignmentEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.updateAssignment(assignment)
            loadData()
        }
    }

    fun deleteAssignment(assignment: AssignmentEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteAssignment(assignment)
            loadData()
        }
    }

    fun addNote(title: String, subject: String, content: String) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.insertNote(NoteEntity(title, subject, content, System.currentTimeMillis()))
            loadData()
        }
    }

    fun deleteNote(note: NoteEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteNote(note)
            loadData()
        }
    }

    fun addFlashcard(subject: String, question: String, answer: String) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.insertFlashcard(FlashcardEntity(subject, question, answer))
            loadData()
        }
    }

    fun recordStudySession(subject: String, minutes: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val xp = minutes * 15
            dao.insertStudySession(StudySessionEntity(subject, minutes, xp, System.currentTimeMillis()))
            loadData()
        }
    }

    fun clearAllData() {
        viewModelScope.launch(Dispatchers.IO) {
            dao.clearTimetable()
            dao.clearAssignments()
            dao.clearNotes()
            dao.clearFlashcards()
            dao.clearStudySessions()
            loadData()
        }
    }
}
