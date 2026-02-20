package pageObjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;

    //Надпись Вход
    private By textInput = By.xpath(".//h2[text()='Вход']");
    //Поле Email
    private By fieldEmail = By.xpath(".//label[text()='Email']/following-sibling::input");
    //Поле Пароль
    private By fieldPassword = By.xpath(".//label[text()='Пароль']/following-sibling::input");
    //Кнопка Войти
    private By loginButton = By.xpath(".//button[text()='Войти']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    @Step("Проверить, что элемент загрузился")
    public boolean waitPageLoad() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(textInput)).isDisplayed();
    }

    @Step("Заполнить поле Email")
    public void fillInFieldEmail(String email) {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(fieldEmail));
        driver.findElement(fieldEmail).sendKeys(email);
    }
    @Step("Заполнить поле Пароль")
    public void fillInFieldPassword(String password) {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(fieldPassword));
        driver.findElement(fieldPassword).sendKeys(password);
    }
    @Step("Клик по кнопке Войти")
    public void clickLoginButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(loginButton));
        driver.findElement(loginButton).click();
    }

    @Step("Метод для авторизации")
    public void authorization(String email, String password) {
        fillInFieldEmail(email);
        fillInFieldPassword(password);
        clickLoginButton();
    }

}
