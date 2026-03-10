## Alchemy Appium Tests

Автотесты для мобильного приложения `Алхимия: Головоломка` (`com.ilyin.alchemy`) на стеке Appium + Selenide + Java 21 + Maven.

### Структура проекта

- `pom.xml` — зависимости (Selenide, Appium Java client, JUnit 5).
- `src/test/java/com/example/config/AppiumSelenideConfig.java` — инициализация Appium-драйвера и интеграция с Selenide.
- `src/test/java/com/example/tests/AlchemyHintsTest.java` — тест, проверяющий увеличение количества подсказок до 4 после просмотра рекламы.

### Предварительная настройка

1. Установлен и доступен `adb` (Android SDK Platform-Tools).
2. Запущен Appium-сервер:

```bash
appium
# или
npx appium
```

3. Подключён Android-девайс с включённым USB-debug:

```bash
adb devices
```

4. В файле `AppiumSelenideConfig` замените:

- `setUdid("YOUR_DEVICE_UDID")` — на реальный `udid` из `adb devices`.
- при необходимости `setPlatformVersion("15")` — на версию Android девайса.
- при необходимости `setAppActivity("com.ilyin.alchemy.MainActivity")` — на актуальное launcher-activity приложения.

### Запуск тестов

Из корня проекта:

```bash
mvn -Dtest=AlchemyHintsTest test
```
