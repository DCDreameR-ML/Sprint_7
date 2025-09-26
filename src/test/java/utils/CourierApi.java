package utils;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import models.Courier;
import models.LoginRequest;

import static io.restassured.RestAssured.given;

public class CourierApi {

    static {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";
    }

    @Step("Создать курьера")
    public Response createCourier(Courier courier) {
        return given()
                .header("Content-type", "application/json")
                .body(courier)
                .post("/api/v1/courier");
    }

    @Step("Авторизовать курьера")
    public Response loginCourier(LoginRequest loginRequest) {
        return given()
                .header("Content-type", "application/json")
                .body(loginRequest)
                .post("/api/v1/courier/login");
    }

    @Step("Удалить курьера")
    public Response deleteCourier(int courierId) {
        return given()
                .delete("/api/v1/courier/" + courierId);
    }
}
