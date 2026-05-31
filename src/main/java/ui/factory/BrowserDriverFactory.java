package ui.factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BrowserDriverFactory {

    public static WebDriver getDriver(String browserName) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        if ("yandex".equalsIgnoreCase(browserName)) {

            try {
                Path tmpProfile = Files.createTempDirectory("yandex_profile_");
                options.addArguments("--user-data-dir=" + tmpProfile.toAbsolutePath());
            } catch (IOException e) {

            }

            options.addArguments("--no-first-run");
            options.addArguments("--no-default-browser-check");

            WebDriverManager.chromedriver().browserVersion("146.0.7680").setup();
            options.setBinary("C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe");
            return new ChromeDriver(options);
        } else {
            WebDriverManager.chromedriver().setup();
            return new ChromeDriver(options);
        }
    }
}
