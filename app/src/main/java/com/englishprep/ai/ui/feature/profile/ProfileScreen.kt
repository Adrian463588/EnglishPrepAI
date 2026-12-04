package com.englishprep.ai.ui.feature.profile

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishprep.ai.data.datastore.AppLanguage
import com.englishprep.ai.data.datastore.ThemeMode
import com.englishprep.ai.data.room.ModelInstallEntity
import com.englishprep.ai.domain.engines.LlmModelState
import com.englishprep.ai.domain.engines.SttModelState
import com.englishprep.ai.ui.components.InlineFeedback
import com.englishprep.ai.ui.components.PreferenceRow
import com.englishprep.ai.ui.components.ResponsiveScreenContainer
import com.englishprep.ai.ui.components.SectionHeading
import com.englishprep.ai.ui.theme.AppSpacing

@Composable
fun ProfileRoute(
    onOpenModelManager: () -> Unit = {},
    viewModel: ProfileViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val gemmaLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let(viewModel::importGemma4Saf)
    }
    val whisperLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri: Uri? ->
        uri?.let(viewModel::importWhisperFolderSaf)
    }
    val packLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let(viewModel::importStudyPackSaf)
    }
    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri: Uri? ->
        uri?.let(viewModel::exportBackupToUri)
    }
    val restoreLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let(viewModel::importBackupFromUri)
    }
    val notifLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        viewModel.setReminder(granted)
    }

    ProfileScreen(
        state = state,
        onSelectLanguage = viewModel::setLanguage,
        onSelectTheme = viewModel::setThemeMode,
        onSelectSpeed = viewModel::setAudioSpeed,
        onToggleFontBoost = viewModel::setFontScaleBoost,
        onToggleReduceMotion = viewModel::setReduceMotion,
        onToggleHaptics = viewModel::setHaptics,
        onToggleReminder = { enabled ->
            if (enabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val ok = ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
                    PackageManager.PERMISSION_GRANTED
                if (ok) viewModel.setReminder(true) else notifLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                viewModel.setReminder(enabled)
            }
        },
        onOpenModelManager = onOpenModelManager,
        onImportGemma4 = { gemmaLauncher.launch(arrayOf("*/*")) },
        onImportWhisper = { whisperLauncher.launch(null) },
        onImportPack = { packLauncher.launch(arrayOf("application/json", "application/zip")) },
        onActivateModel = viewModel::activateModel,
        onDeleteModel = viewModel::deleteModel,
        onOpenExternalUrl = { url ->
            runCatching {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
            }
        },
        onExportBackup = { exportLauncher.launch("english_prep_backup.json") },
        onRestoreBackup = { restoreLauncher.launch(arrayOf("application/json")) },
        onDeleteAllData = viewModel::deleteAllUserData,
        onDismissBanner = viewModel::dismissBanner,
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
    state: ProfileUiState,
    onSelectLanguage: (AppLanguage) -> Unit,
    onSelectTheme: (ThemeMode) -> Unit,
    onSelectSpeed: (Float) -> Unit,
    onToggleFontBoost: (Boolean) -> Unit,
    onToggleReduceMotion: (Boolean) -> Unit,
    onToggleHaptics: (Boolean) -> Unit,
    onToggleReminder: (Boolean) -> Unit,
    onImportGemma4: () -> Unit,
    onImportWhisper: () -> Unit,
    onImportPack: () -> Unit,
    onActivateModel: (ModelInstallEntity) -> Unit,
    onDeleteModel: (String) -> Unit,
    onOpenExternalUrl: (String) -> Unit,
    onExportBackup: () -> Unit,
    onRestoreBackup: () -> Unit,
    onDeleteAllData: () -> Unit,
    onDismissBanner: () -> Unit,
    onOpenModelManager: () -> Unit = {},
    modifier: Modifier = Modifier,
    deviceMemorySummaryOverride: String? = null,
) {
    var showDeleteConfirm by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showThemeDialog by remember { mutableStateOf(false) }
    var showSecurityDialog by remember { mutableStateOf(false) }
    var showOssLicenses by remember { mutableStateOf(false) }

    ResponsiveScreenContainer(maxWidth = 760.dp, modifier = modifier) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(AppSpacing.md),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.md),
        ) {
            item {
                Text(
                    text = "Profil",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.semantics { heading() },
                )
            }

            if (state.isBusy) {
                item { LinearProgressIndicator(modifier = Modifier.fillMaxWidth()) }
            }

            if (state.statusBanner != null || state.errorBanner != null) {
                item {
                    InlineFeedback(
                        visible = true,
                        isSuccess = state.errorBanner == null,
                        title = if (state.errorBanner == null) "Informasi" else "Berkas belum siap",
                        body = state.errorBanner ?: state.statusBanner.orEmpty(),
                        actionLabel = "Tutup",
                        onAction = onDismissBanner,
                    )
                }
            }

            item {
                val context = androidx.compose.ui.platform.LocalContext.current
                val deviceMemorySummary = deviceMemorySummaryOverride ?: remember(context) { formatDeviceMemorySummary(context) }
                val isLlmReady = state.llmState is LlmModelState.Ready
                val aiBadgeText = when (state.llmState) {
                    is LlmModelState.Ready -> "Tutor Gemma 4 siap offline"
                    is LlmModelState.Loading -> "Menyiapkan model Gemma 4…"
                    is LlmModelState.Error -> "Periksa berkas model tutor"
                    LlmModelState.Unloaded -> "Pencarian materi lokal aktif"
                }
                val aiSummary = when (state.llmState) {
                    is LlmModelState.Ready -> "Tutor Gemma 4 & pencarian materi siap"
                    is LlmModelState.Loading -> "Memuat bobot model ke memori…"
                    is LlmModelState.Error -> "Periksa pengaturan atau pasang ulang model"
                    LlmModelState.Unloaded -> if (state.sttState is SttModelState.Ready) {
                        "Transkrip Speaking aktif • Impor Gemma 4 via SAF"
                    } else {
                        "Ketuk untuk impor model Gemma 4 atau transkrip"
                    }
                }
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(AppSpacing.md),
                        verticalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                    ) {
                        SectionHeading(text = "AI Tutor & Model Lokal")
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = if (isLlmReady) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceContainerHighest
                            },
                        ) {
                            Text(
                                text = aiBadgeText,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isLlmReady) {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                modifier = Modifier.padding(horizontal = AppSpacing.sm, vertical = AppSpacing.xs),
                            )
                        }
                        Text(
                            text = deviceMemorySummary,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                        PreferenceRow(
                            title = "Atur tutor dan transkrip",
                            subtitle = aiSummary,
                            onClick = onOpenModelManager,
                        )
                    }
                }
            }

            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(AppSpacing.md)) {
                        SectionHeading(text = "Preferensi Belajar")
                        Spacer(modifier = Modifier.height(AppSpacing.xs))
                        PreferenceRow(
                            title = "Bahasa Antarmuka",
                            subtitle = state.settings.language.label,
                            onClick = { showLanguageDialog = true },
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                        PreferenceRow(
                            title = "Tampilan",
                            subtitle = state.settings.themeMode.label,
                            onClick = { showThemeDialog = true },
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                        Column(modifier = Modifier.padding(vertical = AppSpacing.sm)) {
                            Text("Kecepatan Audio Default (Latihan)", style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(AppSpacing.xs))
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
                                listOf(0.85f, 1.0f, 1.15f, 1.25f).forEach { sp ->
                                    FilterChip(
                                        selected = kotlin.math.abs(state.settings.audioSpeedPractice - sp) < 0.05f,
                                        onClick = { onSelectSpeed(sp) },
                                        label = { Text("${sp}x") },
                                        modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                    )
                                }
                            }
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                        ToggleRow("Perbesar Skala Teks Bacaan", state.settings.fontScaleBoost, onToggleFontBoost)
                        ToggleRow("Kurangi Animasi", state.settings.reduceMotion, onToggleReduceMotion)
                        ToggleRow("Getar Haptik Saat Selesai", state.settings.hapticsEnabled, onToggleHaptics)
                        ToggleRow("Pengingat Belajar Harian (Lokal)", state.settings.reminderEnabled, onToggleReminder)
                    }
                }
            }

            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(AppSpacing.md)) {
                        SectionHeading(text = "Konten & Cadangan Offline")
                        Spacer(modifier = Modifier.height(AppSpacing.xs))
                        PreferenceRow(
                            title = "Paket Soal & Audio",
                            subtitle = "Tambahkan paket dari penyimpanan perangkat",
                            onClick = onImportPack,
                            trailing = {
                                Text(
                                    text = "Impor",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                            },
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                        PreferenceRow(
                            title = "Ekspor Cadangan Data",
                            subtitle = "Simpan riwayat dan progres sebagai cadangan",
                            onClick = onExportBackup,
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                        PreferenceRow(
                            title = "Pulihkan Cadangan Data",
                            subtitle = "Muat ulang riwayat dari cadangan",
                            onClick = onRestoreBackup,
                        )
                        state.securityPosture?.let { posture ->
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                            val modeLabel = if (posture.r8ExpectedOnRelease) {
                                "Aplikasi distribusi"
                            } else {
                                "Aplikasi uji coba"
                            }
                            PreferenceRow(
                                title = "Keamanan aplikasi",
                                subtitle = modeLabel,
                                onClick = { showSecurityDialog = true },
                            )
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                        PreferenceRow(
                            title = "Lihat Lisensi Open-Source & Pihak Ketiga",
                            subtitle = "2.130 soal latihan, 82 modul, 260 kosakata, 54 sampel & audio lokal • Skor latihan non-resmi",
                            onClick = { showOssLicenses = true },
                        )
                    }
                }
            }

            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.25f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.error.copy(alpha = 0.45f),
                    ),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(AppSpacing.md)) {
                        Text(
                            text = "Zona Berbahaya",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.error,
                        )
                        Spacer(modifier = Modifier.height(AppSpacing.xs))
                        PreferenceRow(
                            title = "Hapus Semua Riwayat Belajar",
                            subtitle = "Hapus sesi ujian, skor, progres, & riwayat chat dari perangkat",
                            onClick = { showDeleteConfirm = true },
                            trailing = {
                                Text(
                                    text = "Hapus",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.error,
                                )
                            },
                        )
                    }
                }
            }
        }
    }

    if (showLanguageDialog) {
        AlertDialog(
            onDismissRequest = { showLanguageDialog = false },
            title = { Text("Bahasa Antarmuka") },
            text = {
                Column {
                    AppLanguage.entries.forEach { lang ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = AppSpacing.minTouchTarget)
                                .clickable {
                                    onSelectLanguage(lang)
                                    showLanguageDialog = false
                                },
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            RadioButton(selected = state.settings.language == lang, onClick = null)
                            Spacer(modifier = Modifier.width(AppSpacing.sm))
                            Text(text = lang.label, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showLanguageDialog = false }) { Text("Tutup") }
            },
        )
    }

    if (showThemeDialog) {
        AlertDialog(
            onDismissRequest = { showThemeDialog = false },
            title = { Text("Tema Warna") },
            text = {
                Column {
                    ThemeMode.entries.forEach { mode ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = AppSpacing.minTouchTarget)
                                .clickable {
                                    onSelectTheme(mode)
                                    showThemeDialog = false
                                },
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            RadioButton(selected = state.settings.themeMode == mode, onClick = null)
                            Spacer(modifier = Modifier.width(AppSpacing.sm))
                            Text(text = mode.label, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showThemeDialog = false }) { Text("Tutup") }
            },
        )
    }

    if (showSecurityDialog) {
        val posture = state.securityPosture
        if (posture != null) {
            val sigStatus = when (posture.signatureMatchesExpected) {
                true -> "Tanda tangan aplikasi cocok."
                false -> "Tanda tangan aplikasi berbeda dari yang diharapkan."
                null -> "Tanda tangan aplikasi belum dibandingkan."
            }
            AlertDialog(
                onDismissRequest = { showSecurityDialog = false },
                title = { Text("Keamanan aplikasi") },
                text = {
                    Text(
                        text = (if (posture.r8ExpectedOnRelease) "Aplikasi distribusi\n" else "Aplikasi uji coba\n") +
                            "$sigStatus\n" +
                            if (posture.allowBackupEnabled) "Cadangan sistem aktif." else "Cadangan sistem nonaktif.",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                },
                confirmButton = {
                    TextButton(onClick = { showSecurityDialog = false }) { Text("Tutup") }
                },
            )
        }
    }

    if (showOssLicenses) {
        AlertDialog(
            onDismissRequest = { showOssLicenses = false },
            title = { Text("Lisensi Open-Source & Atribusi") },
            text = {
                Text(
                    text = "Materi mencakup latihan orisinal dan sumber berlisensi terbuka. Lihat sumber pada paket bacaan QuALITY. Hasil latihan berlaku untuk pembelajaran mandiri.\n\n" +
                        "• AndroidX Jetpack Compose, Material 3, Room, DataStore, WorkManager, Navigation, Hilt (Apache-2.0)\n" +
                        "• AndroidX Media3 ExoPlayer 1.5.1 (Apache-2.0)\n" +
                        "• Kotlin Standard Library, Coroutines, Serialization (Apache-2.0)\n" +
                        "• Google LiteRT-LM Android 0.13.1 (Apache-2.0)\n" +
                        "• Microsoft ONNX Runtime Android 1.22.0 (MIT)\n" +
                        "• JUnit 4 (EPL-1.0), Robolectric (MIT), Turbine (Apache-2.0)\n\n" +
                        "TOEFL, TOEFL ITP, dan TOEFL iBT adalah merek dagang ETS. IELTS adalah merek dagang Cambridge Assessment English / British Council / IDP. Aplikasi ini independen dan tidak berafiliasi dengan pemilik merek tersebut.",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                )
            },
            confirmButton = {
                TextButton(onClick = { showOssLicenses = false }) { Text("Tutup") }
            },
        )
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Hapus seluruh riwayat belajar?") },
            text = { Text("Riwayat sesi ujian, skor, progres modul, dan percakapan tutor akan dihapus permanen dari perangkat.") },
            confirmButton = {
                TextButton(onClick = {
                    showDeleteConfirm = false
                    onDeleteAllData()
                }) {
                    Text("Hapus", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) { Text("Batal") }
            },
        )
    }
}

