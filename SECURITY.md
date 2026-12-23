# Security Policy / Политика безопасности

## 🇷🇺 Русский
- **Шифрование**: локальный и облачный сейф шифруются алгоритмом `AES-256-GCM` с выведением ключа `PBKDF2-HMAC-SHA256` (100 000 итераций, случайные salt 16 байт и IV 12 байт).
- **Изоляция приватных данных**: скрытые календари («двойное дно») никогда не экспортируются в виджет на рабочий стол и не отправляются в системные уведомления.
- **Сообщить об уязвимости**: откройте Issue с пометкой `[SECURITY]` (без публикации реальных токенов и персональных данных).

## 🇬🇧 English
- **Encryption**: local and cloud vaults are encrypted with `AES-256-GCM` using `PBKDF2-HMAC-SHA256` (100,000 iterations, random 16-byte salt and 12-byte IV).
- **Privacy isolation**: hidden-vault calendars are never exported to the home screen widget or system notification tray.
- **Reporting a vulnerability**: please open a GitHub Issue tagged `[SECURITY]` without including any live tokens or personal data.
