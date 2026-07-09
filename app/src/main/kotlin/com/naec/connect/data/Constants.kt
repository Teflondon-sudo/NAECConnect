package com.naec.connect.data

object Constants {
    // API Configuration
    const val BASE_URL = "https://api.naec.gov.ng/v1/"
    const val API_TIMEOUT = 30L
    const val RETRY_COUNT = 3
    
    // Database
    const val DATABASE_NAME = "naec_connect.db"
    
    // Preferences
    const val PREFS_NAME = "naec_connect_prefs"
    const val KEY_AUTH_TOKEN = "auth_token"
    const val KEY_REFRESH_TOKEN = "refresh_token"
    const val KEY_USER_ID = "user_id"
    const val KEY_SESSION_TIMEOUT = "session_timeout"
    
    // Timeouts
    const val SESSION_TIMEOUT_MS = 15 * 60 * 1000L // 15 minutes
    const val BIOMETRIC_TIMEOUT_MS = 30 * 1000L // 30 seconds
    
    // Cache
    const val CACHE_EXPIRY_HOURS = 24
    
    // Pagination
    const val DEFAULT_PAGE_SIZE = 20
    const val DEFAULT_INITIAL_LOAD_SIZE = 40
    
    // Security
    const val MIN_PASSWORD_LENGTH = 8
    const val ENCRYPTION_ALGORITHM = "AES/GCM/NoPadding"
    const val KEY_STORE_TYPE = "AndroidKeyStore"
    
    // Features
    const val ENABLE_BIOMETRIC = true
    const val ENABLE_OFFLINE_MODE = true
    const val ENABLE_NOTIFICATIONS = true
    const val ENABLE_DARK_MODE = true
    
    // Endpoints
    object Endpoints {
        const val LOGIN = "auth/login"
        const val LOGOUT = "auth/logout"
        const val REFRESH_TOKEN = "auth/refresh"
        const val ME = "users/me"
        const val MESSAGES = "messages"
        const val MEETINGS = "meetings"
        const val PROJECTS = "projects"
        const val NOTIFICATIONS = "notifications"
        const val DOCUMENTS = "documents"
        const val LEAVE = "leave"
        const val DIRECTORY = "directory"
    }
    
    // Error Messages
    object ErrorMessages {
        const val NETWORK_ERROR = "Network connection failed"
        const val SERVER_ERROR = "Server error occurred"
        const val AUTH_FAILED = "Authentication failed"
        const val INVALID_CREDENTIALS = "Invalid email or password"
        const val BIOMETRIC_NOT_AVAILABLE = "Biometric authentication not available"
        const val SESSION_EXPIRED = "Your session has expired. Please login again."
        const val PERMISSION_DENIED = "Permission denied"
    }
}
