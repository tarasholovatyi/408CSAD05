---
name: build-and-test
description: Складання, тестова функція і тест (Maven, JUnit), тест BasicAddition.
---

# Застосування
Коли каркас є, а збірки й тестів ще немає.

# Що потрібно на вході
Каркас проєкту від `project-scaffold`.

# Що отримуємо
- `pom.xml`: groupId `ua.lpnu.holovatyi`, artifactId `lab1-hello`, Java 21 (`maven.compiler.release = 21`);
  імпорт `org.junit:junit-bom:5.11.0` у `dependencyManagement` і залежність `junit-jupiter` без версії;
  `maven-surefire-plugin` 3.5.0; `maven-jar-plugin` з `Main-Class`; `<finalName>hello</finalName>`.
- `MathOps.sum(int a, int b)`; клас `BasicAdditionTest` з `@DisplayName("BasicAddition")`: сума 2 + 3, сума з нулем
  і перевірка, що `Greeter.greet()` повертає `"Hello, World!"`.
- `build.sh` / `build.cmd`: `mvn -B -ntp clean package` (тести виконуються у фазі test) → `java -jar target/hello.jar`;
  при будь-якій помилці – ненульовий код виходу.
- Скрипт перевірки `./check.sh (Windows: check.cmd)`: нічого не змінює; FAIL, якщо бракує файлів проєкту/агента, рядків `target/`, `*.class` у `.gitignore`, однієї з трьох ОС у `ci.yml` або якщо `ci.yml` містить власні команди складання; друкує PASS/FAIL на кожен пункт.

# Перевірки
1. `build.sh` (Windows: `build.cmd`) завершується з кодом 0
2. є виконуваний файл: target/hello.jar
3. тест `BasicAdditionTest (DisplayName "BasicAddition")` – passed
4. `target/` ігнорується Git

# Приклад
Результат: скрипт збірки, тест, функція додавання; усе проходить локально.

# Що може піти не так
Збірка проходить, але виконуваний файл має іншу назву – виправити конфігурацію, щоб файл називався hello.
