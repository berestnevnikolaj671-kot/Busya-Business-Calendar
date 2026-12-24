<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · **🇮🇹 Italiano** · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** è un'app Android nativa sviluppata in **Kotlin (Jetpack Compose / Material 3)** — un calendario aziendale autonomo con **crittografia end-to-end Zero-Knowledge (E2EE)**, notifiche di sistema esatte e affidabili e un widget ridimensionabile per la schermata iniziale.

## Funzionalità Principali

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — tutti gli eventi, le attività, i clienti e la fatturazione vengono cifrati localmente sul dispositivo. Il formato contenitore `busya-cal-e2ee-v2` (`.bcal`) è compatibile al 100% con la versione web autonoma.
- **Cassaforte nascosta («doppio fondo»)** — seconda password indipendente per nascondere calendari segreti.
- **Pacchetto ospite di sola lettura (`.bcal-ro`)** — condividi calendari in sola lettura nascondendo automaticamente i titoli degli eventi privati.
- **Notifiche esatte affidabili (`AlarmManager`)** — sveglie precise `setExactAndAllowWhileIdle()`, canale `IMPORTANCE_HIGH`, suono, vibrazione, pulsante **«Posticipa 10 min» (Snooze)**, ripristino dopo il riavvio (`BootReceiver`) e gestione del permesso `POST_NOTIFICATIONS` (Android 13+). I calendari nascosti non trapelano mai nelle notifiche.
- **Widget schermata iniziale (`4×2`, ridimensionabile)** — widget nero e oro con elenco scorrevole dei prossimi 7 giorni, pulsanti **`+ Новое`** (inserimento rapido) e **`⟳`** (aggiorna) e controlli di privacy (mascheramento eventi privati, esclusione dei calendari nascosti).
- **5 viste calendario**: Mese, Settimana, Giorno (con secondo fuso orario opzionale), Agenda, Mappa termica annuale + pannello KPI.
- **Inserimento rapido in linguaggio naturale (russo)**: riconosce date relative, giorni della settimana, `dd.MM`, orari, durate e `#tag`.
- **Ricorrenza (RRULE)**: giornaliera, giorni feriali, giorni specifici della settimana, mensile, annuale, `COUNT`/`UNTIL` e date escluse (`exdates`).
- **Business e Produttività**:
  - attività (To-Do) programmabili con un tocco nel calendario;
  - timer del lavoro in tempo reale (persistente al riavvio dell'app);
  - clienti CRM, fatturazione, esportazione **CSV (Excel)** e generatore di **fattura HTML** stampabile;
  - ricerca fasce libere (**Free-Busy**) con margini;
  - analisi del tempo e del carico di lavoro con grafico ad anello;
  - risorse / sale riunioni con rilevamento conflitti;
  - verbale di riunione (MoM), checklist Markdown e conversione in attività.
- **Sincronizzazione cloud E2EE**: **GitHub REST API** (inclusi file > 1 MB tramite Git Blobs API) e **WebDAV** (Nextcloud, Disroot, Yandex), codice di connessione e diagnostica di rete.
- **Importazione ed Esportazione**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 Temi**: Oro (predefinito), Scuro, AMOLED, Chiaro + 7 colori d'accento.

## Installazione APK

1. Scarica **`BusyaCalendar-debug.apk`** da [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Apri il file su Android 8.0+ (API 26+) e conferma l'installazione.
3. In **Impostazioni → Generali** concedi il permesso per le notifiche (e facoltativamente per le sveglie esatte).
4. Tieni premuta la schermata iniziale → **Widget → Busya Calendar**.

## Compilazione dal Codice Sorgente

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Apri in Android Studio (JDK 17, Android SDK 34) ed esegui:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Struttura del Progetto

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Inizializzazione del canale notifiche
├── MainActivity.kt              # Compose UI, permessi, import/export SAF
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Modelli dati e serializzazione org.json
├── data/
│   ├── VaultStore.kt            # Cassaforte locale e unione LWW
│   ├── RecurrenceEngine.kt      # Espansione ricorrenze (sicura per DST)
│   ├── QuickAddParser.kt        # Parser inserimento rapido in russo
│   ├── IcsCodec.kt              # Import/export RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) e WebDAV
│   ├── BusinessLogic.kt         # CRM, fatturazione, Free-Busy, conflitti
│   └── DateUtils.kt             # Utilità per date e fusi orari
├── notifications/
│   ├── ReminderScheduler.kt     # Sveglie esatte AlarmManager
│   ├── ReminderReceiver.kt      # Consegna notifiche e Snooze 10 min
│   └── BootReceiver.kt          # Ripristino dopo il riavvio
├── widget/
│   ├── WidgetSnapshotStore.kt   # Istantanea sicura eventi per il widget
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (elenco eventi)
└── ui/                          # Schermate Jetpack Compose e temi
```

## Licenza

Rilasciato nel pubblico dominio sotto **[The UNLICENSE](../../LICENSE)**.
