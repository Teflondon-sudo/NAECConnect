package com.naec.connect.ui.screens.elearning

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.naec.connect.ui.components.AnimatedStatsCard
import com.naec.connect.ui.components.BadgeCard
import com.naec.connect.ui.components.HeroBannerCard
import com.naec.connect.ui.components.LearningProgressCard
import com.naec.connect.ui.theme.DeepNavyBlue
import com.naec.connect.ui.theme.DepartmentEngineeringBlue
import com.naec.connect.ui.theme.DepartmentResearchGreen
import com.naec.connect.ui.theme.DepartmentITOrange
import com.naec.connect.ui.theme.EmeraldGreen
import com.naec.connect.viewmodels.LearningAcademyViewModel
import com.naec.connect.viewmodels.LearningAcademyUiState

@Composable
fun ELearningAcademyScreen() {
    val viewModel: LearningAcademyViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Dashboard", "Courses", "Certificates", "Achievements")

    LaunchedEffect(Unit) {
        viewModel.loadLearningData()
    }

    AnimatedVisibility(
        visible = true,
        enter = fadeIn() + slideInVertically(initialOffsetY = { 30 })
    ) {
        Scaffold { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(paddingValues)
            ) {
                // Header
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Learning Academy",
                        style = MaterialTheme.typography.headlineMedium,
                    color = DeepNavyBlue,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Advance your skills and expertise",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Loading Indicator
            if (uiState.isLoading) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        strokeWidth = 2.dp
                    )
                }
            }

            // Tab Navigation
            TabRow(
                selectedTabIndex = selectedTab,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                containerColor = MaterialTheme.colorScheme.background
            ) {
                tabs.forEachIndexed { index, tab ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(tab, style = MaterialTheme.typography.labelMedium) }
                    )
                }
            }

            // Content
            when (selectedTab) {
                0 -> ELearningDashboard(uiState)
                1 -> CoursesListing(uiState)
                2 -> CertificatesView(uiState)
                3 -> AchievementsView(uiState)
            }
        }
    }
    }
}

@Composable
fun ELearningDashboard(uiState: LearningAcademyUiState) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Quick Stats
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnimatedStatsCard(
                    title = "Learning Hours",
                    value = "${uiState.totalLearningHours}h",
                    icon = Icons.Filled.School,
                    trend = "+${uiState.totalLearningHours / 5}h this month",
                    backgroundColor = DeepNavyBlue,
                    modifier = Modifier.weight(1f)
                )
                AnimatedStatsCard(
                    title = "Certificates",
                    value = "${uiState.certificates.size}",
                    icon = Icons.Filled.EmojiEvents,
                    backgroundColor = EmeraldGreen,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Continue Learning
        item {
            Text(
                text = "Continue Learning",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        items(uiState.inProgressCourses.take(2)) { course ->
            LearningProgressCard(
                title = course.title,
                progress = course.progress,
                totalLessons = course.totalLessons,
                completedLessons = course.completedLessons
            )
        }

        // Recommended Courses
        item {
            Text(
                text = "Recommended For You",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        items(uiState.recommendedCourses.take(3)) { course ->
            CourseCard(
                title = course.title,
                instructor = course.instructorName,
                duration = course.duration,
                category = course.category.displayName,
                categoryColor = when (course.category.ordinal) {
                    0 -> DepartmentResearchGreen
                    1 -> DepartmentITOrange
                    else -> com.naec.connect.ui.theme.CrimsonRed
                }
            )
        }

        // Recent Achievements
        item {
            Text(
                text = "Recent Achievements",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                uiState.gamification.badges.take(2).forEach { badge ->
                    BadgeCard(
                        title = badge.name,
                        description = badge.description,
                        isEarned = true,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun CoursesListing(uiState: LearningAcademyUiState) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            HeroBannerCard(
                title = "Master Nuclear Engineering",
                subtitle = "Join our comprehensive 12-week program",
                backgroundColor = DeepNavyBlue
            )
        }

        item {
            Text(
                text = "Featured Courses",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        items(uiState.allCourses.take(5)) { course ->
            CourseCard(
                title = course.title,
                instructor = course.instructorName,
                duration = course.duration,
                category = course.category.displayName,
                categoryColor = when (course.category.ordinal) {
                    0 -> DepartmentResearchGreen
                    1 -> DepartmentEngineeringBlue
                    2 -> DepartmentITOrange
                    3 -> com.naec.connect.ui.theme.DepartmentManagementPurple
                    else -> DeepNavyBlue
                },
                enrolledCount = course.enrolledCount
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun CertificatesView(uiState: LearningAcademyUiState) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "My Certificates",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        items(uiState.certificates) { certificate ->
            CertificateCard(
                title = certificate.courseName,
                issuedDate = java.text.SimpleDateFormat("MMM dd, yyyy", java.util.Locale.US).format(java.util.Date(certificate.issuedDate)),
                expiryDate = certificate.expiryDate?.let { java.text.SimpleDateFormat("MMM dd, yyyy", java.util.Locale.US).format(java.util.Date(it)) },
                cpdPoints = certificate.cpdPoints
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun AchievementsView(uiState: LearningAcademyUiState) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Achievements & Badges",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                uiState.gamification.badges.take(2).forEach { badge ->
                    BadgeCard(
                        title = badge.name,
                        description = badge.description,
                        isEarned = true,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                uiState.gamification.badges.drop(2).take(2).forEach { badge ->
                    BadgeCard(
                        title = badge.name,
                        description = badge.description,
                        isEarned = false,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun CourseCard(
    title: String,
    instructor: String,
    duration: Int,
    category: String,
    categoryColor: androidx.compose.ui.graphics.Color,
    enrolledCount: Int = 0
) {
    androidx.compose.material3.Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = androidx.compose.material3.CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "by $instructor",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Column(
                    modifier = Modifier
                        .background(
                            color = categoryColor.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = category,
                        style = MaterialTheme.typography.labelSmall,
                        color = categoryColor,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.School,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.padding(4.dp))
                    Text(
                        text = "${duration}min",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (enrolledCount > 0) {
                    Text(
                        text = "$enrolledCount enrolled",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun CertificateCard(
    title: String,
    issuedDate: String,
    expiryDate: String?,
    cpdPoints: Int
) {
    androidx.compose.material3.Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = EmeraldGreen.copy(alpha = 0.08f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Issued: $issuedDate",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = Icons.Filled.EmojiEvents,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = EmeraldGreen
                )
            }

            if (expiryDate != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Expires: $expiryDate",
                    style = MaterialTheme.typography.labelSmall,
                    color = com.naec.connect.ui.theme.CrimsonRed
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$cpdPoints CPD Points",
                style = MaterialTheme.typography.labelSmall,
                color = DeepNavyBlue,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
