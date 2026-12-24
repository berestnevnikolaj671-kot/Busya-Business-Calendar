<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · **🇵🇹 Português** · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** é uma aplicação Android nativa desenvolvida em **Kotlin (Jetpack Compose / Material 3)** — um calendário de negócios autónomo com **encriptação ponta a ponta Zero-Knowledge (E2EE)**, notificações exatas fiáveis do sistema e um widget redimensionável para o ecrã inicial.

## Funcionalidades Principais

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — todos os eventos, tarefas, clientes e faturação são encriptados localmente no dispositivo. O formato de contentor `busya-cal-e2ee-v2` (`.bcal`) é 100% compatível com a versão web autónoma.
- **Cofre oculto («duplo fundo»)** — segunda palavra-passe independente para ocultar calendários secretos.
- **Pacote de convidado só de leitura (`.bcal-ro`)** — partilha de calendários em modo só de leitura ocultando automaticamente títulos de eventos privados.
- **Notificações exatas fiáveis (`AlarmManager`)** — alarmes precisos `setExactAndAllowWhileIdle()`, canal `IMPORTANCE_HIGH`, som, vibração, botão **«Adiar 10 min» (Snooze)**, restauro após reinício (`BootReceiver`) e fluxo de permissão `POST_NOTIFICATIONS` (Android 13+). Os calendários ocultos nunca surgem em notificações.
- **Widget para o ecrã inicial (`4×2`, redimensionável)** — widget preto e dourado com lista deslocável dos próximos 7 dias, botões **`+ Новое`** (adição rápida por frase) e **`⟳`** (atualizar) e controlos de privacidade (mascarar eventos privados, excluir calendários ocultos).
- **5 Vistas de Calendário**: Mês, Semana, Dia (com suporte para segundo fuso horário), Agenda, Mapa de calor anual + painel KPI.
- **Adição rápida em linguagem natural (russo)**: reconhece datas relativas, dias da semana, `dd.MM`, horas, durações e `#etiquetas`.
- **Recorrência (RRULE)**: diariamente, dias úteis, dias da semana específicos, mensalmente, anualmente, `COUNT`/`UNTIL` e datas excluídas (`exdates`).
- **Negócios e Produtividade**:
  - tarefas (To-Do) conversíveis em eventos do calendário;
  - rastreador de tempo em tempo real (mantido após reinício da aplicação);
  - clientes CRM, faturação, exportação **CSV (Excel)** e gerador de **fatura/recibo HTML**;
  - pesquisa de intervalos livres (**Free-Busy**) com margens;
  - análise de tempo e carga de trabalho com gráfico circular;
  - recursos / salas de reunião com deteção de conflitos;
  - ata de reunião (MoM), lista de verificação Markdown e conversão de itens em tarefas.
- **Sincronização na nuvem E2EE**: **GitHub REST API** (incluindo ficheiros > 1 MB via Git Blobs API) e **WebDAV** (Nextcloud, Disroot, Yandex), código de ligação e diagnóstico de rede.
- **Importação e Exportação**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 Temas**: Dourado (predefinição), Escuro, AMOLED, Claro + 7 cores de destaque.

## Instalar APK

1. Transfira **`BusyaCalendar-debug.apk`** a partir de [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Abra o ficheiro no Android 8.0+ (API 26+) e confirme a instalação.
3. Em **Definições → Geral**, conceda permissão de notificações (e opcionalmente alarmes exatos).
4. Mantenha premido o ecrã inicial → **Widgets → Busya Calendar**.

## Compilar a partir do Código Fonte

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Abra no Android Studio (JDK 17, Android SDK 34) e execute:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Estrutura do Projeto

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Inicialização do canal de notificações
├── MainActivity.kt              # Compose UI, permissões, importação/exportação SAF
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Modelos de dados e serialização org.json
├── data/
│   ├── VaultStore.kt            # Cofre local e fusão LWW
│   ├── RecurrenceEngine.kt      # Expansão de recorrências (segura para DST)
│   ├── QuickAddParser.kt        # Analisador de adição rápida em russo
│   ├── IcsCodec.kt              # Importação/exportação RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) e WebDAV
│   ├── BusinessLogic.kt         # CRM, faturação, Free-Busy, conflitos
│   └── DateUtils.kt             # Utilitários de datas e fusos horários
├── notifications/
│   ├── ReminderScheduler.kt     # Alarmes exatos AlarmManager
│   ├── ReminderReceiver.kt      # Entrega de notificações e Snooze 10 min
│   └── BootReceiver.kt          # Restauro após reinício
├── widget/
│   ├── WidgetSnapshotStore.kt   # Instantâneo seguro de eventos para o widget
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (lista de eventos)
└── ui/                          # Ecrãs Jetpack Compose e temas
```

## Licença

Libertado para o domínio público sob **[The UNLICENSE](../../LICENSE)**.
