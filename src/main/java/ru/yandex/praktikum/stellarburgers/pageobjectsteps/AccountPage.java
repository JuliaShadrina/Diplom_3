package ru.yandex.praktikum.stellarburgers.pageobjectsteps;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountPage {
    private final WebDriver driver;

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    protected static final By PA_EMAIL = By.xpath(".//input[@name='name']");
    private static final By PA_PASSWORD = By.xpath(".//input[@name='Пароль']");
    private static final By LOGIN_BUTTON = By.xpath(".//button[text()='Войти']");
    private static final By REGISTER_BUTTON = By.xpath(".//a[text()='Зарегистрироваться']");
    private static final By RESET_PASSWORD_BUTTON = By.xpath(".//a[text()='Восстановить пароль']");
    private static final By LOG_OUT_BUTTON = By.xpath(".//button[text()='Выход']");

    @Step("Переход на страницу регистрации")
    public void registerButtonClick() {
        new WebDriverWait(driver,Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(REGISTER_BUTTON));
        driver.findElement(REGISTER_BUTTON).click();
    }

    @Step("Вводим почту в поле Email")
    public void inputEmail(String email) {
        driver.findElement(PA_EMAIL).click();
        new WebDriverWait(driver,Duration.ofSeconds(2))
                .until(ExpectedConditions.visibilityOfElementLocated(PA_EMAIL));
        driver.findElement(PA_EMAIL).sendKeys(email);
    }

    @Step("Вводим пароль в поле Пароль")
    public void inputPassword(String password) {
        driver.findElement(PA_PASSWORD).click();
        new WebDriverWait(driver,Duration.ofSeconds(2))
                .until(ExpectedConditions.visibilityOfElementLocated(PA_PASSWORD));
        driver.findElement(PA_PASSWORD).sendKeys(password);
    }

    @Step("Кликаем на кнопку Войти")
    public void logInButtonClick() {
        driver.findElement(LOGIN_BUTTON).click();
    }

    public void loginFlow(String email, String password) {
        inputEmail(email);
        inputPassword(password);
        logInButtonClick();
    }

    @Step("Кликаем на кнопку Восстановление пароля")
    public void resetPasswordButtonClick() {
        driver.findElement(RESET_PASSWORD_BUTTON).click();
    }

    @Step("Кликаем на кнопку Выйти")
    public void logOutButtonClick() {
        new WebDriverWait(driver,Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(LOG_OUT_BUTTON));
        driver.findElement(LOG_OUT_BUTTON).click();
    }

    @Step("Ожидание появления Личного кабинета")
    public boolean isPageDisplayed() {
        WebElement emailField = new WebDriverWait(driver,Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(PA_EMAIL));
        return emailField.isDisplayed();
    }

}
