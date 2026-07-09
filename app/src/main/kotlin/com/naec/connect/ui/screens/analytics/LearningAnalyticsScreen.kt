package com.naec.connect.ui.screens.analytics

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.naec.connect.ui.components.AnimatedStatsCard
import com.naec.connect.ui.components.HeroBannerCard
import com.naec.connect.ui.theme.DeepNavyBlue
import com.naec.connect.ui.theme.DepartmentEngineeringBlue
import com.naec.connect.ui.theme.EmeraldGreen
import com.naec.connect.ui.theme.CrimsonRed
import com.naec.connect.viewmodels.LearningAnalyticsViewModel
import com.naec.connect.viewmodels.LearningAnalyticsUiState

@Composable
fun LearningAnalyticsScreen() {
    val viewModel: LearningAnalyticsViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadAnalytics()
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
                    text = "Learning Analytics",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DeepNavyBlue,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${uiState.departmentName} Department - Q3 2024",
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
                        modifier = Modifier
                            .width(24.dp)
                            .height(24.dp),
                        strokeWidth = 2.dp
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Key Metrics
                item {
                    HeroBannerCard(
                        title = "Department Performance",
                        subtitle = "${uiState.courseCompletionRate}% course completion rate, +15% from last quarter",
                        backgroundColor = EmeraldGreen
                    )
                }

                // Quick Stats
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            AnimatedStatsCard(
                                title = "Employees",
                                value = "${uiState.totalEmployees}",
                                icon = Icons.Filled.Group,
                                trend = "${uiState.enrolledEmployees} enrolled",
                                backgroundColor = DepartmentEngineeringBlue,
                                modifier = Modifier.weight(1f)
                            )
                            AnimatedStatsCard(
                                title = "Completion Rate",
                                value = "${uiState.courseCompletionRate}%",
                                icon = Icons.Filled.CheckCircle,
                                trend = "+15%",
                                trendColor = EmeraldGreen,
                                backgroundColor = EmeraldGreen,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            AnimatedStatsCard(
                                title = "Avg Learning Hours",
                                value = "${uiState.averageLearningHours}h",
                                icon = Icons.Filled.TrendingUp,
                                backgroundColor = DeepNavyBlue,
                                modifier = Modifier.weight(1f)
                            )
                            AnimatedStatsCard(
                                title = "Certifications",
                                value = "${uiState.certificationsIssued}",
                                icon = Icons.Filled.BarChart,
                                backgroundColor = DepartmentEngineeringBlue,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                // Section: Certification Status
                item {
                    Text(
                        text = "Certification Status",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                item {
                    CertificationStatusCard(
                        title = "Radiation Safety Certification",
                        mandatoryFor = "All staff",
                        completed = 198,
                        pending = 32,
                        expiring = 8
                    )
                }

                item {
                    CertificationStatusCard(
                        title = "Advanced Nuclear Engineering",
                        mandatoryFor = "Engineers only",
                        completed = 156,
                        pending = 24,
                        expiring = 5
                    )
                }

                // Section: Skills Gaps
                item {
                    Text(
                        text = "Identified Skills Gaps",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                items(3) { index ->
                    SkillsGapCard(
                        skill = when (index) {
                            0 -> "Cybersecurity Fundamentals"
                            1 -> "AI & Machine Learning"
                            else -> "Advanced Data Analysis"
                        },
                        affectedEmployees = when (index) {
                            0 -> 67
                            1 -> 89
                            else -> 45
                        },
                        requiredLevel = "Intermediate",
                        recommendedTraining = when (index) {
                            0 -> "Cybersecurity for Nuclear Facilities (60 min)"
                            1 -> "AI in Nuclear Medicine (90 min)"
                            else -> "Data Analysis Fundamentals (75 min)"
                        }
                    )
                }

                // Section: Compliance Training
                item {
                    Text(
                        text = "Compliance Training Status",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                item {
                    ComplianceTrainingCard(
                        title = "Fire Safety & Emergency Response",
                        completionRate = 0.95f,
                        completed = 236,
                        notCompleted = 12
                    )
                }

                item {
                    ComplianceTrainingCard(
                        title = "Data Protection & Privacy",
                        completionRate = 0.88f,
                        completed = 219,
                        notCompleted = 29
                    )
                }

                // Section: Expiring Certifications
                item {
                    Text(
                        text = "Expiring Certifications (Next 30 Days)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                items(2) { index ->
                    ExpiringCertificationCard(
                        employeeName = when (index) {
                            0 -> "Dr. Ahmed Hassan"
                            else -> "Eng. Zainab Adeyemi"
                        },
                        certification = when (index) {
                            0 -> "Radiation Safety Level 2"
                            else -> "Project Management Professional"
                        },
                        daysUntilExpiry = when (index) {
                            0 -> 12
                            else -> 8
                        }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
    }
}

@Composable
fun CertificationStatusCard(
    title: String,
    mandatoryFor: String,
    completed: Int,
    pending: Int,
    expiring: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Mandatory for: $mandatoryFor",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StatusBadge("$completed Completed", EmeraldGreen)
                StatusBadge("$pending Pending", DeepNavyBlue)
                StatusBadge("$expiring Expiring", CrimsonRed)
            }
        }
    }
}

@Composable
fun SkillsGapCard(
    skill: String,
    affectedEmployees: Int,
    requiredLevel: String,
    recommendedTraining: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CrimsonRed.copy(alpha = 0.08f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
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
                        text = skill,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Affects $affectedEmployees employees",
                        style = MaterialTheme.typography.labelSmall,
                        color = CrimsonRed
                    )
                }
                Icon(
                    imageVector = Icons.Filled.Warning,
                    contentDescription = null,
                    tint = CrimsonRed
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Recommended: $recommendedTraining",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun ComplianceTrainingCard(
    title: String,
    completionRate: Float,
    completed: Int,
    notCompleted: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Progress bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(4.dp)
                    )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(completionRate)
                        .height(8.dp)
                        .background(
                            color = EmeraldGreen,
                            shape = RoundedCornerShape(4.dp)
                        )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${(completionRate * 100).toInt()}% Complete",
                    style = MaterialTheme.typography.labelSmall,
                    color = EmeraldGreen,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$completed / ${completed + notCompleted}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun ExpiringCertificationCard(
    employeeName: String,
    certification: String,
    daysUntilExpiry: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CrimsonRed.copy(alpha = 0.08f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = employeeName,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = certification,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = "$daysUntilExpiry days",
                style = MaterialTheme.typography.labelMedium,
                color = CrimsonRed,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun StatusBadge(
    text: String,
    color: androidx.compose.ui.graphics.Color
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = color.copy(alpha = 0.1f)
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(8.dp)
        )
    }
}
