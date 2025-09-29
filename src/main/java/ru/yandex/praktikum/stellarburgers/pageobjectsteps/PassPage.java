package ru.yandex.praktikum.stellarburgers.pageobjectsteps;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PassPage {
    private final WebDriver driver;

    public PassPage(WebDriver driver) {
        this.driver = driver;
    }

    // Поле Email
    public static final By EMAIL = By.cssSelector(".input.input_type_text.input_size_default.pr-6.pl-6");

    // Кнопка "Сбросить пароль"
    public static final By TO_RESET_BUTTON = By.cssSelector(
            ".button_button__33qZ0.button_button_type_primary__1O7Bx.button_button_size_medium__3zxIa"
    );

    // Кнопка "Войти"
    public static final By TO_LOG_IN = By.className("Auth_link__1fOlj");

    @Step("Кликаем на кнопку Войти")
    public void loginButtonClick() {
        driver.findElement(TO_LOG_IN).click();
    }

    @Step("Кликаем на кнопку Сбросить пароль")
    public void resetPasswordButtonClick() {
        driver.findElement(TO_RESET_BUTTON).click();
    }

    @Step("Вводим email")
    public void enterEmail(String email) {
        driver.findElement(EMAIL).sendKeys(email);
    }
}
