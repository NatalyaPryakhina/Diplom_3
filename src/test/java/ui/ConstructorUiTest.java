package ui;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import ui.factory.BrowserDriverFactory;
import ui.page.MainPage;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.TimeUnit;

@RunWith(Parameterized.class)
public class ConstructorUiTest {
    private final String browserName;
    private WebDriver driver;

    public ConstructorUiTest(String browserName) {
        this.browserName = browserName;
    }

    @Parameterized.Parameters(name = "Браузер: {0}")
    public static Collection<Object[]> getBrowsers() {
        return Arrays.asList(new Object[][]{
                {"chrome"},
                {"yandex"}
        });
    }

    @Before
    public void setUp() {
        driver = BrowserDriverFactory.getDriver(browserName);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Переходы к разделам конструктора")
    @Description("Проверка активации вкладок Соусы, Начинки и Булки при клике на них")
    public void testConstructorTabsSwitching() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        mainPage.clickSauceTab();
        Assert.assertTrue("Раздел Соусы должен выделиться как активный", mainPage.isSauceTabActive());

        mainPage.clickFillingTab();
        Assert.assertTrue("Раздел Начинки должен выделиться как активный", mainPage.isFillingTabActive());

        mainPage.clickBunTab();
        Assert.assertTrue("Раздел Булки должен снова стать активным", mainPage.isBunTabActive());
    }
}
