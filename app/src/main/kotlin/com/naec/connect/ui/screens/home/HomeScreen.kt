@file:Suppress("DEPRECATION")
package com.naec.connect.ui.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AirlineSeatFlat
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.VideoCall
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.naec.connect.ui.components.DashboardCard
import com.naec.connect.ui.components.NotificationItem
import com.naec.connect.ui.components.PremiumCard
import com.naec.connect.ui.components.QuickActionButton

@Composable
fun HomeScreen(
    onNavigateToMessages: () -> Unit,
    onNavigateToProjects: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToMeetings: () -> Unit,
    // onNavigateToDocuments removed because it's not used in this screen
    onNavigateToElearning: () -> Unit,
    onNavigateToLibrary: () -> Unit,
    onNavigateToLearningAnalytics: () -> Unit,
    onNavigateToAIAssistant: () -> Unit,
    onNavigateToApprovalQueue: () -> Unit,
    onCreateNew: () -> Unit,
    username: String? = null
) {
    Scaffold(
        topBar = { HomeTopBar(onNavigateToProfile) },
        bottomBar = {
            HomeBottomBar(
                onNavigateToHome = {},
                onNavigateToMessages = onNavigateToMessages,
                onNavigateToProjects = onNavigateToProjects,
                onNavigateToNotifications = onNavigateToNotifications,
                onNavigateToProfile = onNavigateToProfile
            )
        },
        floatingActionButton = { HomeFloatingActionButton(onCreateNew) }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { GreetingCard(username = username) }
            item {
                StatisticsSection(
                    onNavigateToMessages = onNavigateToMessages,
                    onNavigateToMeetings = onNavigateToMeetings,
                    onNavigateToApprovalQueue = onNavigateToApprovalQueue
                )
            }
            item {
                ModulesSection(
                    onNavigateToElearning = onNavigateToElearning,
                    onNavigateToLibrary = onNavigateToLibrary,
                    onNavigateToLearningAnalytics = onNavigateToLearningAnalytics,
                    onNavigateToAIAssistant = onNavigateToAIAssistant
                )
            }
            item {
                QuickActionsSection(
                    onMessageStaff = onNavigateToMessages,
                    onStartMeeting = onNavigateToMeetings,
                    onRequestLeave = onNavigateToApprovalQueue,
                    onRequestVehicle = onNavigateToApprovalQueue
                )
            }
            item { ScheduleSection() }
            item { RecentNotificationsSection(onNavigateToNotifications) }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
fun HomeTopBar(
    onNavigateToProfile: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "NAEC Connect",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .clickable { onNavigateToProfile() }
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Person,
                contentDescription = "Profile",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun GreetingCard(username: String? = null) {
    PremiumCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(
                text = "Good Morning",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = username?.let { "Welcome back, $it. You have 3 pending approvals." } ?: "Welcome back to your workspace. You have 3 pending approvals.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun StatisticsSection(
    onNavigateToMessages: () -> Unit,
    onNavigateToMeetings: () -> Unit,
    onNavigateToApprovalQueue: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Overview",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        DashboardCard(
            title = "Unread Messages",
            value = "12",
            icon = Icons.Filled.Chat,
            onClick = onNavigateToMessages
        )

        DashboardCard(
            title = "Upcoming Meetings",
            value = "3",
            icon = Icons.Filled.VideoCall,
            onClick = onNavigateToMeetings
        )

        DashboardCard(
            title = "Pending Approvals",
            value = "5",
            icon = Icons.Filled.Description,
            onClick = onNavigateToApprovalQueue
        )
    }
}

@Composable
fun ModulesSection(
    onNavigateToElearning: () -> Unit,
    onNavigateToLibrary: () -> Unit,
    onNavigateToLearningAnalytics: () -> Unit,
    onNavigateToAIAssistant: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Enterprise Modules",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        DashboardCard(
            title = "E-Learning Academy",
            value = "Explore Courses",
            icon = Icons.Filled.School,
            onClick = onNavigateToElearning
        )

        DashboardCard(
            title = "Digital Library",
            value = "Access Documents",
            icon = Icons.Filled.MenuBook,
            onClick = onNavigateToLibrary
        )

        DashboardCard(
            title = "Learning Analytics",
            value = "Track Progress",
            icon = Icons.Filled.Assessment,
            onClick = onNavigateToLearningAnalytics
        )

        DashboardCard(
            title = "AI Assistant",
            value = "Ask for help",
            icon = Icons.Filled.Lightbulb,
            onClick = onNavigateToAIAssistant
        )
    }
}

