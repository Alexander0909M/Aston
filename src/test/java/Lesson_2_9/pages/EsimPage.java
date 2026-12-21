package Lesson_2_9.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EsimPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public EsimPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isPageOpened() {
        return wait.until(
                ExpectedConditions.urlContains(
                        "/personal/sim-to-esim-page"
                )
        );

    }
}