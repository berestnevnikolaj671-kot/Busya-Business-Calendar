package org.busya.business.calendar

import android.app.Application
import org.busya.business.calendar.notifications.ReminderScheduler

class BusyaApp : Application() {
    override fun onCreate() {
        super.onCreate()
        ReminderScheduler.ensureChannel(this)
    }
}
