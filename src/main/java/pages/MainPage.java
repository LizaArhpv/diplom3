package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final int WAIT_TIMEOUT_SECONDS = 10;

    // Конструктор
    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT_SECONDS));
    }

    // Локаторы
    private final By loginButton = By.xpath("//button[normalize-space()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//p[normalize-space()='Личный Кабинет']");

    // Табы (для кликов — ищем просто по тексту, без привязки к классу текущего)
    private final By bunsTab = By.xpath("//span[normalize-space()='Булки']");
    private final By saucesTab = By.xpath("//span[normalize-space()='Соусы']");
    private final By fillingsTab = By.xpath("//span[normalize-space()='Начинки']");

    // Табы активные (ищем родителя с классом current + текст внутри)
    private final By bunsTabActive = By.xpath(
            "//div[contains(@class, 'tab_tab_type_current')]//span[normalize-space()='Булки']"
    );
    private final By saucesTabActive = By.xpath(
            "//div[contains(@class, 'tab_tab_type_current')]//span[normalize-space()='Соусы']"
    );
    private final By fillingsTabActive = By.xpath(
            "//div[contains(@class, 'tab_tab_type_current')]//span[normalize-space()='Начинки']"
    );

    @Step("Нажать кнопку Войти в аккаунт")
    public void clickLoginButton() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        element.click();
    }

    @Step("Перейти в Личный кабинет")
    public void clickPersonalAccount() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton));
        element.click();
    }

    @Step("Перейти в раздел Булки")
    public void clickBuns() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(bunsTab));
        element.click();
    }

    @Step("Перейти в раздел Соусы")
    public void clickSauces() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(saucesTab));
        element.click();
    }

    @Step("Перейти в раздел Начинки")
    public void clickFillings() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(fillingsTab));
        element.click();
    }

    @Step("Проверить, что выбран раздел Булки")
    public boolean isBunsTabActive() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(bunsTabActive));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Проверить, что выбран раздел Соусы")
    public boolean isSaucesTabActive() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(saucesTabActive));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Проверить, что выбран раздел Начинки")
    public boolean isFillingsTabActive() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(fillingsTabActive));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}


