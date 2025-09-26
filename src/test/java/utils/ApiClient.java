package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiClient {

    static {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";
    }

    public static Response createCourier(String login, String password, String firstName) {
        return given()
                .header("Content-type", "application/json")
                .body("{ \"login\": \"" + login + "\", \"password\": \"" + password + "\", \"firstName\": \"" + firstName + "\" }")
                .post("/api/v1/courier");
    }

    public static Response loginCourier(String login, String password) {
        return given()
                .header("Content-type", "application/json")
                .body("{ \"login\": \"" + login + "\", \"password\": \"" + password + "\" }")
                .post("/api/v1/courier/login");
    }

    public static Response deleteCourier(int id) {
        return given()
                .delete("/api/v1/courier/" + id);
    }
}
