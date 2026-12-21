package Lesson_2_9.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ServicesBlock {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By sectionTitle = By.xpath(
            "//h2[span[normalize-space(.)='Самое нужное']]"
    );

    private final By servicesSection = By.xpath(
            "//h2[span[normalize-space(.)='Самое нужное']]"
                    + "/ancestor::section[1]"
    );

    private final By serviceCard =
            By.tagName("mm-web-category-card");

    private final By serviceTitle = By.tagName("h4");

    private final By serviceIcon = By.tagName("img");

    private final By esimCard = By.cssSelector(
            "a[href='/personal/sim-to-esim-page']"
    );

    public ServicesBlock(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );
    }

    @Step("Получить заголовок блока услуг")
    public String getTitle() {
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

        return section.findElements(serviceCard);
    }

    private String getCardName(WebElement card) {
        return card.findElement(serviceTitle)
                .getText()
                .replace('\u00A0', ' ')
                .trim();
    }

    @Step("Получить список всех услуг")
    public List<String> getServiceNames() {
        return getCards().stream()
                .map(this::getCardName)
                .collect(Collectors.toList());
    }

    @Step("Проверить отображение иконки услуги: {serviceName}")
    public boolean isIconDisplayed(String serviceName) {
        WebElement card = getCards().stream()
                .filter(element ->
                        getCardName(element).equals(serviceName))
                .findFirst()
                .orElseThrow();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                card
        );

        WebElement image = card.findElement(serviceIcon);

        return wait.until(d -> image.isDisplayed()
                && Boolean.TRUE.equals(js.executeScript(
                "return arguments[0].complete "
                        + "&& arguments[0].naturalWidth > 0;",
                image
        )));
    }

    @Step("Перейти на страницу eSIM")
    public EsimPage openEsimPage() {
        Set<String> oldWindows = driver.getWindowHandles();

        WebElement section = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        servicesSection
                )
        );

        WebElement card = section.findElement(esimCard);

        wait.until(
                ExpectedConditions.elementToBeClickable(card)
        ).click();

        String newWindow = wait.until(d ->
                d.getWindowHandles().stream()
                        .filter(handle -> !oldWindows.contains(handle))
                        .findFirst()
                        .orElse(null)
        );

        driver.switchTo().window(newWindow);

        return new EsimPage(driver);
    }
}