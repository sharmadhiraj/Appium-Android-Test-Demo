package scenarios;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import screens.HomeScreen;

public class HomeScreenTest extends BaseTest {

    @Test
    public void progressBarIsDisplayedAtStart() {
        Assert.assertTrue(new HomeScreen(driver).isProgressBarDisplayed(),
                "Progress bar is not displayed at start");
    }

    @Test
    public void currencyListIsShownAfterProgressBarHides() {
        Assert.assertTrue(new HomeScreen(driver).isCurrencyListDisplayedAfterLoading(),
                "Currency list is not displayed after the progress bar hides");
    }

}
