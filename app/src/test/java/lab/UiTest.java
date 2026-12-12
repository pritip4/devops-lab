package lab;

import java.net.URL;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

/** Runs only when GRID_URL is set (stage 5 onwards). */
public class UiTest {
    @Test
    public void homePageShowsTitle() throws Exception {
        String grid = System.getenv("GRID_URL");
        if (grid == null) {
            throw new SkipException("GRID_URL not set");
        }
        var driver = new RemoteWebDriver(new URL(grid), new ChromeOptions());
        try {
            driver.get(System.getenv().getOrDefault("UI_URL", "http://app:8080"));
            Assert.assertEquals(driver.findElement(By.id("title")).getText(), "DevOps Lab");
        } finally {
            driver.quit();
        }
    }
}
