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
    public void goSaucesSection() {
        mainPage.clickSectionSauce();
        assertTrue("Не переключается на раздел Соусы", mainPage.getTextActiveTab());
    }

    @Test
    @DisplayName("Go to the rolls section")
    public void goRollsSection() {
        mainPage.clickSectionSauce();
        assertTrue("Не переключается на раздел Соусы", mainPage.getTextActiveTab());
        mainPage.clickSectionBun();
        assertTrue("Не переключается на раздел Булки", mainPage.getTextActiveTab());
    }

    @Test
    @DisplayName("Go to the toppings section")
    public void goToppingsSection() {
        mainPage.clickSectionFilling();
        assertTrue("Не переключается на раздел Начинки", mainPage.getTextActiveTab());
    }
}
