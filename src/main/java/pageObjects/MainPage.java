package pageObjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver;

    //Раздел Булки
    private By sectionBun = By.xpath(".//span[text()='Булки']");
    //Раздел Соусы
    private By sectionSauce = By.xpath(".//span[text()='Соусы']");
    //Раздел начинки
    private By sectionFilling = By.xpath(".//span[text()='Начинки']");
    //Кнопка Войти в аккаунт
    private By accountButton = By.xpath(".//button[text()='Войти в аккаунт']");
    //Личный кабинет
    private By personalAccount = By.xpath(".//p[text()='Личный Кабинет']");
    //Активная вкладка конструктора
    private By activeTab = By.xpath(".//div[@class='tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect']");
    //Кнопка Оформить заказ
    private By placeOrderButton = By.xpath(".//button[text()='Оформить заказ']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик по разделу Булки")
    public void clickSectionBun() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(sectionBun));
        driver.findElement(sectionBun).click();
    }
    @Step("Клик по разделу Соусы")
    public void clickSectionSauce() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(sectionSauce));
        driver.findElement(sectionSauce).click();
    }
    @Step("Клик по разделу Начинки")
    public void clickSectionFilling() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(sectionFilling));
        driver.findElement(sectionFilling).click();
    }
    @Step("Клик по кнопке Войти в аккаунт)=")
    public void clickLoginButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(accountButton));
        driver.findElement(accountButton).click();
    }
    @Step("Клик по кнопке Личный кабинет")
    public void clickPersonalAccount() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(personalAccount));
        driver.findElement(personalAccount).click();
    }
    @Step("Возврат названия активной вкладки")
    public boolean getTextActiveTab() {
        return new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(activeTab)).isDisplayed();
    }

    @Step("Проверка что кнопка Оформить заказ появилась")
    public boolean placeOrderButtonAppeared() {
        return new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(placeOrderButton)).isDisplayed();
    }
}
