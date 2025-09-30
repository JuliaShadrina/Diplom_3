package ru.yandex.praktikum.stellarburgers;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.*;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.stellarburgers.base.BaseURL;
import ru.yandex.praktikum.stellarburgers.models.User;
import ru.yandex.praktikum.stellarburgers.pageobjectsteps.*;
import ru.yandex.praktikum.stellarburgers.utils.UserFactory;
import ru.yandex.praktikum.stellarburgers.utils.WebDriverFactory;

import java.time.Duration;

import static org.hamcrest.Matchers.equalTo;

public class AuthorizationTests {

    private WebDriver driver;
    private HomePage homePage;
    private AccountPage accountPage;
    private RegistratiotPage registrationPage;
    private PassPage passPage;

    private final BaseURL baseURL = new BaseURL();
    private final UserStep userStep = new UserStep();

    private User testUser;        // тестовый пользователь
    private String accessToken;   // токен для удаления пользователя

    @Before
    public void setUp() {
        // настройка API базового URL
        baseURL.setUp();

        // генерируем тестовые данные
        testUser = new User(
                UserFactory.userEmailGenerator(),
                UserFactory.userNameGenerator(),
                UserFactory.userPasswordGenerator()
        );

        // создаем пользователя через API
        Response response = UserStep.creatingUser(testUser);
        response.then().statusCode(200)
                .and().body("success", equalTo(true));

        // извлекаем accessToken для дальнейшего удаления
        accessToken = response.then().extract().path("accessToken");

        // запускаем браузер через фабрику (можно выбрать chrome / yandex)
        driver = WebDriverFactory.getDriver("chrome");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // инициализация Page Object’ов
        homePage = new HomePage(driver);
        accountPage = new AccountPage(driver);
        registrationPage = new RegistratiotPage(driver);
        passPage = new PassPage(driver);

        driver.get(baseURL.getUrl());
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной странице")
    @Description("При клике происходит редирект в ЛК, в котором можно ввести данные аккаунта")
    public void mainPageLogInTest() {
        homePage.logInButtonClick();
        accountPage.loginFlow(testUser.getEmail(), testUser.getPassword());

        Assert.assertTrue("Личный кабинет не отображается после логина", accountPage.isPageDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    @Description("При клике происходит редирект в ЛК, в котором можно ввести данные аккаунта")
    public void personalAccountLogInTest() {
        homePage.personalAccountClick();
        accountPage.loginFlow(testUser.getEmail(), testUser.getPassword());

        Assert.assertTrue("Личный кабинет не отображается после логина", accountPage.isPageDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("При клике происходит редирект в ЛК, в котором можно ввести данные аккаунта")
    public void registrationFormLogInTest() {
        homePage.personalAccountClick();
        accountPage.registerButtonClick();
        registrationPage.toLogInButtonClick();
        accountPage.loginFlow(testUser.getEmail(), testUser.getPassword());

        Assert.assertTrue("Личный кабинет не отображается после логина", accountPage.isPageDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("При клике происходит редирект в ЛК, в котором можно ввести данные аккаунта")
    public void resetPasswordLogInTest() {
        homePage.personalAccountClick();
        accountPage.resetPasswordButtonClick();
        passPage.loginButtonClick();
        accountPage.loginFlow(testUser.getEmail(), testUser.getPassword());

        Assert.assertTrue("Личный кабинет не отображается после логина", accountPage.isPageDisplayed());
    }

    @After
    public void tearDown() {
        // Удаляем тестового пользователя через API
        if (accessToken != null) {
            userStep.deleteUser(accessToken).then().statusCode(202);
        }

        if (driver != null) {
            driver.quit();
        }
    }
}