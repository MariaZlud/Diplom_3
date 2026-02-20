import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import pageObjects.MainPage;

import static base.ApiUrl.BASE_URL;
import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest{

    @Before
    public void newData() {
        driver.get(BASE_URL);
        mainPage = new MainPage(driver);
    }

    @Test
    @DisplayName("Go to the sauces section")
    @Description("Checking that the sauces section becomes active when you click on it")
    public void goSaucesSection() {
        mainPage.clickSectionSauce();
        assertTrue("Не переключается на раздел Соусы", mainPage.getTextActiveTab());
    }

    @Test
    @DisplayName("Go to the rolls section")
    @Description("Checking that the rolls section becomes active when you click on it")
    public void goRollsSection() {
        mainPage.clickSectionSauce();
        assertTrue("Не переключается на раздел Соусы", mainPage.getTextActiveTab());
        mainPage.clickSectionBun();
        assertTrue("Не переключается на раздел Булки", mainPage.getTextActiveTab());
    }

    @Test
    @DisplayName("Go to the toppings section")
    @Description("Checking that the toppings section becomes active when you click on it")
    public void goToppingsSection() {
        mainPage.clickSectionFilling();
        assertTrue("Не переключается на раздел Начинки", mainPage.getTextActiveTab());
    }
}
