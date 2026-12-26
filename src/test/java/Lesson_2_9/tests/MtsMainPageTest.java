package Lesson_2_9.tests;

import Lesson_2_9.pages.MtsMainPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.URI;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MtsMainPageTest {

    private WebDriver driver;
    private MtsMainPage mainPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();

        driver.manage().window().setSize(
                new Dimension(1440, 1000)
        );

        mainPage = new MtsMainPage(driver);
        mainPage.open();
    }

    @Test
    @DisplayName("Проверка заголовка блока Самое нужное")
    void testSectionTitle() {
        assertEquals(
                "Самое нужное",
                mainPage.getSectionTitle()
        );
    }

    @Test
    @DisplayName("Проверка отображения иконок всех услуг")
    void testServiceIcons() {
        List<String> expectedServices = List.of(
                "Личный кабинет",
                "Пополнить баланс",
                "Оплатить или перевести",
                "Настроить роуминг",
                "Перейти на eSIM",
                "Скачать приложение Мой МТС"
        );

        List<String> actualServices = mainPage.getServiceNames();

        assertEquals(
                expectedServices.size(),
                actualServices.size()
        );

        assertTrue(
                actualServices.containsAll(expectedServices)
        );

        for (String service : expectedServices) {
            assertTrue(
                    mainPage.isIconDisplayed(service),
                    "Не отображается иконка: " + service
            );
        }
    }

    @Test
    @DisplayName("Проверка перехода на страницу eSIM")
    void testEsimNavigation() {
        String actualUrl = mainPage.openEsimPage();

        assertEquals(
                "/personal/sim-to-esim-page",
                URI.create(actualUrl).getPath()
        );
    }

    @Test
    @DisplayName("Поиск услуги Безлимит на такси за границей")
    void testSearchService() {
        assertEquals(
                "Безлимит на такси за границей",
                mainPage.searchService("Безлимиты")
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}