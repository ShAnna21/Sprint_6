package ru.yandex.practicum.test;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.yandex.practicum.page.MainPage;
import org.junit.jupiter.api.BeforeEach;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.stream.Stream;

public class FaqAccordionTest {

    private WebDriver driver;

    @BeforeEach
    public void startUp() {
        WebDriverManager.chromedriver().setup();
    }

    public static Stream<Arguments> getInputData() {
        return Stream.of(
                Arguments.of(0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."),
                Arguments.of(1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."),
                Arguments.of (2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."),
                Arguments.of (3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."),
                Arguments.of (4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."),
                Arguments.of (5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."),
                Arguments.of (6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."),
                Arguments.of (7, "Да, обязательно. Всем самокатов! И Москве, и Московской области.")
                );
    }
//int faqAccordionItemId, String faqAccordionItemTextExpected
    @ParameterizedTest
    @MethodSource("getInputData")
    public void checkAccordionExpand(int index, String faqAccordionItemTextExpected) {
        driver = new ChromeDriver();

        MainPage objMainPage = new MainPage(driver);
        //открытие страницы
        objMainPage.open();
        //Проверка Cookie
        objMainPage.clickCookieAcceptButton();
        //проверка выпадающего списка
        objMainPage.clickFaqAccordionItemHeading(index);
        //проверка текста
        String textActual = objMainPage.getFaqAccordionItemPanelTextElement(index).getText();
        Assertions.assertEquals(textActual, faqAccordionItemTextExpected);
    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}