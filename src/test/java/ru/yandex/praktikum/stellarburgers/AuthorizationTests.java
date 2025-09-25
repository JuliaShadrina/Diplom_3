package ru.yandex.praktikum.stellarburgers;

import com.github.javafaker.Faker;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.yandex.praktikum.stellarburgers.pageobjects.AccountPage;
import ru.yandex.praktikum.stellarburgers.pageobjects.HomePage;
import ru.yandex.praktikum.stellarburgers.pageobjects.PassPage;
import ru.yandex.praktikum.stellarburgers.pageobjects.RegistratiotPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class AuthorizationTests {

    private WebDriver driver;
    private HomePage homePage;
    private AccountPage accountPage;
    private RegistratiotPage registrationPage;
    private PassPage resetPage;

    private final Faker faker = new Faker();
    private final String baseUrl = "https://stellarburgers.nomoreparties.site/";

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);

        homePage = new HomePage(driver);
        accountPage = new AccountPage(driver);
        registrationPage = new RegistratiotPage(driver);
        resetPage = new PassPage(driver);

        driver.get(baseUrl);
    }

    private String[] createAndRegisterUser() {
        String email = faker.internet().emailAddress();
        String password = faker.internet().password(6, 8);
        String name = faker.name().firstName();

        // Переходим в форму регистрации
        homePage.personalAccountClick();
        accountPage.registerButtonClick();

        // Заполняем форму регистрации
        registrationPage.fillRegForm(email, name, password);

        // Ждем, что личный кабинет появится
        accountPage.isPageDisplayed();

        // Выходим, чтобы тест логина начинался с чистого состояния
        accountPage.logOutButtonClick();

        return new String[]{email, password};
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной странице")
    @Description("При клике происходит редирект в ЛК, в котором можно ввести данные аккаунта")
    public void mainPageLogInTest() {
        String[] creds = createAndRegisterUser();
        String email = creds[0];
        String password = creds[1];

        driver.get(baseUrl);
        homePage.logInButtonClick();
        accountPage.loginFlow(email, password);

        Assert.assertTrue("Личный кабинет не отображается после логина", accountPage.isPageDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    @Description("При клике происходит редирект в ЛК, в котором можно ввести данные аккаунта")
    public void personalAccountLogInTest() {
        String[] creds = createAndRegisterUser();
        String email = creds[0];
        String password = creds[1];

        driver.get(baseUrl);
        homePage.personalAccountClick();
        accountPage.loginFlow(email, password);

        Assert.assertTrue("Личный кабинет не отображается после логина", accountPage.isPageDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("При клике происходит редирект в ЛК, в котором можно ввести данные аккаунта")
    public void registrationFormLogInTest() {
        String[] creds = createAndRegisterUser();
        String email = creds[0];
        String password = creds[1];

        driver.get(baseUrl);
        homePage.personalAccountClick();
        accountPage.registerButtonClick();
        registrationPage.toLogInButtonClick(); // переходим на форму логина
        accountPage.loginFlow(email, password);

        Assert.assertTrue("Личный кабинет не отображается после логина", accountPage.isPageDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("При клике происходит редирект в ЛК, в котором можно ввести данные аккаунта")
    public void resetPasswordLogInTest() {
        String[] creds = createAndRegisterUser();
        String email = creds[0];
        String password = creds[1];

        driver.get(baseUrl);
        homePage.personalAccountClick();
        homePage.logInButtonClick();
        resetPage.loginButtonClick(); // переходим на форму логина с восстановления
        accountPage.loginFlow(email, password);

        Assert.assertTrue("Личный кабинет не отображается после логина", accountPage.isPageDisplayed());
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}