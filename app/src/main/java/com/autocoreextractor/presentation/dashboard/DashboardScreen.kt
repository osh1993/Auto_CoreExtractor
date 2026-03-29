package com.autocoreextractor.presentation.dashboard

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.autocoreextractor.data.local.entities.TranscriptEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToViewer: (Long) -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val transcripts by viewModel.transcripts.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Auto CoreExtractor", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Action to manually add audio */ },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Audio")
            }
        }
    ) { padding ->
        if (transcripts.isEmpty()) {
            Box(
                modifier = Modifier.padding(padding).fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "진행 중인 전사가 없습니다.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding).fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(transcripts, key = { it.id }) { transcript ->
                    TranscriptCard(
                        transcript = transcript,
                        onClick = { 
                            if (transcript.status == "COMPLETED") onNavigateToViewer(transcript.id)
                        },
                        onGenerateMinutes = { viewModel.triggerMinutesGeneration(transcript.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun TranscriptCard(
    transcript: TranscriptEntity, 
    onClick: () -> Unit,
    onGenerateMinutes: () -> Unit
) {
    val isTranscribed = transcript.status == "TRANSCRIBED"
    val isCompleted = transcript.status == "COMPLETED"

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = isCompleted) { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = transcript.fileName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                StatusBadge(status = transcript.status)
                Spacer(modifier = Modifier.weight(1f))
                if (isTranscribed) {
                    Button(
                        onClick = onGenerateMinutes,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text("요약 생성")
                    }
                }
            }
        }
    }
}

@Composable
fun StatusBadge(status: String) {
    val (color, text) = when (status) {
        "PENDING_STT" -> MaterialTheme.colorScheme.primaryContainer to "전사 대기 중"
        "TRANSCRIBED" -> MaterialTheme.colorScheme.tertiaryContainer to "전사 완료 (하이브리드)"
        "COMPLETED" -> MaterialTheme.colorScheme.secondaryContainer to "회의록 완성"
        else -> MaterialTheme.colorScheme.errorContainer to "알 수 없음"
    }

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(color)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold
        )
    }
}
