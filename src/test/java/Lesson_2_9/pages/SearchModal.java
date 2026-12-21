package Lesson_2_9.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchModal {

    private final WebDriverWait wait;

    private final By searchInput = By.cssSelector(
            "textarea#mm-web-search-modal-header-input"
    );

    private final By searchResult = By.xpath(
            "//*[@id='SEARCH_MODAL_ID']"
                    + "//span[normalize-space(.)="
                    + "'Безлимит на такси за границей']"
    );

    public SearchModal(WebDriver driver) {
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );
    }

    @Step("Ввести поисковый запрос: {text}")
    public void enterSearchText(String text) {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        searchInput
                )
        );

        input.clear();
        input.sendKeys(text);
    }

    @Step("Получить результат поиска")
    public String getSearchResult() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        searchResult
                )
        ).getText();
    }
}