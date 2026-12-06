---
mode: agent
description: Збірка й юніт-тест.
---
# /create-build

**Вимоги:** успішно виконана попередня команда сценарію.

**Послідовність дій:**
1. Застосувати skill `build-and-test`.
2. Запустити `build.sh` (Windows: `build.cmd`).

**Створює:** `src/main/java/ua/lpnu/holovatyi/lab1/MathOps.java`, `src/test/java/ua/lpnu/holovatyi/lab1/BasicAdditionTest.java`, `build.sh`, `build.cmd`.

**Перевірка результату:** скрипт збірки – код 0, BasicAddition passed.

**Реакція на помилку:** показати вивід компілятора/тестів і зупинитися.

Повторне виконання не шкодить проєкту.
