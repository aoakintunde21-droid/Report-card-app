package com.reportcard.utils

object GradeCalculator {
    fun calculateGrade(percentage: Float): String {
        return when {
            percentage >= 90 -> "A+"
            percentage >= 80 -> "A"
            percentage >= 70 -> "B"
            percentage >= 60 -> "C"
            percentage >= 50 -> "D"
            else -> "F"
        }
    }

    fun calculatePercentage(marks: Float, totalMarks: Float): Float {
        return if (totalMarks > 0) (marks / totalMarks) * 100 else 0f
    }

    fun getGradeColor(percentage: Float): Int {
        return when {
            percentage >= 80 -> android.graphics.Color.parseColor("#4caf50") // Green
            percentage >= 70 -> android.graphics.Color.parseColor("#8bc34a") // Light Green
            percentage >= 60 -> android.graphics.Color.parseColor("#ff9800") // Orange
            percentage >= 50 -> android.graphics.Color.parseColor("#ff5722") // Deep Orange
            else -> android.graphics.Color.parseColor("#f44336") // Red
        }
    }

    fun getGradeMessage(percentage: Float): String {
        return when {
            percentage >= 90 -> "Excellent Performance!"
            percentage >= 80 -> "Very Good Performance"
            percentage >= 70 -> "Good Performance"
            percentage >= 60 -> "Average Performance"
            percentage >= 50 -> "Below Average"
            else -> "Needs Improvement"
        }
    }
}
