package ru.yandex.praktikum.stellarburgers.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Paths;

public class WebDriverFactory {

    public static WebDriver getDriver(String browser) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized"); // раскрытие окна во весь экран
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver(options);

            case "yandex":
                options.setBinary("C:\\Program Files\\WebDriver\\bin\\Yandex\\yandexdriver.exe");
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver(options);

            default:
                throw new IllegalArgumentException("Неподдерживаемый браузер: " + browser);
        }
    }
}
