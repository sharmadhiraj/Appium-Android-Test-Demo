# Appium Android Test Demo

Minimal Appium, java-client and TestNG example that UI-tests an Android app. It checks that a progress bar shows at
start and that the currency exchange list appears once it disappears.

![Demo](demo.gif)

## About Appium

[Appium](https://appium.io) is an open source tool that drives a real app on a device or emulator the way a user
would: tap, type, read the screen. Your test code (here Java with TestNG) sends commands to an Appium server, and the
UiAutomator2 driver carries them out on Android. The app is not modified and no test code is added to it.

## Setup

- Java 21
- Node.js 20 or above
- Appium and the UiAutomator2 driver:

```
npm install --global appium
appium driver install uiautomator2
```

- An Android emulator or a connected device

## Run

Start the Appium server:

```
appium server --address 127.0.0.1 --port 4723
```

Run the tests:

```
./mvnw test
```

## Options

| Property | Default | Meaning |
|---|---|---|
| `appium.url` | `http://127.0.0.1:4723` | Appium server URL |
| `app.path` | `apps/test.apk` | APK under test, relative to the project or absolute |
| `device.name` | `Android` | Device name capability |
| `udid` | none | Device serial from `adb devices`, needed when more than one device is attached |

Example: `./mvnw test -Dapp.path=/path/to/app.apk -Dudid=emulator-5554`

## Layout

- `src/test/java/base/BaseTest.java`: starts and quits the driver for each test
- `src/test/java/screens/HomeScreen.java`: locators and waits of the home screen
- `src/test/java/scenarios/HomeScreenTest.java`: the two tests
- `testng.xml`: the suite

## Feedback

Open an issue for questions or suggestions.
