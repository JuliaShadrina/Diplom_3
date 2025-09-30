package ru.yandex.praktikum.stellarburgers;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.stellarburgers.pageobjectsteps.*;
import ru.yandex.praktikum.stellarburgers.utils.WebDriverFactory;
import ru.yandex.praktikum.stellarburgers.base.BaseURL;

import java.time.Duration;

import static org.hamcrest.Matchers.equalTo;

public class RegistrationTest {

    private WebDriver driver;
    private HomePage homePage;
    private AccountPage accountPage;
    private RegistratiotPage registrationPage;

    private final BaseURL baseURL = new BaseURL();

    @Before
    public void setUp() {
        // запускаем браузер через фабрику (можно выбрать chrome / yandex)
        driver = WebDriverFactory.getDriver("chrome");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // инициализация Page Object’ов
        homePage = new HomePage(driver);
        accountPage = new AccountPage(driver);
        registrationPage = new RegistratiotPage(driver);

        driver.get(baseURL.getUrl());
    }

    @Test
    @DisplayName("Переход в форму регистрации и успешная регистрация")
    @Description("Проверяем, что можно перейти в форму регистрации и зарегистрироваться")
    public void registrationFlowTest() {
        // 1. Переходим в Личный кабинет
        homePage.personalAccountClick();

        // 2. Переходим на страницу регистрации из формы логина
        accountPage.registerButtonClick(); // метод есть в твоём AccountPage

        // 3. Заполняем форму регистрации и кликаем "Зарегистрироваться"
        registrationPage.fillRegForm(
                registrationPage.generateEmail(),
                registrationPage.generateName(),
                registrationPage.generatePassword(6, 8)
        );

        // 4. Проверяем, что открывается Личный кабинет
        Assert.assertTrue("Личный кабинет не отображается после регистрации",
                registrationPage.isPersonalAccountAppear());
    }

    @Test
    @DisplayName("Ошибка при вводе некорректного пароля")
    @Description("Вводим в поле Пароль значение длиной менее 6 символов, проверяем появление ошибки")
    public void registrationWithIncorrectPasswordTest() {
        homePage.personalAccountClick();
        accountPage.registerButtonClick();

        registrationPage.wrongRegistration(); // генерирует короткий пароль
        Assert.assertTrue("Сообщение об ошибке пароля не отображается",
                registrationPage.isErrorMessageDisplayed());
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
