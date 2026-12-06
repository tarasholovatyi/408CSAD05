---
mode: agent
description: Генерація каркаса.
---
# /create-project

**Вимоги:** успішно виконана попередня команда сценарію.

**Послідовність дій:**
1. Застосувати skill `project-scaffold` (мова Java, назва hello).

**Створює:** `pom.xml`, `src/main/java/ua/lpnu/holovatyi/lab1/Main.java`, `src/main/java/ua/lpnu/holovatyi/lab1/Greeter.java`, `README.md`, `.gitignore`.

**Перевірка результату:** перевірки skill project-scaffold.

**Реакція на помилку:** назвати відсутній файл і зупинитися.

Повторне виконання не шкодить проєкту.
