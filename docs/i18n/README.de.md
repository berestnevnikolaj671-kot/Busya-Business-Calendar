<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · **🇩🇪 Deutsch** · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** ist eine native Android-App in **Kotlin (Jetpack Compose / Material 3)** — ein autonomer Business-Kalender mit **Zero-Knowledge-Ende-zu-Ende-Verschlüsselung (E2EE)**, zuverlässigen exakten Systemerinnerungen und einem skalierbaren Startbildschirm-Widget.

## Hauptfunktionen

- **Zero-Knowledge-E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — alle Termine, Aufgaben, Kunden und Abrechnungen werden lokal auf dem Gerät verschlüsselt. Das Containerformat `busya-cal-e2ee-v2` (`.bcal`) ist zu 100 % mit der eigenständigen Webversion kompatibel.
- **Versteckter Tresor („doppelter Boden“)** — ein zweites unabhängiges Passwort zum Verbergen geheimer Kalender.
- **Schreibgeschütztes Gastpaket (`.bcal-ro`)** — Kalender schreibgeschützt teilen und Titel privater Termine automatisch verbergen.
- **Zuverlässige exakte Benachrichtigungen (`AlarmManager`)** — `setExactAndAllowWhileIdle()`, Kanal `IMPORTANCE_HIGH` mit Ton, Vibration, **„10 Min. schlummern“ (Snooze)**, automatische Wiederherstellung nach Neustart (`BootReceiver`) und Android-13+-`POST_NOTIFICATIONS`-Flow. Versteckte Kalender erscheinen niemals in Benachrichtigungen.
- **Startbildschirm-Widget (`4×2`, skalierbar)** — schwarz-goldenes Widget mit scrollbarer Liste der kommenden Termine für 7 Tage, **`+ Новое`** (Schnelleingabe) und **`⟳`** (Aktualisieren) sowie Datenschutzoptionen (private Termine maskieren, versteckte Kalender vollständig ausschließen).
- **5 Kalenderansichten**: Monat, Woche, Tag (mit optionaler zweiter Zeitzone), Agenda, Jahres-Heatmap + KPI-Leiste.
- **Schnelleingabe auf Russisch**: erkennt relative Daten, Wochentage, `dd.MM`, Uhrzeiten, Dauer und `#Tags`.
- **Wiederholungen (RRULE)**: täglich, werktags, bestimmte Wochentage, monatlich, jährlich, `COUNT`/`UNTIL` und Ausnahmetage (`exdates`).
- **Business & Produktivität**:
  - To-Do-Aufgaben mit Übernahme in den Kalender;
  - persistenter Live-Zeitracker;
  - CRM-Kunden, Abrechnung, **CSV-(Excel)**-Export und druckbarer **HTML-Rechnungsgenerator**;
  - **Free-Busy**-Suche nach freien Zeitfenstern mit Puffern;
  - Zeit- und Auslastungsanalyse mit Kreisdiagramm;
  - Ressourcen/Besprechungsräume mit Konfliktprüfung;
  - Besprechungsprotokoll (MoM), Markdown-Checklisten und Umwandlung in Aufgaben.
- **E2EE-Cloud-Synchronisierung**: **GitHub REST API** (inkl. Dateien > 1 MB via Git Blobs API) und **WebDAV** (Nextcloud, Disroot, Yandex), Verbindungscode und Netzwerkdiagnose.
- **Import & Export**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 Designs**: Gold (Standard), Dunkel, AMOLED, Hell + 7 Akzentfarben.

## APK installieren

1. Laden Sie **`BusyaCalendar-debug.apk`** unter [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) herunter.
2. Öffnen Sie die Datei unter Android 8.0+ (API 26+) und bestätigen Sie die Installation.
3. Erteilen Sie unter **Einstellungen → Allgemein** die Berechtigung für Benachrichtigungen (und optional exakte Alarme).
4. Startbildschirm gedrückt halten → **Widgets → Busya Calendar**.

## Aus dem Quellcode erstellen

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# In Android Studio (JDK 17, Android SDK 34) öffnen und ausführen:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Projektstruktur

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Initialisierung des Benachrichtigungskanals
├── MainActivity.kt              # Compose UI, Berechtigungen, SAF-Import/Export
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Datenmodelle und org.json-Serialisierung
├── data/
│   ├── VaultStore.kt            # Lokaler Tresor und LWW-Zusammenführung
│   ├── RecurrenceEngine.kt      # DST-sichere Wiederholungsberechnung
│   ├── QuickAddParser.kt        # Russischer Schnelleingabe-Parser
│   ├── IcsCodec.kt              # RFC 5545 (.ics) Import/Export
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) und WebDAV
│   ├── BusinessLogic.kt         # CRM, Abrechnung, Rechnungen, Free-Busy, Konflikte
│   └── DateUtils.kt             # Datums- und Zeitzonen-Hilfsfunktionen
├── notifications/
│   ├── ReminderScheduler.kt     # Exakte AlarmManager-Alarme
│   ├── ReminderReceiver.kt      # Benachrichtigungszustellung und Snooze 10 Min.
│   └── BootReceiver.kt          # Wiederherstellung nach Neustart
├── widget/
│   ├── WidgetSnapshotStore.kt   # Sicherer Termin-Snapshot für das Widget
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (Terminliste)
└── ui/                          # Jetpack-Compose-Bildschirme und Designs
```

## Lizenz

Unter **[The UNLICENSE](../../LICENSE)** in die Gemeinfreiheit entlassen.
