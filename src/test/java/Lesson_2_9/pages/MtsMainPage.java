package Lesson_2_9.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MtsMainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieButton = By.cssSelector(
            "#ACCEPT_COOKIE_POPUP_MODAL_ID button"
    );

    private final By regionButton = By.xpath(
            "//button[normalize-space(.)='Да, верно']"
    );

    private final By searchButton = By.cssSelector(
            ".header-search__btn"
    );

    public MtsMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );
    }

    @Step("Открыть главную страницу МТС")
    public void open() {
        driver.get("https://moskva.mts.ru/personal");

        clickIfPresent(cookieButton);
        clickIfPresent(regionButton);
    }

    private void clickIfPresent(By locator) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions
                            .elementToBeClickable(locator))
                    .click();
        } catch (TimeoutException ignored) {
            // Всплывающее окно может отсутствовать.
        }
    }

    @Step("Получить блок Самое нужное")
    public ServicesBlock getServicesBlock() {
        return new ServicesBlock(driver);
    }

    @Step("Открыть окно поиска")
    public SearchModal openSearch() {
        wait.until(ExpectedConditions
                .elementToBeClickable(searchButton)).click();

        return new SearchModal(driver);
    }
}