package com.englishprep.ai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.OutlinedFlag
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.englishprep.ai.domain.models.PassageItem
import com.englishprep.ai.ui.theme.AppSpacing
import com.englishprep.ai.ui.theme.EnglishPrepTheme
import com.englishprep.ai.ui.theme.PassageTextStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamTopBar(
    section: String,
    questionLabel: String?,
    progress: Float,
    isFlagged: Boolean,
    onBack: () -> Unit,
    onToggleFlag: () -> Unit,
    onOpenQuestions: () -> Unit,
    timer: @Composable () -> Unit,
) {
    Column {
        TopAppBar(
            title = {
                Column {
                    Text(section, style = MaterialTheme.typography.titleMedium, maxLines = 1,
                        overflow = TextOverflow.Ellipsis, modifier = Modifier.semantics { heading() })
                    if (questionLabel != null) {
                        Text(questionLabel, style = MaterialTheme.typography.labelMedium.tabular(),
                            color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1,
                            overflow = TextOverflow.Ellipsis)
                    }
                }
            },
            navigationIcon = {
                IconButton(onClick = onBack, modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Keluar ujian")
                }
            },
            actions = {
                if (questionLabel != null) {
                    timer()
                    IconButton(onClick = onToggleFlag, modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp)) {
                        Icon(
                            if (isFlagged) Icons.Filled.Flag else Icons.Filled.OutlinedFlag,
                            contentDescription = if (isFlagged) "Hapus tanda ragu" else "Tandai soal",
                            tint = if (isFlagged) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    IconButton(onClick = onOpenQuestions, modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp)) {
                        Icon(Icons.Filled.GridView, contentDescription = "Daftar nomor soal")
                    }
                }
            },
        )
        if (questionLabel != null) {
            LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth().height(3.dp))
        }
    }
}

@Composable
fun PassageReader(passage: PassageItem, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, color = MaterialTheme.colorScheme.surfaceContainerLow) {
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState()).widthIn(max = 560.dp).padding(AppSpacing.lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.md),
        ) {
            Text(passage.title, style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.semantics { heading() })
            Text(passage.body, style = PassageTextStyle, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Preview
@Preview(uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun ExamComponentsPreview() {
    EnglishPrepTheme {
        Column {
            ExamTopBar("Reading", "Soal 1 dari 4", .25f, false, {}, {}, {}) {
                Text("18:24", style = MaterialTheme.typography.labelLarge.tabular())
            }
            PassageReader(PassageItem("preview", "preview", "Going off track",
                "The story of Britain's first magnetic levitation trains starts in the 1960s."))
        }
    }
}
