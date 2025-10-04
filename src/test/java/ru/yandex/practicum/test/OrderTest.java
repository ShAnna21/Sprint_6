package ru.yandex.practicum.test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.practicum.page.MainPage;
import ru.yandex.practicum.page.OrderPage;
import java.time.Duration;
import java.util.stream.Stream;


public class OrderTest {

    private WebDriver driver;

    public static Stream<Arguments> getInputData() {
        return Stream.of(
                Arguments.of(1, "Иван", "Смирнов", "Полевая, 1", "Чистые пруды", "+79171234567", "15.09.2025", "двое суток", "чёрный жемчуг", "быстрее"),
                Arguments.of(2, "Masha", "Snow", "Moskow, Sadovaya str, 12", "Сокольники", "+123456789012", "01.01.2020", "сутки", "серая безысходность", "комментарий")
        );
    }

    @BeforeEach
    public void startUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @ParameterizedTest
    @MethodSource("getInputData")
    public void checkPlacingOrder(int orderButtonPlace, String userName, String userSurname, String address, String subwayStation, String userPhone, String rentalStartDate, String rentalPeriod, String scooterColor, String comment) {
        driver.get("https://qa-scooter.praktikum-services.ru/");

        MainPage objMainPage = new MainPage(driver);
        OrderPage objOrderPage = new OrderPage(driver);

        switch (orderButtonPlace) {
            case 1:
                objMainPage.clickOrderUpperButton();
                break;
            case 2:
                objMainPage.clickOrderDownButton();
                break;
        }
        objMainPage.clickCookieAcceptButton();

        new WebDriverWait(driver, Duration.ofSeconds(1))
                .until(ExpectedConditions.visibilityOfElementLocated(objOrderPage.getOrderAboutUserLabel()));
        objOrderPage.addUserInfoInOrder(userName, userSurname, address, subwayStation, userPhone);

        new WebDriverWait(driver, Duration.ofSeconds(1))
                .until(ExpectedConditions.visibilityOfElementLocated(objOrderPage.getOrderAboutRentingLabel()));
        objOrderPage.addRentingInfoInOrder(rentalStartDate, rentalPeriod, scooterColor, comment);

        new WebDriverWait(driver, Duration.ofSeconds(1))
                .until(ExpectedConditions.visibilityOfElementLocated(objOrderPage.getOrderConfirmationLabel()));
        objOrderPage.clickOrderConfirmationButton();

        new WebDriverWait(driver, Duration.ofSeconds(1))
                .until(ExpectedConditions.visibilityOfElementLocated(objOrderPage.getOrderConfirmedLabel()));
    }

    @AfterEach
    public void teardown() {
        driver.quit();

    }
}