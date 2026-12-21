package Lesson_2_9.tests;

import Lesson_2_9.pages.MtsMainPage;
import Lesson_2_9.pages.ServicesBlock;
import Lesson_2_9.pages.EsimPage;
import Lesson_2_9.pages.SearchModal;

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
    private ServicesBlock servicesBlock;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();

        driver.manage().window().setSize(
                new Dimension(1440, 1000)
        );

        mainPage = new MtsMainPage(driver);
        mainPage.open();

        servicesBlock = mainPage.getServicesBlock();
    }

    @Test
    @DisplayName("Проверка заголовка блока Самое нужное")
    void testSectionTitle() {
        assertEquals(
                "Самое нужное",
                servicesBlock.getTitle()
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

        List<String> actualServices =
                servicesBlock.getServiceNames();

        assertEquals(
                expectedServices.size(),
                actualServices.size()
        );

        assertTrue(
                actualServices.containsAll(expectedServices)
        );

        for (String service : expectedServices) {
            assertTrue(
                    servicesBlock.isIconDisplayed(service),
                    "Не отображается иконка: " + service
            );
        }
    }

    @Test
    @DisplayName("Проверка перехода на страницу eSIM")
    void testEsimNavigation() {
        EsimPage esimPage = servicesBlock.openEsimPage();

        assertTrue(esimPage.isPageOpened());

        assertEquals(
                "/personal/sim-to-esim-page",
                URI.create(esimPage.getCurrentUrl()).getPath()
        );
    }

    @Test
    @DisplayName("Поиск услуги Безлимит на такси за границей")
    void testSearchService() {
        SearchModal searchModal = mainPage.openSearch();

        searchModal.enterSearchText("Безлимиты");

        assertEquals(
                "Безлимит на такси за границей",
                searchModal.getSearchResult()
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}