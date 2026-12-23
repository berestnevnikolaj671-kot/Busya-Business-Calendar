package org.busya.calendar

import android.app.Application
import org.busya.calendar.notifications.ReminderScheduler

class BusyaApp : Application() {
    override fun onCreate() {
        super.onCreate()
        ReminderScheduler.ensureChannel(this)
    }
}
