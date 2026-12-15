package com.quickpower.app

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect

private val darkColors = darkColorScheme(
    surface = Color(0xFF0D1117),
    primary = Color(0xFF60A5FA),
    onPrimary = Color(0xFF08203E),
    onSurface = Color(0xFFF0F6FC),
    onSurfaceVariant = Color(0xFF9FB3C8),
    outline = Color(0xFF334E68),
)

private val lightColors = lightColorScheme(
    surface = Color(0xFFF8FAFC),
    primary = Color(0xFF2563EB),
    onPrimary = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0F172A),
    onSurfaceVariant = Color(0xFF475569),
    outline = Color(0xFFCBD5E1),
)

@Composable
fun SetupScreen(onOpenPowerDialog: () -> Unit) {
    val context = LocalContext.current
    val colors = if (isSystemInDarkTheme()) darkColors else lightColors
    var isServiceRunning by remember { mutableStateOf(PowerAccessibilityService.isRunning) }

    LifecycleResumeEffect(context) {
        isServiceRunning = PowerAccessibilityService.isRunning
        onPauseOrDispose {}
    }

    MaterialTheme(colorScheme = colors) {
        SetupContent(
            isServiceRunning = isServiceRunning,
            onPrimaryClick = {
                if (isServiceRunning) {
                    onOpenPowerDialog()
                } else {
                    context.openSettings(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                }
            },
            onAppInfoClick = { context.openAppInfo() },
        )
    }
}

@Composable
private fun SetupContent(
    isServiceRunning: Boolean,
    onPrimaryClick: () -> Unit,
    onAppInfoClick: () -> Unit,
) {
    val palette = MaterialTheme.colorScheme
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_power_tile),
                contentDescription = null,
                tint = palette.primary,
                modifier = Modifier.size(64.dp),
            )
            Spacer(Modifier.height(20.dp))
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = stringResource(if (isServiceRunning) R.string.service_active else R.string.setup_description),
                modifier = Modifier.widthIn(max = 400.dp),
                color = if (isServiceRunning) palette.primary else palette.onSurfaceVariant,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyLarge,
            )
            Spacer(Modifier.height(32.dp))
            val buttonSize = Modifier.widthIn(max = 400.dp).fillMaxWidth().heightIn(min = 52.dp)
            Button(onClick = onPrimaryClick, modifier = buttonSize) {
                val label = if (isServiceRunning) R.string.open_power_dialog else R.string.enable_accessibility
                Text(stringResource(label))
            }
            if (!isServiceRunning) {
                Spacer(Modifier.height(12.dp))
                OutlinedButton(onClick = onAppInfoClick, modifier = buttonSize) {
                    Text(stringResource(R.string.app_info))
                }
                Spacer(Modifier.height(20.dp))
                Text(
                    text = stringResource(R.string.setup_hint),
                    color = palette.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
    }
}

private fun Context.openSettings(action: String) {
    try {
        startActivity(Intent(action))
    } catch (_: ActivityNotFoundException) {
        openAppInfo()
    }
}

private fun Context.openAppInfo() {
    val uri = Uri.fromParts("package", packageName, null)
    startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, uri))
}
