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
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.englishprep.ai.domain.models.PassageItem
import com.englishprep.ai.ui.theme.AppSpacing
import com.englishprep.ai.ui.theme.EnglishPrepTheme
import com.englishprep.ai.ui.theme.LocalSemanticStatusColors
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

data class ErrorSegmentSpan(
    val start: Int,
    val end: Int,
    val optionValue: String,
    val marker: String,
)

fun parseErrorSegments(prompt: String, options: List<String>): List<ErrorSegmentSpan> {
    val letters = listOf("A", "B", "C", "D")
    val markerHits = letters.mapNotNull { letter ->
        val token = "[$letter]"
        val idx = prompt.indexOf(token)
        if (idx >= 0) letter to idx else null
    }.sortedBy { it.second }

    if (markerHits.isEmpty()) return emptyList()

    return markerHits.mapIndexed { i, (letter, markerIdx) ->
        val token = "[$letter]"
        val nextMarkerIdx = markerHits.getOrNull(i + 1)?.second ?: prompt.length
        val option = options.firstOrNull { it.trimStart().startsWith(token) } ?: token
        val phrase = option.removePrefix(token).trim()
        val afterMarkerStart = (markerIdx + token.length).coerceAtMost(nextMarkerIdx)
        val matchedEnd = if (phrase.isNotEmpty()) {
            val foundAt = prompt.indexOf(phrase, startIndex = afterMarkerStart, ignoreCase = true)
            if (foundAt in afterMarkerStart until nextMarkerIdx) {
                (foundAt + phrase.length).coerceAtMost(nextMarkerIdx)
            } else {
                // Trim trailing punctuation from phrase if sentence punctuation shifted
                val trimmed = phrase.trimEnd(',', '.', ';', ':')
                val fallbackAt = if (trimmed.isNotEmpty()) {
                    prompt.indexOf(trimmed, startIndex = afterMarkerStart, ignoreCase = true)
                } else -1
                if (fallbackAt in afterMarkerStart until nextMarkerIdx) {
                    (fallbackAt + trimmed.length).coerceAtMost(nextMarkerIdx)
                } else {
                    (markerIdx + token.length).coerceAtMost(prompt.length)
                }
            }
        } else {
            (markerIdx + token.length).coerceAtMost(prompt.length)
        }
        ErrorSegmentSpan(
            start = markerIdx,
            end = matchedEnd,
            optionValue = option,
            marker = token,
        )
    }
}

@Composable
fun InteractiveErrorSentence(
    prompt: String,
    options: List<String>,
    selectedOption: String,
    onSelectOption: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val segments = androidx.compose.runtime.remember(prompt, options) {
        parseErrorSegments(prompt, options)
    }
    if (segments.isEmpty()) {
        Text(
            text = prompt,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = modifier,
        )
        return
    }
    val statusColors = LocalSemanticStatusColors.current
    val haptics = LocalHapticFeedback.current
    val primaryColor = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val onPrimaryContainer = MaterialTheme.colorScheme.onPrimaryContainer

    val annotated = buildAnnotatedString {
        var cursor = 0
        segments.forEach { seg ->
            if (seg.start > cursor) {
                append(prompt.substring(cursor, seg.start))
            }
            val isSelected = selectedOption == seg.optionValue
            val style = SpanStyle(
                color = if (isSelected) onPrimaryContainer else primaryColor,
                background = if (isSelected) primaryContainer else androidx.compose.ui.graphics.Color.Transparent,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                textDecoration = TextDecoration.Underline,
            )
            withLink(
                LinkAnnotation.Clickable(
                    tag = seg.optionValue,
                    styles = TextLinkStyles(style = style),
                    linkInteractionListener = {
                        if (statusColors.hapticsEnabled) {
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        }
                        onSelectOption(seg.optionValue)
                    },
                ),
            ) {
                val rawSpan = prompt.substring(seg.start, seg.end)
                val tokenLen = seg.marker.length
                if (rawSpan.startsWith(seg.marker) && rawSpan.length > tokenLen) {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, textDecoration = TextDecoration.None)) {
                        append(seg.marker)
                    }
                    append(rawSpan.substring(tokenLen))
                } else {
                    append(rawSpan)
                }
            }
            cursor = seg.end
        }
        if (cursor < prompt.length) {
            append(prompt.substring(cursor))
        }
    }

    Text(
        text = annotated,
        style = MaterialTheme.typography.bodyLarge.copy(lineHeight = MaterialTheme.typography.bodyLarge.lineHeight * 1.15f),
        color = MaterialTheme.colorScheme.onSurface,
        modifier = modifier,
    )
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
