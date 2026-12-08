# Appium Android Test Demo

Java 21 Maven project with TestNG UI tests for an Android app (`apps/test.apk`) through Appium and java-client.

## Commands

- `./mvnw test-compile`: compile (what CI runs)
- `./mvnw test`: run the suite, needs an Appium server on `127.0.0.1:4723` and a device or emulator
- Properties: `-Dappium.url`, `-Dapp.path`, `-Ddevice.name`, `-Dudid`

## Layout

- `src/test/java/base`: driver setup and teardown
- `src/test/java/screens`: screen objects (locators and waits)
- `src/test/java/scenarios`: TestNG tests, listed in `testng.xml`

## Rules

- Locators and waits live in a screen object, tests only assert.
- No hardcoded machine paths.
