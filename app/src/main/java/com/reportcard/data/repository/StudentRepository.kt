package com.reportcard.data.repository

import androidx.lifecycle.LiveData
import com.reportcard.data.dao.StudentDao
import com.reportcard.data.entity.Student

class StudentRepository(private val studentDao: StudentDao) {
    
    val allStudents: LiveData<List<Student>> = studentDao.getAllStudents()
    val studentsSorted: LiveData<List<Student>> = studentDao.getStudentsSorted()

    suspend fun insertStudent(student: Student): Long {
        return studentDao.insertStudent(student)
    }

    suspend fun updateStudent(student: Student) {
        studentDao.updateStudent(student)
    }

    suspend fun deleteStudent(student: Student) {
        studentDao.deleteStudent(student)
    }

    suspend fun getStudentById(id: Int): Student? {
        return studentDao.getStudentById(id)
    }

    suspend fun deleteStudentById(id: Int) {
        studentDao.deleteStudentById(id)
    }
}
