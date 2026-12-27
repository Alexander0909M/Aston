package Lesson_2_9.pages;

import io.qameta.allure.Step;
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

    @Step("Получить адрес страницы eSIM")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Проверить открытие страницы eSIM")
    public boolean isPageOpened() {
        return wait.until(
                ExpectedConditions.urlContains(
                        "/personal/sim-to-esim-page"
                )
        );
    }
}