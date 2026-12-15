package com.quickpower.app

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.accessibility.AccessibilityEvent
import java.util.concurrent.atomic.AtomicReference

class PowerAccessibilityService : AccessibilityService() {
    override fun onServiceConnected() {
        active.set(this)
    }

    override fun onUnbind(intent: Intent): Boolean {
        active.compareAndSet(this, null)
        return super.onUnbind(intent)
    }

    override fun onDestroy() {
        active.compareAndSet(this, null)
        super.onDestroy()
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) = Unit

    override fun onInterrupt() = Unit

    companion object {
        private val active = AtomicReference<PowerAccessibilityService?>()

        val isRunning: Boolean
            get() = active.get() != null

        fun openPowerDialog(): Boolean =
            active.get()?.performGlobalAction(GLOBAL_ACTION_POWER_DIALOG) == true
    }
}
