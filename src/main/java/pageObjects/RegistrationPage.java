package pageObjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {
    WebDriver driver;

    //Поле Имя
    private final By fieldName = By.xpath(".//label[text()='Имя']/following-sibling::input");
    //Поле Email
    private By fieldEmail = By.xpath(".//label[text()='Email']/following-sibling::input");
    //Поле Пароль
    private By fieldPassword = By.xpath(".//label[text()='Пароль']/following-sibling::input");
    //Сообщение о некорректном пароле
    private By passwordMessageError = By.xpath(".//p[text()='Некорректный пароль']");
    //Кнопка Зарегистрироваться
    private By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    //Ссылка Войти
    private By loginLink = By.xpath(".//a[text()='Войти']");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Заполнить поле Имя")
    public void fillInFieldName(String name) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(fieldName));
        driver.findElement(fieldName).sendKeys(name);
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
    @Step("Получить сообщение о некорректном пароле")
    public String getPasswordMessageError() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(passwordMessageError));
        return driver.findElement(passwordMessageError).getText();
    }
    @Step("Клик по кнопку Зарегистрироваться")
    public void clickRegisterButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(registerButton));
        driver.findElement(registerButton).click();
    }
    @Step("Клик по ссылку Войти")
    public void clickLoginLink() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
            .until(ExpectedConditions.elementToBeClickable(loginLink));
        driver.findElement(loginLink).click();
    }

    @Step("Метод для регистрации")
    public void registration(String name, String email,String password) {
        fillInFieldName(name);
        fillInFieldEmail(email);
        fillInFieldPassword(password);
        clickRegisterButton();
    }
}