internal fun formatDeviceMemorySummary(context: android.content.Context): String {
    return runCatching {
        val am = context.getSystemService(android.content.Context.ACTIVITY_SERVICE) as? android.app.ActivityManager
        val memInfo = android.app.ActivityManager.MemoryInfo()
        am?.getMemoryInfo(memInfo)
        val totalRamGb = memInfo.totalMem.toDouble() / (1024.0 * 1024.0 * 1024.0)
        val freeStorageGb = context.filesDir.usableSpace.toDouble() / (1024.0 * 1024.0 * 1024.0)
        val ramText = if (totalRamGb >= 0.5) {
            String.format(java.util.Locale.US, "%.1f GB RAM", totalRamGb)
        } else {
            "RAM perangkat terdeteksi"
        }
        val storageText = if (freeStorageGb >= 0.1) {
            String.format(java.util.Locale.US, "%.1f GB ruang tersedia", freeStorageGb)
        } else {
            "Penyimpanan internal"
        }
        val compatText = if (totalRamGb in 0.5..5.9) {
            "Gemma 4 E2B IT memerlukan ±6 GB RAM dan ±2,6 GB penyimpanan"
        } else {
            "Kompatibel dengan Gemma 4 E2B IT (±2,6 GB)"
        }
        "$ramText • $storageText • $compatText"
    }.getOrElse { "Gemma 4 E2B IT memerlukan ±6 GB RAM dan ±2,6 GB penyimpanan" }
}

@Composable
private fun ToggleRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = AppSpacing.minTouchTarget)
            .toggleable(
                value = checked,
                role = Role.Switch,
                onValueChange = onCheckedChange,
            )
            .padding(vertical = AppSpacing.xs),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.width(AppSpacing.md))
        Switch(checked = checked, onCheckedChange = null)
    }
}
