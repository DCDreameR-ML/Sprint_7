package tests;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import models.Order;
import org.junit.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class OrderTests {

    static {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru/";
    }

    @Step("Создаем заказ")
    public int createOrder(Order order) {
        return given()
                .contentType("application/json")
                .body(order)
                .when()
                .post("/api/v1/orders")
                .then()
                .statusCode(201)
                .body("track", notNullValue())
                .extract()
                .path("track");
    }

    @Test
    public void createOrdersWithDifferentColors() {
        Order orderBlack = new Order("Naruto", "Uchiha", "Konoha, 142 apt.", "4",
                "+7 800 355 35 35", 5, "2020-06-06", "Test comment", List.of("BLACK"));
        Order orderGrey = new Order("Saske", "Uchiha", "Konoha, 143 apt.", "4",
                "+7 800 355 35 36", 5, "2020-06-06", "Test comment", List.of("GREY"));

        int trackBlack = createOrder(orderBlack);
        int trackGrey = createOrder(orderGrey);


    }
}