@Composable
fun QuickActionsSection(
    onMessageStaff: () -> Unit,
    onStartMeeting: () -> Unit,
    onRequestLeave: () -> Unit,
    onRequestVehicle: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Quick Actions",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickActionButton(
                label = "Message Staff",
                icon = Icons.Filled.Message,
                onClick = onMessageStaff,
                modifier = Modifier.weight(1f)
            )
            QuickActionButton(
                label = "Start Meeting",
                icon = Icons.Filled.VideoCall,
                onClick = onStartMeeting,
                modifier = Modifier.weight(1f)
            )
            QuickActionButton(
                label = "Request Leave",
                icon = Icons.Filled.AirlineSeatFlat,
                onClick = onRequestLeave,
                modifier = Modifier.weight(1f)
            )
            QuickActionButton(
                label = "Request Vehicle",
                icon = Icons.Filled.DirectionsCar,
                onClick = onRequestVehicle,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun ScheduleSection() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Today's Schedule",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        PremiumCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ScheduleItem(
                    time = "09:00 AM",
                    title = "Team Standup",
                    location = "Conference Room A"
                )
                ScheduleItem(
                    time = "11:30 AM",
                    title = "Project Review",
                    location = "Virtual - Microsoft Teams"
                )
                ScheduleItem(
                    time = "02:00 PM",
                    title = "One-on-One with Manager",
                    location = "Office 201"
                )
            }
        }
    }
}

@Composable
fun ScheduleItem(
    time: String,
    title: String,
    location: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
                Icon(
                    imageVector = Icons.Filled.DateRange,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = time,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = location,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun RecentNotificationsSection(
    onNavigateToNotifications: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Recent Notifications",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        NotificationItem(
            title = "Approval Required",
            description = "Your leave request needs approval",
            time = "2 hours ago",
            isUnread = true,
            onClick = onNavigateToNotifications
        )

        NotificationItem(
            title = "Meeting Reminder",
            description = "Team standup starts in 30 minutes",
            time = "30 min ago",
            isUnread = false,
            onClick = onNavigateToNotifications
        )

        NotificationItem(
            title = "New Document",
            description = "Q3 Budget Report has been shared",
            time = "5 hours ago",
            isUnread = false,
            onClick = onNavigateToNotifications
        )
    }
}

@Composable
fun HomeBottomBar(
    onNavigateToHome: () -> Unit,
    onNavigateToMessages: () -> Unit,
    onNavigateToProjects: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    BottomAppBar(
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier.height(64.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateToHome) {
                Icon(Icons.Filled.Home, contentDescription = "Home", tint = MaterialTheme.colorScheme.primary)
            }
            IconButton(onClick = onNavigateToMessages) {
                Icon(Icons.Filled.Message, contentDescription = "Messages")
            }
            IconButton(onClick = onNavigateToProjects) {
                Icon(Icons.Filled.Folder, contentDescription = "Projects")
            }
            IconButton(onClick = onNavigateToNotifications) {
                Icon(Icons.Filled.Notifications, contentDescription = "Notifications")
            }
            IconButton(onClick = onNavigateToProfile) {
                Icon(Icons.Filled.Person, contentDescription = "Profile")
            }
        }
    }
}

@Composable
fun HomeFloatingActionButton(
    onCreateNew: () -> Unit
) {
    FloatingActionButton(
        onClick = onCreateNew,
        containerColor = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(56.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Create New",
            tint = MaterialTheme.colorScheme.onPrimary
        )
    }
}
