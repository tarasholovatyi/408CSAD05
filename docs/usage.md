# Використання

## Агент
- Copilot Chat → агент `build-engineer` → `/init` – повний сценарій;
- `/check` – лише перевірка (нічого не змінює).

## Локальна перевірка
```
mvn -B -ntp checkstyle:check
./build.sh   (Windows: build.cmd)
./check.sh (Windows: check.cmd)
git status --ignored --short
```

У GitHub Actions workflow `../.github/workflows/ci.yml` спрацьовує на push і pull request до `develop` або `master`.
Він кешує залежності Maven, запускає Checkstyle перед тестами й перевіряє збірку на Ubuntu, Windows та macOS.

## Запуск програми
target/hello.jar

[Після виконання /init замінити цей розділ точними командами й виводом, які були використані.]
