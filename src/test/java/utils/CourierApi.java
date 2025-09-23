package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import models.Courier;
import models.LoginRequest;

public class CourierApi {

    static {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru"; // Поменяй на URL твоего сервиса
    }

    public Response createCourier(Courier courier) {
        return RestAssured.given()
                .header("Content-type", "application/json")
                .body(courier)
                .post("/api/v1/courier");
    }

    public Response loginCourier(LoginRequest loginRequest) {
        return RestAssured.given()
                .header("Content-type", "application/json")
                .body(loginRequest)
                .post("/api/v1/courier/login");
    }

    public Response deleteCourier(int courierId) {
        return RestAssured.given()
                .delete("/api/v1/courier/" + courierId);
    }
}
