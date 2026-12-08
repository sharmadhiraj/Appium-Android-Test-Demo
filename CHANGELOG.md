# Changelog

## 2.0.0 (2026-12-08)

Runs on any machine with `./mvnw test`, on current Appium 3 and java-client 11.

- Add a Maven wrapper, Java 21, a `testng.xml` suite and a CI compile check
- Add a `HomeScreen` screen object for the page locators
- Add `appium.url`, `app.path` and `device.name` system properties
- Fix the hardcoded app path, the app is now found relative to the project
- Fix the driver never being closed, each test now starts and quits its own session
- Replace log4j 1.x with slf4j-simple and the desired capabilities with `UiAutomator2Options`
- Raise java-client to 11.1.0, Selenium to 4.54.0 and TestNG to 7.12.0
- Add MIT LICENSE, `llms.txt` and `CLAUDE.md`

### Migrating from 1.x

- Java 21 is required to build the tests.
- Start Appium 3 without the old `/wd/hub` base path: the URL is now `http://127.0.0.1:4723`. Pass
  `-Dappium.url=...` if your server uses a base path.

## 1.0 (2024-02)

- Add the first Appium UI tests: the progress bar at start, then the currency list
- Upgrade dependencies, add the test APK and the demo gif

## 0.x (2019)

- Add the test APK, the setup and a simple test method
