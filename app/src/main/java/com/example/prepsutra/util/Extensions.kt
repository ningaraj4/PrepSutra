package com.example.prepsutra.util

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

// Context Extensions
fun Context.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

// String Extensions
fun String.isValidEmail(): Boolean {
    return android.util.Patterns.EMAIL_ADDRESS.matcher(this).matches()
}

fun String.isValidPassword(): Boolean {
    return this.length >= Constants.MIN_PASSWORD_LENGTH
}

fun String.capitalize(): String {
    return this.replaceFirstChar { 
        if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() 
    }
}

// Date Extensions
fun Long.toFormattedDate(pattern: String = "MMM dd, yyyy"): String {
    val formatter = SimpleDateFormat(pattern, Locale.getDefault())
    return formatter.format(Date(this))
}

fun Long.toTimeAgo(): String {
    val now = System.currentTimeMillis()
    val diff = now - this
    
    return when {
        diff < 60_000 -> "Just now"
        diff < 3600_000 -> "${diff / 60_000}m ago"
        diff < 86400_000 -> "${diff / 3600_000}h ago"
        diff < 604800_000 -> "${diff / 86400_000}d ago"
        else -> toFormattedDate()
    }
}

// Number Extensions
fun Int.toPercentage(): String = "$this%"

fun Float.toPercentage(): String = "${this.toInt()}%"

// Collection Extensions
fun <T> List<T>.safe(index: Int): T? {
    return if (index in 0 until size) this[index] else null
}

// Compose Extensions
@Composable
fun ShowToast(message: String) {
    val context = LocalContext.current
    LaunchedEffect(message) {
        context.showToast(message)
    }
}

@Composable
fun DelayedAction(
    delayMs: Long = Constants.DEBOUNCE_DELAY,
    action: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(delayMs)
        action()
    }
}

// Validation Extensions
fun String.validateEmail(): String? {
    return when {
        isBlank() -> "Email is required"
        !isValidEmail() -> "Please enter a valid email"
        length > Constants.MAX_EMAIL_LENGTH -> "Email is too long"
        else -> null
    }
}

fun String.validatePassword(): String? {
    return when {
        isBlank() -> "Password is required"
        !isValidPassword() -> "Password must be at least ${Constants.MIN_PASSWORD_LENGTH} characters"
        else -> null
    }
}

fun String.validateName(): String? {
    return when {
        isBlank() -> "Name is required"
        length < 2 -> "Name must be at least 2 characters"
        length > Constants.MAX_NAME_LENGTH -> "Name is too long"
        else -> null
    }
}

// Quiz Extensions
fun calculateQuizScore(correctAnswers: Int, totalQuestions: Int): Int {
    if (totalQuestions == 0) return 0
    return (correctAnswers.toFloat() / totalQuestions * 100).toInt()
}

fun calculatePoints(difficulty: String, isCorrect: Boolean, streak: Int = 0): Int {
    if (!isCorrect) return 0
    
    val basePoints = when (difficulty.uppercase()) {
        "EASY" -> Constants.POINTS_EASY
        "MEDIUM" -> Constants.POINTS_MEDIUM
        "HARD" -> Constants.POINTS_HARD
        else -> Constants.POINTS_MEDIUM
    }
    
    val streakBonus = if (streak > 5) {
        (basePoints * Constants.STREAK_BONUS_MULTIPLIER).toInt()
    } else {
        basePoints
    }
    
    return streakBonus
}
