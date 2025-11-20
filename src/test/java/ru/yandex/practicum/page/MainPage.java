package ru.yandex.practicum.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {

    private final WebDriver driver;
    //Локатор для Куки
    private final By cookieAcceptButton = By.xpath (".//button[@class='App_CookieButton__3cvqF']");
    //Локаторы для кнопок Заказать
    private final By moveToOrderUpperButton = By.xpath(".//div[@class='Header_Nav__AGCXC']/button[text()='Заказать']");
    private final By moveToOrderDownButton = By.xpath(".//div[@class='Home_FinishButton__1_cWm']/button[text()='Заказать']");

    //Конструктор класса
    public MainPage(WebDriver driver) {
        this.driver = driver;

    }
    //Открытие страницы
    public void open() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    //Метод кликает по cookie
    public void clickCookieAcceptButton(){
        driver.findElement(cookieAcceptButton).click();
    }

    //Методы для получения строки вопроса о важном
    public By getFaqAccordionItemHeading(int index) {
        return By.id("accordion__heading-" + index);
    }

    public By getFaqAccordionItemPanelText(int index) {
        return By.xpath(".//div[@aria-labelledby='accordion__heading-" + index + "']/p");
    }

    //Метод кликает по полям блока "Вопросы о важном"
    public  void  clickFaqAccordionItemHeading(int index){
        By faqAccordionItemHeading = getFaqAccordionItemHeading(index);
        WebElement element = driver.findElement(faqAccordionItemHeading);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.elementToBeClickable(faqAccordionItemHeading));
        new Actions(driver).moveToElement(element).click().perform();
    }

    //метод ищет ответ на вопрос
    public WebElement getFaqAccordionItemPanelTextElement(int index) {
        By faqAccordionItemPanelTextElement = getFaqAccordionItemPanelText(index);
        new WebDriverWait(driver, Duration.ofSeconds(1))
                .until(ExpectedConditions.visibilityOfElementLocated(faqAccordionItemPanelTextElement));
        return driver.findElement(getFaqAccordionItemPanelText(index));
    }

    //Метод кликает по кнопке "Заказать" вверху страницы
    public void clickOrderUpperButton() {
        new WebDriverWait(driver, Duration.ofSeconds(1))
                .until(ExpectedConditions.visibilityOfElementLocated(moveToOrderUpperButton));
        driver.findElement(moveToOrderUpperButton).click();
    }

    //метод кликает по кнопке Заказать внизу страницы
    public void clickOrderDownButton() {
        WebElement element = driver.findElement(moveToOrderDownButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.elementToBeClickable(moveToOrderDownButton));
        driver.findElement(moveToOrderDownButton).click();
    }

}

