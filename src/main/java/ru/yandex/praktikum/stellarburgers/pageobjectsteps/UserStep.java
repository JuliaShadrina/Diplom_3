package ru.yandex.praktikum.stellarburgers.pageobjectsteps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.yandex.praktikum.stellarburgers.models.User;

import static io.restassured.RestAssured.given;

public class UserStep {
    private static final String USER_CREATE_PATH = "api/auth/register";
    private static final String USER_DELETE_PATH = "api/auth/user";

    @Step("Создания пользователя")
    public static Response creatingUser(User user) {
        return given().log().all()
                .header("Content-type", "application/json")
                .and()
                .body(user)
                .when()
                .post(USER_CREATE_PATH);

    }

    @Step("Удаление пользователя")
    public Response deleteUser(String accessToken) {
        return given().log().all()
                .header("Authorization", accessToken)
                .when()
                .delete(USER_DELETE_PATH);
    }
}
