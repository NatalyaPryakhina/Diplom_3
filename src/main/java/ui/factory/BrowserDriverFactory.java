package ui.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;

public class BrowserDriverFactory {
    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            String browser = System.getProperty("browser", "chrome").toLowerCase();

            switch (browser) {
                case "chrome":
                    driver = new ChromeDriver();
                    break;

                case "yandex":
                    ChromeOptions options = new ChromeOptions();


                    options.setBinary("C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe");


                    String userHome = System.getProperty("user.home");
                    String driverPath146 = userHome + "\\.cache\\selenium\\chromedriver\\win64\\146.0.7680.894\\chromedriver.exe";

                    File driverFile = new File(driverPath146);
                    if (!driverFile.exists()) {
                        File dir = new File(userHome + "\\.cache\\selenium\\chromedriver\\win64\\");
                        if (dir.exists() && dir.isDirectory()) {
                            File[] files = dir.listFiles((dir1, name) -> name.startsWith("146."));
                            if (files != null && files.length > 0) {
                                driverPath146 = files[0].getAbsolutePath() + "\\chromedriver.exe";
                            }
                        }
                    }

                    System.setProperty("webdriver.chrome.driver", driverPath146);


                    options.addArguments("--remote-allow-origins=*");
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");
                    options.addArguments("--disable-extensions");


                    options.addArguments("--start-maximized");
                    options.setPageLoadStrategy(org.openqa.selenium.PageLoadStrategy.NORMAL);

                    driver = new ChromeDriver(options);
                    break;

                default:
                    throw new IllegalArgumentException("Неподдерживаемый браузер: " + browser);
            }
        }
        return driver;
    }

    public static void closeDriver() {
        if (driver != null) {
            try {
                driver.quit();

                Thread.sleep(1000);
            } catch (Exception e) {

            } finally {
                driver = null;
                System.clearProperty("webdriver.chrome.driver");
            }
        }
    }

    public static Collection<Object[]> getBrowsersList() {
        return Arrays.asList(new Object[][] {
                { "chrome" },
                { "yandex" }
        });
    }
}
