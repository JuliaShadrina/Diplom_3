package ru.yandex.praktikum.stellarburgers.base;

import io.restassured.RestAssured;

public class BaseURL {
    private static final String BASE_URL = "https://stellarburgers.nomoreparties.site/";

    public void setUp() {
        RestAssured.baseURI = BASE_URL; // для API-тестов
    }

    public String getUrl() {
        return BASE_URL; // для UI-тестов (driver.get)
    }
}