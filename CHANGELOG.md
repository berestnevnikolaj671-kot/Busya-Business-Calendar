# Changelog / История изменений

## [v2.0.0] — 2026-12-23

### 🇷🇺 Русский
- Полная переработка Busya Calendar с автономного HTML/JS на нативный **Kotlin + Jetpack Compose (Material 3)**.
- Сохранены все функции веб-версии: E2EE (`AES-256-GCM`), 5 видов календаря, быстрый ввод, RRULE, To-Do, трекер времени, CRM, биллинг/CSV/HTML-акт, Free-Busy, аналитика, ресурсы, скрытый контур, `.bcal-ro`, `.ics`, GitHub/WebDAV синхронизация, 4 темы.
- **Исправлены уведомления**: переход на точные будильники `AlarmManager.setExactAndAllowWhileIdle()`, `NotificationChannel` (`IMPORTANCE_HIGH`), `ReminderReceiver` с `WakeLock` и кнопкой Snooze 10 мин, восстановление после перезагрузки через `BootReceiver`.
- **Добавлен виджет на рабочий стол** (`4×2`, масштабируемый): список событий на 7 дней, кнопки `+ Новое` и `⟳`, защита приватности.
- Собран и подписан готовый `BusyaCalendar-debug.apk` (Android 8.0+, APK Signature Scheme v2).

### 🇬🇧 English
- Full native rewrite from standalone HTML/JS to **Kotlin + Jetpack Compose (Material 3)**.
- Preserved all original features: E2EE (`AES-256-GCM`, compatible with `busya-cal-e2ee-v2`), 5 calendar views, NLP quick-add, RRULE recurrence, To-Do tasks, live timer, CRM, billing/CSV/HTML invoice, Free-Busy, analytics, resources, hidden vault, `.bcal-ro`, `.ics`, GitHub/WebDAV sync, 4 themes.
- **Fixed notification delivery**: native `AlarmManager.setExactAndAllowWhileIdle()`, `IMPORTANCE_HIGH` channel, `ReminderReceiver` with `WakeLock` and 10-min Snooze action, and `BootReceiver` reschedule on reboot/time change.
- **Added home screen widget** (`4×2`, resizable): scrollable 7-day agenda, quick-add `+ Новое`, refresh `⟳`, privacy masking and hidden calendar exclusion.
- Built and signed `BusyaCalendar-debug.apk` (Android 8.0+, APK Signature Scheme v2).
