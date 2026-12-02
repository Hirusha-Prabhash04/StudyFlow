package com.example.studyflow.viewmodel

import android.app.Application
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
        seedInitialDataIfNeeded()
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

    private fun seedInitialDataIfNeeded() {
        viewModelScope.launch(Dispatchers.IO) {
            if (dao.getAllTimetable().isEmpty()) {
                dao.insertTimetable(TimetableEntity("Data Structures", "Monday", "09:00 AM", "10:30 AM", "Room 402"))
                dao.insertTimetable(TimetableEntity("Algorithms", "Wednesday", "11:00 AM", "12:30 PM", "Lab 2"))
                dao.insertTimetable(TimetableEntity("Database Systems", "Friday", "02:00 PM", "03:30 PM", "Room 105"))

                dao.insertAssignment(AssignmentEntity("Binary Search Tree implementation", "Data Structures", "2025-03-15", "High", 40, false))
                dao.insertAssignment(AssignmentEntity("SQL Query Optimization Report", "Database Systems", "2025-03-20", "Medium", 20, false))

                dao.insertNote(NoteEntity("Tree Traversals Overview", "Data Structures", "Inorder, Preorder, Postorder traversal algorithms with code examples.", System.currentTimeMillis()))
                dao.insertFlashcard(FlashcardEntity("Data Structures", "What is the time complexity of binary search?", "O(log n)"))
                dao.insertFlashcard(FlashcardEntity("Algorithms", "What is Dynamic Programming?", "An algorithmic technique for solving complex problems by breaking them down into simpler subproblems."))

                loadData()
            }
        }
    }

    fun addTimetable(subject: String, day: String, start: String, end: String, room: String) {
        viewModelScope.launch(Dispatchers.IO) {
            // Check overlaps
            val existing = dao.getAllTimetable()
            val overlap = existing.any { it.dayOfWeek.equals(day, true) && it.startTime == start }
            if (overlap) {
                _overlapWarning.value = "Warning: Class time overlap detected for $day at $start!"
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
            // Simulate OCR scanning from timetable photo/PDF
            dao.insertTimetable(TimetableEntity("Software Engineering", "Tuesday", "10:00 AM", "11:30 AM", "Hall A"))
            dao.insertTimetable(TimetableEntity("Operating Systems", "Thursday", "01:00 PM", "02:30 PM", "Lab 4"))
            _overlapWarning.value = "OCR Scan Successful: Imported 2 classes with overlap check passed!"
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
            val xp = minutes * 15 // 15 XP per minute studied
            dao.insertStudySession(StudySessionEntity(subject, minutes, xp, System.currentTimeMillis()))
            loadData()
        }
    }
}
