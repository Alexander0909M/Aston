package Lesson_2_9.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class MtsMainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieButton = By.cssSelector(
            "#ACCEPT_COOKIE_POPUP_MODAL_ID button"
    );

    private final By regionButton = By.xpath(
            "//button[normalize-space(.)='Да, верно']"
    );

    private final By sectionTitle = By.xpath(
            "//h2[span[normalize-space(.)='Самое нужное']]"
    );

    private final By servicesSection = By.xpath(
            "//h2[span[normalize-space(.)='Самое нужное']]"
                    + "/ancestor::section[1]"
    );

    private final By searchButton = By.cssSelector(
            ".header-search__btn"
    );

    private final By searchInput = By.cssSelector(
            "textarea#mm-web-search-modal-header-input"
    );

    private final By searchResult = By.xpath(
            "//*[@id='SEARCH_MODAL_ID']"
                    + "//span[normalize-space(.)="
                    + "'Безлимит на такси за границей']"
    );

    public MtsMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );
    }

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

    public String getSectionTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        sectionTitle
                )
        ).getText();
    }

    private List<WebElement> getCards() {
        WebElement section = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        servicesSection
                )
        );

        return section.findElements(
                By.tagName("mm-web-category-card")
        );
    }

    public List<String> getServiceNames() {
        return getCards().stream()
                .map(card -> card.findElement(By.tagName("h4"))
                        .getText().replace('\u00A0', ' ').trim())
                .collect(Collectors.toList());
    }

    public boolean isIconDisplayed(String serviceName) {
        WebElement card = getCards().stream()
                .filter(element -> element
                        .findElement(By.tagName("h4"))
                        .getText()
                        .replace('\u00A0', ' ')
                        .trim()
                        .equals(serviceName))
                .findFirst()
                .orElseThrow();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                card
        );

        WebElement image = card.findElement(By.tagName("img"));

        return wait.until(d -> image.isDisplayed()
                && Boolean.TRUE.equals(js.executeScript(
                "return arguments[0].complete "
                        + "&& arguments[0].naturalWidth > 0;",
                image
        )));
    }

    public String openEsimPage() {
        Set<String> oldWindows = driver.getWindowHandles();

        WebElement section = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        servicesSection
                )
        );

        WebElement esimCard = section.findElement(
                By.cssSelector(
                        "a[href='/personal/sim-to-esim-page']"
                )
        );

        wait.until(ExpectedConditions
                .elementToBeClickable(esimCard)).click();

        String newWindow = wait.until(d ->
                d.getWindowHandles().stream()
                        .filter(handle -> !oldWindows.contains(handle))
                        .findFirst()
                        .orElse(null)
        );

        driver.switchTo().window(newWindow);

        wait.until(ExpectedConditions.urlContains(
                "/personal/sim-to-esim-page"
        ));

        return driver.getCurrentUrl();
    }

    public String searchService(String text) {
        wait.until(ExpectedConditions
                .elementToBeClickable(searchButton)).click();

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        searchInput
                )
        );

        input.sendKeys(text);

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        searchResult
                )
        ).getText();
    }
}