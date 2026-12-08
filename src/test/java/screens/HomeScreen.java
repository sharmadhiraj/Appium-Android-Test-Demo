package screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomeScreen {

    private static final By PROGRESS_BAR = By.id("progressBar");
    private static final By CURRENCY_LIST = By.id("recyclerViewCurrencies");

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public HomeScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isProgressBarDisplayed() {
        return driver.findElement(PROGRESS_BAR).isDisplayed();
    }

    public boolean isCurrencyListDisplayedAfterLoading() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(PROGRESS_BAR));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(CURRENCY_LIST)).isDisplayed();
    }

}
