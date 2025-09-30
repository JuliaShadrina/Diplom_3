package ru.yandex.praktikum.stellarburgers;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.stellarburgers.base.BaseURL;
import ru.yandex.praktikum.stellarburgers.pageobjectsteps.AccountPage;
import ru.yandex.praktikum.stellarburgers.pageobjectsteps.HomePage;
import ru.yandex.praktikum.stellarburgers.utils.WebDriverFactory;

import java.time.Duration;

public class RedirectSectionTests {

    private WebDriver driver;
    private HomePage homePage;
    private AccountPage accountPage;

    private final BaseURL baseURL = new BaseURL();

    @Before
    public void setUp() {
        // запускаем браузер через фабрику (можно выбрать chrome / yandex)
        driver = WebDriverFactory.getDriver("chrome");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // инициализация Page Object’ов
        homePage = new HomePage(driver);
        accountPage = new AccountPage(driver);

        driver.get(baseURL.getUrl());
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
    @DisplayName("Переход к разделу «Соусы»")
    @Description("При клике на раздел «Соусы» отображаются доступные соусы и раздел становится активным")
    public void goToSauceTest() {
        homePage.sauceClick();

        // Проверяем, что раздел Соусы стал активным
        Assert.assertTrue("Раздел Соусы не активен после клика", homePage.isSauceSectionActive());

        // Видимость элементов
        Assert.assertTrue("Элементы соусов не отображаются", homePage.isSauceElementDisplayed());
    }

    @Test
    @DisplayName("Переход к разделу «Булки»")
    @Description("При клике на раздел «Булки» отображаются доступные булочки и раздел становится активным")
    public void goToBunsTest() {
        // Переходим сначала на другой раздел, чтобы затем вернуться к булкам
        homePage.sauceClick();
        Assert.assertTrue("Раздел Соусы не активен", homePage.isSauceSectionActive());

        // Возвращаемся к булкам
        homePage.bunsClick();
        Assert.assertTrue("Раздел Булки не активен после клика", homePage.isBunsSectionActive());
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    @Description("При клике на раздел «Начинки» отображаются доступные начинки и раздел становится активным")
    public void goToFillingTest() {
        homePage.fillingClick();

        Assert.assertTrue("Раздел Начинки не активен после клика", homePage.isFillingSectionActive());
        Assert.assertTrue("Элементы начинок не отображаются", homePage.isFillingElementDisplayed());
    }

    @After
    public void tearDown() {

        if (driver != null) driver.quit();
    }
}