package com.naec.connect.data.models

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String,
    val name: String,
    val email: String,
    val department: String,
    val position: String,
    val profileImageUrl: String? = null,
    val phoneNumber: String? = null,
    val officeLocation: String? = null
)

@Serializable
data class Message(
    val id: String,
    val senderId: String,
    val senderName: String,
    val content: String,
    val timestamp: Long,
    val isRead: Boolean = false,
    val attachments: List<String> = emptyList()
)

@Serializable
data class Meeting(
    val id: String,
    val title: String,
    val startTime: Long,
    val endTime: Long,
    val location: String,
    val attendees: List<String> = emptyList(),
    val description: String? = null,
    val isRecording: Boolean = false
)

@Serializable
data class Notification(
    val id: String,
    val title: String,
    val description: String,
    val timestamp: Long,
    val isRead: Boolean = false,
    val type: NotificationType = NotificationType.GENERAL,
    val actionUrl: String? = null
)

enum class NotificationType {
    APPROVAL, MEETING, MESSAGE, ANNOUNCEMENT, PROJECT, TRAINING, SECURITY_ALERT, GENERAL
}

@Serializable
data class LeaveRequest(
    val id: String,
    val userId: String,
    val startDate: Long,
    val endDate: Long,
    val leaveType: String,
    val reason: String,
    val status: LeaveStatus = LeaveStatus.PENDING,
    val approverComment: String? = null
)

enum class LeaveStatus {
    PENDING, APPROVED, REJECTED, CANCELLED
}

@Serializable
data class Document(
    val id: String,
    val name: String,
    val uploadedBy: String,
    val uploadDate: Long,
    val fileSize: Long,
    val fileType: String,
    val url: String,
    val isStarred: Boolean = false
)

@Serializable
data class Project(
    val id: String,
    val name: String,
    val description: String,
    val status: ProjectStatus = ProjectStatus.ACTIVE,
    val progress: Float = 0f,
    val dueDate: Long,
    val teamMembers: List<String> = emptyList(),
    val budget: Double = 0.0
)

enum class ProjectStatus {
    ACTIVE, ON_HOLD, COMPLETED, ARCHIVED
}
