package com.reportcard.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "grades",
    foreignKeys = [
        ForeignKey(
            entity = Student::class,
            parentColumns = ["id"],
            childColumns = ["studentId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Grade(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val studentId: Int,
    val subject: String,
    val marks: Float,
    val totalMarks: Float = 100f,
    val percentage: Float = 0f,
    val grade: String = "",
    val semester: String = "",
    val examDate: String = "",
    val remarks: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
