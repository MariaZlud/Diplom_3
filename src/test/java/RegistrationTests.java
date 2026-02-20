import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pageObjects.LoginPage;
import pageObjects.RegistrationPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import static base.ApiUrl.REGISTRATION_PAGE_URL;
import static base.DataTestUser.*;

public class RegistrationTests extends BaseTest{

    @Test
    @DisplayName("Successful user registration")
    @Description("Verification that upon successful registration, the user is redirected to the login page")
    public void successfulRegistration() {
        driver.get(REGISTRATION_PAGE_URL);
        registrationPage = new RegistrationPage(driver);
        loginPage = new LoginPage(driver);
        registrationPage.registration(RANDOM_NAME, RANDOM_EMAIL, PASSWORD);
        loginPage.waitPageLoad();
        loginPage.clickLoginButton();
        boolean actual = loginPage.waitPageLoad();
        assertTrue("Текст 'Вход' не найден", actual);
    }

    @Test
    @DisplayName("Error for incorrect password")
    @Description("Checking that an error message appears when you enter an invalid password")
    public void checkIncorrectPasswordError() {
        driver.get(REGISTRATION_PAGE_URL);
        registrationPage = new RegistrationPage(driver);
        registrationPage.registration(RANDOM_NAME, RANDOM_EMAIL, "pass");
        String actual = registrationPage.getPasswordMessageError();
        assertEquals("Некорректный пароль", actual);
    }
}
