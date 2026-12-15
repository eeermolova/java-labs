# Лабораторная работа № 9. Многопоточность в Java

## Требования
- JDK 25 LTS
- Apache Maven (в проект включён Maven Wrapper `mvnw`)

## Сборка и запуск

### Задание 1. Создание потоков (`Thread` и `Runnable`)
**Для Windows (PowerShell):**
```powershell
./mvnw compile exec:java "-Dexec.mainClass=task1.Main"
```
**Для Linux / macOS / CMD:**
```bash
./mvnw compile exec:java -Dexec.mainClass=task1.Main
```

### Задание 2. Producer–Consumer: склад обуви (`wait` / `notifyAll`)
**Для Windows (PowerShell):**
```powershell
./mvnw compile exec:java "-Dexec.mainClass=task2.Main"
```
**Для Linux / macOS / CMD:**
```bash
./mvnw compile exec:java -Dexec.mainClass=task2.Main
```

### Задание 3. Producer–Consumer с использованием `ExecutorService`
**Для Windows (PowerShell):**
```powershell
./mvnw compile exec:java "-Dexec.mainClass=task3.Main"
```
**Для Linux / macOS / CMD:**
```bash
./mvnw compile exec:java -Dexec.mainClass=task3.Main
```
