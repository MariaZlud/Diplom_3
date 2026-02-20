import base.StepUser;
import base.User;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import pageObjects.LoginPage;
import pageObjects.MainPage;
import pageObjects.PasswordRecoveryPage;
import pageObjects.RegistrationPage;

import static base.ApiUrl.*;
import static base.DataTestUser.*;
import static org.junit.Assert.assertTrue;

public class LoginTests extends BaseTest{

    @Before
    public void upUser() {
        StepUser stepUser = new StepUser();
        User user = StepUser.dataUser();
        Response response = stepUser.createUser(user);
        this.token = response.path("accessToken");
    }

    @Test
    @DisplayName("Log in using the 'Log in to account' button")
    @Description("Verifying the user's successful login")
    public void logButtonLogInAccount() {
        driver.get(BASE_URL);
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        mainPage.clickLoginButton();
        loginPage.waitPageLoad();
        loginPage.authorization(RANDOM_EMAIL, PASSWORD);
        assertTrue("Кнопка 'Войти в аккаунт' не появилась", mainPage.placeOrderButtonAppeared());
    }

    @Test
    @DisplayName("Log in via the 'Personal account' button")
    @Description("Verifying the user's successful login")
    public void logButtonPersonalAccount() {
        driver.get(BASE_URL);
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        mainPage.clickPersonalAccount();
        loginPage.waitPageLoad();
        loginPage.authorization(RANDOM_EMAIL, PASSWORD);
        assertTrue("Кнопка 'Войти в аккаунт' не появилась", mainPage.placeOrderButtonAppeared());
    }

    @Test
    @DisplayName("Log in via the 'Log in' button in the registration form")
    @Description("Verifying the user's successful login")
    public void logRegistrationForm() {
        driver.get(REGISTRATION_PAGE_URL);
        registrationPage = new RegistrationPage(driver);
        loginPage = new LoginPage(driver);
        mainPage = new MainPage(driver);
        registrationPage.clickLoginLink();
        loginPage.waitPageLoad();
        loginPage.authorization(RANDOM_EMAIL, PASSWORD);
        assertTrue("Кнопка 'Войти в аккаунт' не появилась", mainPage.placeOrderButtonAppeared());
    }

    @Test
    @DisplayName("Login via the password recovery form")
    @Description("Verifying the user's successful login")
    public void logPasswordRecoveryForm() {
        driver.get(PASSWORD_RECOVERY_URL);
        passwordRecoveryPage = new PasswordRecoveryPage(driver);
        loginPage = new LoginPage(driver);
        mainPage = new MainPage(driver);
        passwordRecoveryPage.clickLoginLink();
        loginPage.waitPageLoad();
        loginPage.authorization(RANDOM_EMAIL, PASSWORD);
        assertTrue("Кнопка 'Войти в аккаунт' не появилась", mainPage.placeOrderButtonAppeared());
    }
}
