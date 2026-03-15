package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class WaitUtils {

    private static WebDriverWait wait;

    public static void init(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public static void waitVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }
}
