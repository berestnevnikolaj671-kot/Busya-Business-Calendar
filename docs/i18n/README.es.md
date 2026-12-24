<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · **🇪🇸 Español** · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** es una aplicación Android nativa creada con **Kotlin (Jetpack Compose / Material 3)** — un calendario empresarial autónomo con **cifrado de extremo a extremo Zero-Knowledge (E2EE)**, notificaciones exactas fiables del sistema y un widget redimensionable para la pantalla de inicio.

## Características principales

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — todos los eventos, tareas, clientes y facturación se cifran directamente en el dispositivo. El formato de contenedor `busya-cal-e2ee-v2` (`.bcal`) es 100% compatible con la versión web autónoma.
- **Bóveda oculta («doble fondo»)** — segunda contraseña independiente para ocultar calendarios secretos.
- **Paquete de invitado solo lectura (`.bcal-ro`)** — comparte calendarios en modo de solo lectura ocultando automáticamente los títulos de eventos privados.
- **Notificaciones exactas fiables (`AlarmManager`)** — alarmas precisas `setExactAndAllowWhileIdle()`, canal `IMPORTANCE_HIGH`, sonido, vibración, botón **«Posponer 10 min» (Snooze)**, restauración tras reiniciar (`BootReceiver`) y solicitud `POST_NOTIFICATIONS` (Android 13+). Los calendarios ocultos nunca se filtran a las notificaciones.
- **Widget para pantalla de inicio (`4×2`, redimensionable)** — widget negro y dorado con lista desplazable de los próximos 7 días, botones **`+ Новое`** (entrada rápida por frase) y **`⟳`** (actualizar), y controles de privacidad (enmascarar eventos privados, excluir calendarios ocultos).
- **5 vistas de calendario**: Mes, Semana, Día (con segunda zona horaria opcional), Agenda, Mapa de calor anual + panel KPI.
- **Entrada rápida en lenguaje natural (ruso)**: reconoce fechas relativas, días de la semana, `dd.MM`, horas, duraciones y `#etiquetas`.
- **Recurrencia (RRULE)**: diario, días laborables, días específicos de la semana, mensual, anual, `COUNT`/`UNTIL` y fechas excluidas (`exdates`).
- **Negocios y productividad**:
  - tareas (To-Do) convertibles en eventos del calendario;
  - rastreador de tiempo en vivo (persistente tras reiniciar la app);
  - clientes CRM, facturación, exportación **CSV (Excel)** y generador de **factura HTML** imprimible;
  - buscador de huecos libres (**Free-Busy**) con márgenes;
  - analítica de tiempo y carga de trabajo con gráfico circular;
  - recursos / salas de reuniones con detección de conflictos;
  - acta de reunión (MoM), lista de verificación Markdown y conversión a tareas.
- **Sincronización en la nube E2EE**: **GitHub REST API** (incluidos archivos > 1 MB mediante Git Blobs API) y **WebDAV** (Nextcloud, Disroot, Yandex), código de conexión y diagnóstico de red.
- **Importación y exportación**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 temas**: Dorado (predeterminado), Oscuro, AMOLED, Claro + 7 colores de acento.

## Instalar APK

1. Descarga **`BusyaCalendar-debug.apk`** desde [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Abre el archivo en Android 8.0+ (API 26+) y confirma la instalación.
3. En **Ajustes → General** concede permiso de notificaciones (y opcionalmente alarmas exactas).
4. Mantén pulsada la pantalla de inicio → **Widgets → Busya Calendar**.

## Compilar desde el código fuente

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Abre en Android Studio (JDK 17, Android SDK 34) y ejecuta:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Estructura del proyecto

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Inicialización del canal de notificaciones
├── MainActivity.kt              # Compose UI, permisos, importación/exportación SAF
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Modelos de datos y serialización org.json
├── data/
│   ├── VaultStore.kt            # Bóveda local y fusión LWW
│   ├── RecurrenceEngine.kt      # Expansión de recurrencias (segura para DST)
│   ├── QuickAddParser.kt        # Analizador de entrada rápida en ruso
│   ├── IcsCodec.kt              # Importación/exportación RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) y WebDAV
│   ├── BusinessLogic.kt         # CRM, facturación, Free-Busy, conflictos
│   └── DateUtils.kt             # Utilidades de fecha y zona horaria
├── notifications/
│   ├── ReminderScheduler.kt     # Alarmas exactas AlarmManager
│   ├── ReminderReceiver.kt      # Entrega de notificaciones y Snooze 10 min
│   └── BootReceiver.kt          # Restauración tras reiniciar
├── widget/
│   ├── WidgetSnapshotStore.kt   # Instantánea segura de eventos para el widget
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (lista de eventos)
└── ui/                          # Pantallas Jetpack Compose y temas
```

## Licencia

Publicado en el dominio público bajo **[The UNLICENSE](../../LICENSE)**.
