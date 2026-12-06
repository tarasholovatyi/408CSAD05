---
name: project-scaffold
description: Генерація каркаса Hello World (Java) з README і .gitignore.
---

# Застосування
Коли потрібно отримати мінімальний застосунок, від якого відштовхуються наступні кроки.

# Що потрібно на вході
- мова: Java; назва: `hello`
- README: Головатий Тарас Юрійович, КІ-408, варіант 5

# Що отримуємо
- `pom.xml`
- `src/main/java/ua/lpnu/holovatyi/lab1/Main.java`
- `src/main/java/ua/lpnu/holovatyi/lab1/Greeter.java`
- `README.md`
- `.gitignore`
- `.gitignore` з рядками: `target/`, `*.class`, `*.log`, `.idea/`, `out/`

# Перевірки
1. усі файли з переліку існують
2. `java -jar target/hello.jar` друкує `Hello, World!` (якщо потрібне складання – перевірка в build-and-test)
3. повторне застосування не змінює наявні файли

# Приклад
Запит «зроби Hello World» → файли каркаса, README з командою запуску.

# Що може піти не так
Каркас створено не в корені репозиторію, а у вкладеній папці – шляхи в скриптах ламаються.
