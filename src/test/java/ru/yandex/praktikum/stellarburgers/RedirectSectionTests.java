package ru.yandex.praktikum.stellarburgers;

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
import io.github.bonigarcia.wdm.WebDriverManager;

public class RedirectSectionTests {

    private WebDriver driver;
    private HomePage homePage;
    private AccountPage accountPage;

    private final String baseUrl = "https://stellarburgers.nomoreparties.site/";

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);

        driver.get(baseUrl);

        homePage = new HomePage(driver);
        accountPage = new AccountPage(driver);
    }

    @Test
    @DisplayName("Редирект по клику на «Личный кабинет»")
    @Description("При клике на кнопку Личный кабинет происходит редирект в ЛК")
    public void goToPersonalAccountTest() {
        homePage.personalAccountClick();
        Assert.assertTrue("Личный кабинет не отображается после клика", accountPage.isPageDisplayed());
    }

    @Test
    @DisplayName("Редирект по клику на «Конструктор»")
    @Description("При клике на кнопку Конструктор происходит редирект к конструктору бургеров")
    public void goToConstructorTest() {
        homePage.constructorButtonClick();
        Assert.assertTrue("Конструктор не отображается после клика", homePage.isConstructorDisplayed());
    }

    @Test
    @DisplayName("Редирект по клику на логотип Stellar Burgers")
    @Description("При клике на логотип происходит редирект на главную страницу")
    public void goToLogoTest() {
        Assert.assertTrue("Конструктор не отображается после клика на лого", homePage.isLogoWork());
    }

    @Test
    @DisplayName("Переход к разделу «Булки»")
    @Description("При клике на раздел «Булки» отображаются доступные булочки")
    public void goToBunsTest() {
        homePage.bunsClick();
        Assert.assertTrue("Элемент Булки не отображается", homePage.isBunsElementDisplayed());
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    @Description("При клике на раздел «Соусы» отображаются доступные соусы")
    public void goToSauceTest() {
        homePage.sauceClick();
        Assert.assertTrue("Элемент Соусы не отображается", homePage.isSauceElementDisplayed());
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    @Description("При клике на раздел «Начинки» отображаются доступные начинки")
    public void goToFillingTest() {
        homePage.fillingClick();
        Assert.assertTrue("Элемент Начинки не отображается", homePage.isFillingElementDisplayed());
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
