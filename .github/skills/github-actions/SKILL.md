---
name: github-actions
description: Налаштування неперервної інтеграції; workflow запускає лише скрипти збірки.
---

# Застосування
Після того як `build.sh` і `build.cmd` працюють локально.

# Що потрібно на вході
Робочі скрипти збірки.

# Що отримуємо
`.github/workflows/ci.yml`:
- `on`: push і pull_request у `develop`, `master`;
- одна job `build-test`, `strategy.matrix.os: [ubuntu-latest, windows-latest, macos-latest]`, `fail-fast: false`;
- кроки: `actions/checkout@v4`; середовище – actions/setup-java@v4 (distribution microsoft, java-version 21); запуск `bash ./build.sh` (Linux/macOS) або `.\build.cmd` (Windows) за умовою `runner.os`;
- `actions/upload-artifact@v4` з виконуваним файлом hello; `permissions: contents: read`; без секретів.

# Перевірки
1. YAML коректний
2. є всі три ОС
3. немає власних команд складання – лише виклик скриптів
4. у GitHub Actions усі job зелені

# Приклад
Відкритий PR показує статус трьох перевірок.

# Що може піти не так
Артефакт не знайдено – неправильний шлях у upload-artifact.
