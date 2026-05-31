package ui;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import ui.factory.BrowserDriverFactory;
import ui.page.ForgotPasswordPage;
import ui.page.MainPage;
import ui.page.LoginPage;
import ui.page.RegisterPage;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.TimeUnit;

@RunWith(Parameterized.class)
public class LoginUiTest {
    private final String browserName;
    private WebDriver driver;

    private final String testEmail = "natalya_ui_test@yandex.ru";
    private final String testPassword = "password123";

    public LoginUiTest(String browserName) {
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

        driver.manage().deleteAllCookies();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной")
    public void testLoginFromMainPageButton() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.open();
        mainPage.clickLoginAccountButton();
        loginPage.login(testEmail, testPassword);

        org.junit.Assert.assertTrue("Должна быть активна вкладка конструктора", mainPage.isBunTabActive());
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    public void testLoginFromPersonalAccountButton() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.open();
        mainPage.clickPersonalAccountButton(); // Метод клика по Личному Кабинету
        loginPage.login(testEmail, testPassword);

        org.junit.Assert.assertTrue("Должна быть активна вкладка конструктора", mainPage.isBunTabActive());
    }

    @Test
    @DisplayName("Вход через ссылку 'Войти' на странице регистрации")
    public void testLoginFromRegisterPageLink() {
        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);

        registerPage.open(); // Или переход с главной, если нет прямого URL
        registerPage.clickLoginLink(); // Метод клика по ссылке "Войти"
        loginPage.login(testEmail, testPassword);

        org.junit.Assert.assertTrue("Должна быть активна вкладка конструктора", mainPage.isBunTabActive());
    }

    @Test
    @DisplayName("Вход через ссылку 'Войти' на странице восстановления пароля")
    public void testLoginFromForgotPasswordPageLink() {
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);

        forgotPasswordPage.open(); // Или переход через страницу логина
        forgotPasswordPage.clickLoginLink(); // Метод клика по ссылке "Войти"
        loginPage.login(testEmail, testPassword);

        org.junit.Assert.assertTrue("Должна быть активна вкладка конструктора", mainPage.isBunTabActive());
    }
}
