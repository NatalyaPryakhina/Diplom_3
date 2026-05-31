package ui.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ui.factory.Config;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By loginAccountButton = By.xpath(".//button[text()='Войти в аккаунт']");

    private final By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath(".//*[contains(text(),'Конструктор')]");

    private final By bunTab = By.xpath(".//span[text()='Булки']/parent::div");
    private final By sauceTab = By.xpath(".//span[text()='Соусы']/parent::div");
    private final By fillingTab = By.xpath(".//span[text()='Начинки']/parent::div");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 10);
    }

    public void open() {
        driver.get(Config.BASE_URL + "/");
    }

    public void clickLoginAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginAccountButton)).click();
    }

    public void clickPersonalAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
    }

    public void clickBunTab() {
        wait.until(ExpectedConditions.elementToBeClickable(bunTab)).click();
    }

    public void clickSauceTab() {
        wait.until(ExpectedConditions.elementToBeClickable(sauceTab)).click();
    }

    public void clickFillingTab() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingTab)).click();
    }

    public void clickConstructorButton() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    public boolean isBunTabActive() {
        return wait.until(ExpectedConditions.attributeContains(bunTab, "class", "tab_tab_type_current"));
    }

    public boolean isSauceTabActive() {
        return wait.until(ExpectedConditions.attributeContains(sauceTab, "class", "tab_tab_type_current"));
    }

    public boolean isFillingTabActive() {
        return wait.until(ExpectedConditions.attributeContains(fillingTab, "class", "tab_tab_type_current"));
    }
}
