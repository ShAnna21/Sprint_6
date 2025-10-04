package ru.yandex.practicum.test;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.yandex.practicum.page.MainPage;
import org.junit.jupiter.api.BeforeEach;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FaqAccordionTest {

    private WebDriver driver;
    private final String faqAccordionItemId;
    private final boolean faqAccordionItemPanelHiddenExpected;
    private final String faqAccordionItemTextExpected;

    public FaqAccordionTest(String faqAccordionItemId, boolean faqAccordionItemPanelHiddenExpected, String faqAccordionItemTextExpected) {
        this.faqAccordionItemId = faqAccordionItemId;
        this.faqAccordionItemPanelHiddenExpected = faqAccordionItemPanelHiddenExpected;
        this.faqAccordionItemTextExpected = faqAccordionItemTextExpected;
    }


    public static Object[][] getInputData() {
        return  new Object[][]{
                {"accordion__heading-0", false, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},
                {"accordion__heading-7", false, "Да, обязательно. Всем самокатов! И Москве, и Московской области."},
        };
    }
    @ParameterizedTest
    @MethodSource("getInputData")


    @BeforeEach
    public void startUp() {
        WebDriverManager.chromedriver().setup();
    }

    @Test
    public void checkAccordionExpand() {
        driver = new ChromeDriver();
        driver.get("https://qa-scooter.praktikum-services.ru/");

        MainPage objMainPage = new MainPage(driver, faqAccordionItemId);
        //Проверка Cookie
        objMainPage.clickCookieAcceptButton();
        //проверка выпадающего списка
        objMainPage.clickFaqAccordionItemHeading();
        //проверка видимости
        WebElement element = objMainPage.getFaqAccordionItemPanel();
        boolean actualVisible = element.isDisplayed();
        Assertions.assertEquals(actualVisible, !faqAccordionItemPanelHiddenExpected);
        //проверка текста
        String textActual = objMainPage.getFaqAccordionItemPanelText().getText();
        Assertions.assertEquals(textActual, faqAccordionItemTextExpected);
    }

    @AfterEach
    public void teardown(){
        driver.quit();
    }
}