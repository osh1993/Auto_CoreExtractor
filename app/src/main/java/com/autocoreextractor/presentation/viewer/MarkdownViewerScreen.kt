package com.autocoreextractor.presentation.viewer

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MarkdownViewerScreen(
    onNavigateBack: () -> Unit,
    viewModel: MarkdownViewerViewModel = hiltViewModel()
) {
    val minutes by viewModel.minutesContent.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("회의록 결과") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { 
                        minutes?.markdownContent?.let { shareContent(context, it) }
                    }) {
                        Icon(Icons.Default.Share, contentDescription = "Share")
                    }
                }
            )
        }
    ) { padding ->
        if (minutes == null) {
            CircularProgressIndicator(modifier = Modifier.padding(padding))
        } else {
            SelectionContainer {
                Text(
                    text = parseMarkdown(minutes!!.markdownContent),
                    modifier = Modifier
                        .padding(padding)
                        .padding(16.dp)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

fun parseMarkdown(text: String) = buildAnnotatedString {
    // A very simple Markdown to AnnotatedString parser
    // Handling bold: **text** and ## headings
    val lines = text.split("
")
    for (line in lines) {
        if (line.startsWith("## ")) {
            withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontSize = MaterialTheme.typography.headlineSmall.fontSize)) {
                append(line.removePrefix("## ") + "

")
            }
        } else if (line.startsWith("# ")) {
            withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontSize = MaterialTheme.typography.headlineMedium.fontSize)) {
                append(line.removePrefix("# ") + "

")
            }
        } else {
            // Very naive bold parser
            var i = 0
            while (i < line.length) {
                if (i < line.length - 1 && line[i] == '*' && line[i + 1] == '*') {
                    val endToken = line.indexOf("**", i + 2)
                    if (endToken != -1) {
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                            append(line.substring(i + 2, endToken))
                        }
                        i = endToken + 2
                    } else {
                        append(line[i])
                        i++
                    }
                } else {
                    append(line[i])
                    i++
                }
            }
            append("
")
        }
    }
}

private fun shareContent(context: Context, text: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    context.startActivity(Intent.createChooser(intent, "회의록 공유"))
}
