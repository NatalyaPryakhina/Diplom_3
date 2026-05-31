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
import ui.page.LoginPage;
import ui.page.RegisterPage;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.TimeUnit;

@RunWith(Parameterized.class)
public class RegisterUiTest {
    private final String browserName;
    private WebDriver driver;

    public RegisterUiTest(String browserName) {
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
    @DisplayName("Успешная регистрация пользователя")
    @Description("Проверка успешного создания аккаунта с паролем из 6 и более символов")
    public void testSuccessfulRegister() {
        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        registerPage.open();
        String uniqueEmail = "ui_user_" + System.currentTimeMillis() + "@yandex.ru";
        registerPage.register("Natalya", uniqueEmail, "validPassword123");

        Assert.assertTrue("После успешной регистрации должна отображаться кнопка Войти",
                loginPage.isLoginButtonVisible());
    }

    @Test
    @DisplayName("Ошибка регистрации при некорректном пароле")
    @Description("Проверка валидации поля Пароль при вводе строки короче 6 символов")
    public void testRegisterWithShortPasswordError() {
        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.open();
        String uniqueEmail = "ui_user_err_" + System.currentTimeMillis() + "@yandex.ru";
        registerPage.register("Natalya", uniqueEmail, "12345");

        Assert.assertTrue("Должна отображаться ошибка некорректного пароля",
                registerPage.isPasswordErrorDisplayed());
    }
}

