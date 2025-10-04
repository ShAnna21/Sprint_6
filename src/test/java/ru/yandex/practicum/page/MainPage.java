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
    //Локатор для faqAccordion*
    private final By cookieAcceptButton = By.xpath (".//button[@class='App_CookieButton__3cvqF']");
    private By faqAccordionItemHeading;
    private By faqAccordionItemPanel;
    private By faqAccordionItemPanelText;
    //Локаторы для кнопок Заказать
    private final By moveToOrderUpperButton = By.xpath(".//div[@class='Header_Nav__AGCXC']/button[text()='Заказать']");
    private final By moveToOrderDownButton = By.xpath(".//div[@class='Home_FinishButton__1_cWm']/button[text()='Заказать']");
    //Конструктор класса
    public MainPage(WebDriver driver, String accordionItemId) {
        this.driver = driver;
        this.faqAccordionItemHeading = By.xpath(".//div[@id='" + accordionItemId + "']");
        this.faqAccordionItemPanel = By.xpath(".//div[@aria-labelledby='"+ accordionItemId +"']");
        this.faqAccordionItemPanelText = By.xpath(".//div[@aria-labelledby='"+ accordionItemId +"']/p");
    }
    public  MainPage(WebDriver driver){
        this.driver = driver;
    }

    //Метод кликает по cookie
    public void clickCookieAcceptButton(){
        driver.findElement(cookieAcceptButton).click();
    }

    //Метод кликает по полям блока "Вопросы о важном"
    public  void  clickFaqAccordionItemHeading(){
        WebElement element = driver.findElement(faqAccordionItemHeading);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.elementToBeClickable(faqAccordionItemHeading));
        new Actions(driver).moveToElement(element).click().perform();
    }

    //Метод ищет элемент вопроса
    public WebElement getFaqAccordionItemPanel() {
        return driver.findElement(faqAccordionItemPanel);
    }

    //метод ищет ответ на вопрос
    public WebElement getFaqAccordionItemPanelText() {
        return driver.findElement(faqAccordionItemPanelText);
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

