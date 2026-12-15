package com.quickpower.app

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.Lifecycle

class MainActivity : ComponentActivity() {
    private var launchPowerOnFocus = false
    private var dialogScheduled = false
    private var dialogRequested = false
    private var sawDialogFocusLoss = false
    private val openDialog = Runnable { openPowerDialog() }

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (PowerAccessibilityService.isRunning) {
            setContentView(splashContentView())
            launchPowerOnFocus = true
            return
        }

        setContent {
            SetupScreen(onOpenPowerDialog = ::openPowerDialog)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (PowerAccessibilityService.isRunning && !dialogScheduled && !dialogRequested) {
            scheduleOpenPowerDialog()
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus && launchPowerOnFocus && !dialogScheduled && !dialogRequested) {
            scheduleOpenPowerDialog()
            return
        }
        if (!dialogRequested) return
        if (!hasFocus) {
            sawDialogFocusLoss = true
        } else if (sawDialogFocusLoss) {
            finish()
        }
    }

    private fun splashContentView(): View {
        val size = (288 * resources.displayMetrics.density).toInt()
        val icon = ImageView(this).apply {
            setImageResource(R.drawable.ic_splash_power)
            layoutParams = FrameLayout.LayoutParams(size, size, Gravity.CENTER)
        }
        return FrameLayout(this).apply { addView(icon) }
    }

    private fun scheduleOpenPowerDialog() {
        dialogScheduled = true
        window.decorView.postDelayed(openDialog, 120)
    }

    private fun openPowerDialog() {
        if (dialogRequested || isFinishing || isDestroyed) return
        window.decorView.removeCallbacks(openDialog)
        launchPowerOnFocus = false
        if (!lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            finish()
            return
        }

        dialogRequested = true
        if (!PowerAccessibilityService.openPowerDialog()) {
            Toast.makeText(this, R.string.power_unavailable, Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onStop() {
        super.onStop()
        if (dialogRequested && !isFinishing) finish()
    }

    override fun onDestroy() {
        window.decorView.removeCallbacks(openDialog)
        super.onDestroy()
    }
}
