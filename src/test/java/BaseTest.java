import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import base.StepUser;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.LoginPage;
import pageObjects.MainPage;
import pageObjects.PasswordRecoveryPage;
import pageObjects.RegistrationPage;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected LoginPage loginPage;
    protected MainPage mainPage;
    protected PasswordRecoveryPage passwordRecoveryPage;
    protected RegistrationPage registrationPage;
    protected StepUser stepUser;
    protected String token;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        if ("yandex".equals(browser)) {
            System.setProperty("webdriver.chrome.driver", "src/main/resources/yandexdriver.exe");
            ChromeOptions chromeOptions = new ChromeOptions();
            driver = new ChromeDriver(chromeOptions);
        } else {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.numberOfWindowsToBe(1));
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        StepUser stepUser = new StepUser();
        if (token != null) {
            stepUser.deleteUser(token);
        }
        if (driver != null) {
            driver.quit();
        }
    }
}
