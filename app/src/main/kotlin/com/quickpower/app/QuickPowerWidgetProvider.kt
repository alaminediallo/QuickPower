package com.quickpower.app

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import android.widget.Toast

private const val ACTION_OPEN_POWER_DIALOG = "com.quickpower.app.OPEN_POWER_DIALOG"

class QuickPowerWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        val intent = Intent(context, QuickPowerWidgetProvider::class.java).setAction(ACTION_OPEN_POWER_DIALOG)
        val click = PendingIntent.getBroadcast(context, 0, intent, PendingIntent.FLAG_IMMUTABLE)
        val views = RemoteViews(context.packageName, R.layout.quick_power_widget)
        views.setOnClickPendingIntent(R.id.power_widget, click)
        appWidgetManager.updateAppWidget(appWidgetIds, views)
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_OPEN_POWER_DIALOG) {
            super.onReceive(context, intent)
            return
        }

        if (!PowerAccessibilityService.isRunning) {
            context.startActivity(Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        } else if (!PowerAccessibilityService.openPowerDialog()) {
            Toast.makeText(context, R.string.power_unavailable, Toast.LENGTH_SHORT).show()
        }
    }
}
