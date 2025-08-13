package com.example.prepsutra.util

object Constants {
    
    // API Configuration
    const val BASE_URL = "https://prepsutra-api.vercel.app/api/"
    const val CONNECT_TIMEOUT = 30L
    const val READ_TIMEOUT = 30L
    const val WRITE_TIMEOUT = 30L
    
    // Database Configuration
    const val DATABASE_NAME = "prepsutra_database"
    const val DATABASE_VERSION = 1
    
    // Preferences Keys
    const val PREFERENCES_NAME = "prepsutra_preferences"
    const val KEY_USER_TOKEN = "user_token"
    const val KEY_IS_LOGGED_IN = "is_logged_in"
    const val KEY_DARK_MODE = "dark_mode"
    const val KEY_NOTIFICATIONS = "notifications_enabled"
    
    // Quiz Configuration
    const val DEFAULT_QUIZ_SIZE = 10
    const val MAX_QUIZ_SIZE = 50
    const val QUIZ_TIME_LIMIT = 30 * 60 * 1000L // 30 minutes in milliseconds
    
    // Points System
    const val POINTS_EASY = 5
    const val POINTS_MEDIUM = 10
    const val POINTS_HARD = 15
    const val STREAK_BONUS_MULTIPLIER = 1.2f
    
    // Sync Configuration
    const val SYNC_INTERVAL_HOURS = 6L
    const val SYNC_WORKER_NAME = "sync_worker"
    
    // UI Configuration
    const val ANIMATION_DURATION = 300
    const val DEBOUNCE_DELAY = 500L
    const val SPLASH_DELAY = 2000L
    
    // Error Messages
    const val ERROR_NETWORK = "Network error. Please check your connection."
    const val ERROR_SERVER = "Server error. Please try again later."
    const val ERROR_UNKNOWN = "Something went wrong. Please try again."
    const val ERROR_NO_DATA = "No data available."
    const val ERROR_INVALID_CREDENTIALS = "Invalid email or password."
    
    // Success Messages
    const val SUCCESS_LOGIN = "Login successful!"
    const val SUCCESS_REGISTER = "Account created successfully!"
    const val SUCCESS_LOGOUT = "Logged out successfully!"
    const val SUCCESS_SYNC = "Data synced successfully!"
    
    // Validation
    const val MIN_PASSWORD_LENGTH = 6
    const val MAX_NAME_LENGTH = 50
    const val MAX_EMAIL_LENGTH = 100
    
    // File Upload
    const val MAX_FILE_SIZE = 10 * 1024 * 1024 // 10MB
    const val ALLOWED_IMAGE_TYPES = "image/jpeg,image/png,image/webp"
    
    // Notification Channels
    const val NOTIFICATION_CHANNEL_ID = "prepsutra_notifications"
    const val NOTIFICATION_CHANNEL_NAME = "PrepSutra Notifications"
    const val NOTIFICATION_CHANNEL_DESCRIPTION = "Notifications for study reminders and updates"
    
    // Deep Links
    const val DEEP_LINK_QUIZ = "prepsutra://quiz"
    const val DEEP_LINK_PROFILE = "prepsutra://profile"
    const val DEEP_LINK_DASHBOARD = "prepsutra://dashboard"
    
    // Analytics Events
    const val EVENT_QUIZ_STARTED = "quiz_started"
    const val EVENT_QUIZ_COMPLETED = "quiz_completed"
    const val EVENT_QUESTION_ANSWERED = "question_answered"
    const val EVENT_BOOKMARK_ADDED = "bookmark_added"
    const val EVENT_LOGIN = "user_login"
    const val EVENT_REGISTER = "user_register"
}
