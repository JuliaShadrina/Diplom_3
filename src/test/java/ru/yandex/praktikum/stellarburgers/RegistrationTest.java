package ru.yandex.praktikum.stellarburgers;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.yandex.praktikum.stellarburgers.pageobjects.AccountPage;
import ru.yandex.praktikum.stellarburgers.pageobjects.HomePage;
import ru.yandex.praktikum.stellarburgers.pageobjects.RegistratiotPage;

public class RegistrationTest {

    private WebDriver driver;
    private HomePage homePage;
    private AccountPage accountPage;
    private RegistratiotPage registrationPage;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);

        homePage = new HomePage(driver);
        accountPage = new AccountPage(driver);
        registrationPage = new RegistratiotPage(driver);

        driver.get("https://stellarburgers.nomoreparties.site/");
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
