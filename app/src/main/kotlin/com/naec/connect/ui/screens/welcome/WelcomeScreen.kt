package com.naec.connect.ui.screens.welcome

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.naec.connect.R
import kotlinx.coroutines.launch

private data class WelcomePage(
    val title: String,
    val subtitle: String,
    val iconRes: Int
)

private val welcomePages = listOf(
    WelcomePage(
        title = "Connect",
        subtitle = "Communicate and collaborate securely with your colleagues across departments.",
        iconRes = R.drawable.ic_collaborate
    ),
    WelcomePage(
        title = "Learn",
        subtitle = "Access e-learning courses and digital library resources.",
        iconRes = R.drawable.ic_learn
    ),
    WelcomePage(
        title = "Secure",
        subtitle = "Enterprise-grade security to protect our data and information.",
        iconRes = R.drawable.ic_secure
    ),
    WelcomePage(
        title = "Excel",
        subtitle = "Tools and insights that help you perform at your best.",
        iconRes = R.drawable.ic_excel
    )
)

@Composable
fun WelcomeScreen(
    onNavigateToLogin: () -> Unit
) {
    val listState = rememberLazyListState()
    val currentPage by remember { derivedStateOf { listState.firstVisibleItemIndex.coerceIn(0, welcomePages.lastIndex) } }
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFEFFBF0), Color(0xFFF7FFF8))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.width(1.dp))
                TextButton(onClick = onNavigateToLogin) {
                    Text(
                        text = "Skip",
                        color = Color(0xFF1B5E20),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Image(
                painter = painterResource(id = R.drawable.naec_logo),
                contentDescription = "NAEC Logo",
                modifier = Modifier.size(140.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Welcome to",
                style = MaterialTheme.typography.titleMedium.copy(color = Color(0xFF1C5B29)),
                textAlign = TextAlign.Center
            )

            Text(
                text = "NAEC CONNECT",
                style = MaterialTheme.typography.displaySmall.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF17592F)
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp)
            )

            Text(
                text = "Your Digital Workplace & Collaboration Platform",
                style = MaterialTheme.typography.bodyMedium.copy(color = Color(0xFF556B57)),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyRow(
                state = listState,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(welcomePages) { _, item ->
                    Card(
                        modifier = Modifier
                            .fillParentMaxWidth()
                            .padding(horizontal = 4.dp),
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFFFF)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier.size(72.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Card(
                                    shape = CircleShape,
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                                    modifier = Modifier.size(72.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(72.dp)
                                            .background(
                                                Brush.radialGradient(
                                                    colors = listOf(Color(0xFFE8F4E7), Color(0xFFFFFFFF))
                                                )
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            painter = painterResource(id = item.iconRes),
                                            contentDescription = item.title,
                                            tint = Color(0xFF2E7D32),
                                            modifier = Modifier.size(36.dp)
                                        )
                                    }
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.naec_logo),
                                    contentDescription = "Welcome Illustration",
                                    modifier = Modifier.size(160.dp)
                                )
                            }

                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.headlineSmall.copy(color = Color(0xFF154E27)),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = item.subtitle,
                                style = MaterialTheme.typography.bodyMedium.copy(color = Color(0xFF637C66)),
                                textAlign = TextAlign.Start,
                                modifier = Modifier.padding(top = 10.dp)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                welcomePages.forEachIndexed { dotIndex, _ ->
                                    Box(
                                        modifier = Modifier
                                            .size(if (dotIndex == currentPage) 10.dp else 8.dp)
                                            .padding(horizontal = 6.dp)
                                            .background(
                                                color = if (dotIndex == currentPage) Color(0xFF2E7D32) else Color(0xFFDDE8DF),
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                    ) {}
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                FeatureItem(iconRes = R.drawable.ic_learn, label = "Learn")
                FeatureItem(iconRes = R.drawable.ic_collaborate, label = "Collaborate")
                FeatureItem(iconRes = R.drawable.ic_secure, label = "Secure")
                FeatureItem(iconRes = R.drawable.ic_excel, label = "Excel")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (currentPage < welcomePages.lastIndex) {
                        scope.launch {
                            listState.animateScrollToItem(currentPage + 1)
                        }
                    } else {
                        onNavigateToLogin()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text(
                    text = if (currentPage < welcomePages.lastIndex) "Next" else "Get Started",
                    style = MaterialTheme.typography.titleMedium.copy(color = Color.White)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Already have an account? ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF5F7161)
                )
                TextButton(onClick = onNavigateToLogin) {
                    Text(
                        text = "Sign In",
                        color = Color(0xFF1B5E20),
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun FeatureItem(iconRes: Int, label: String) {
    Column(
        modifier = Modifier.width(80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.size(64.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = label,
                    tint = Color(0xFF2E7D32),
                    modifier = Modifier.size(32.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold, fontSize = 14.sp),
            color = Color(0xFF1B5E20),
            textAlign = TextAlign.Center
        )
    }
}
