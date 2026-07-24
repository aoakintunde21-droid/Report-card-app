package com.reportcard.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.reportcard.data.database.ReportCardDatabase
import com.reportcard.data.entity.Grade
import com.reportcard.data.repository.GradeRepository
import kotlinx.coroutines.launch

class GradeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: GradeRepository
    val allGrades: LiveData<List<Grade>>

    init {
        val gradeDao = ReportCardDatabase.getDatabase(application).gradeDao()
        repository = GradeRepository(gradeDao)
        allGrades = repository.allGrades
    }

    fun insertGrade(grade: Grade) = viewModelScope.launch {
        repository.insertGrade(grade)
    }

    fun updateGrade(grade: Grade) = viewModelScope.launch {
        repository.updateGrade(grade)
    }

    fun deleteGrade(grade: Grade) = viewModelScope.launch {
        repository.deleteGrade(grade)
    }

    fun getGradesByStudent(studentId: Int): LiveData<List<Grade>> {
        return repository.getGradesByStudent(studentId)
    }

    fun getGradesByStudentSorted(studentId: Int): LiveData<List<Grade>> {
        return repository.getGradesByStudentSorted(studentId)
    }

    fun getAveragePercentage(studentId: Int): LiveData<Float> {
        return repository.getAveragePercentage(studentId)
    }

    fun getGradesBySemester(studentId: Int, semester: String): LiveData<List<Grade>> {
        return repository.getGradesBySemester(studentId, semester)
    }
}
