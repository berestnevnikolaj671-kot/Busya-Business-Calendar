package org.busya.business.calendar.widget

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.widget.RemoteViews
import android.widget.RemoteViewsService
import org.busya.business.calendar.R

class BusyaWidgetService : RemoteViewsService() {
    override fun onGetViewFactory(intent: Intent): RemoteViewsFactory =
        BusyaWidgetFactory(applicationContext)
}

private class BusyaWidgetFactory(private val context: Context) : RemoteViewsService.RemoteViewsFactory {
    private var rows: List<WidgetEventRow> = emptyList()

    override fun onCreate() {
        rows = WidgetSnapshotStore.loadSnapshot(context)
    }

    override fun onDataSetChanged() {
        rows = WidgetSnapshotStore.loadSnapshot(context)
    }

    override fun onDestroy() {
        rows = emptyList()
    }

    override fun getCount(): Int = rows.size

    override fun getViewAt(position: Int): RemoteViews {
        val rv = RemoteViews(context.packageName, R.layout.widget_event_item)
        val item = rows.getOrNull(position) ?: return rv
        rv.setTextViewText(R.id.widget_item_title, item.title)
        rv.setTextViewText(R.id.widget_item_meta, item.meta)
        val barColor = try {
            Color.parseColor(item.colorHex)
        } catch (_: Exception) {
            Color.parseColor("#D4AF37")
        }
        rv.setInt(R.id.widget_item_bar, "setBackgroundColor", barColor)
        rv.setOnClickFillInIntent(R.id.widget_item_root, Intent())
        return rv
    }

    override fun getLoadingView(): RemoteViews? = null
    override fun getViewTypeCount(): Int = 1
    override fun getItemId(position: Int): Long = position.toLong()
    override fun hasStableIds(): Boolean = false
}
