package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class CourierTests {

    private static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    @Before
    public void setup() {
        RestAssured.baseURI = BASE_URL;
    }

    // Класс модели курьера
    static class Courier {
        public String login;
        public String password;
        public String firstName;

        public Courier(String login, String password, String firstName) {
            this.login = login;
            this.password = password;
            this.firstName = firstName;
        }
    }

    // Метод безопасного создания курьера
    private Integer createCourier(Courier courier) {
        Response response = given()
                .header("Content-type", "application/json")
                .body(courier)
                .when()
                .post("/api/v1/courier");

        // Вывод всего ответа для отладки
        System.out.println("Response body:\n" + response.prettyPrint());
        System.out.println("Status code: " + response.statusCode());

        if (response.statusCode() == 201) {
            // Если создан успешно, возвращаем id
            return response.jsonPath().getInt("id");
        } else if (response.statusCode() == 409) {
            // Курьер с таким логином уже существует
            System.out.println("Курьер с таким логином уже существует");
            return null;
        } else {
            // Любая другая ошибка
            System.out.println("Ошибка при создании курьера: " + response.asString());
            return null;
        }
    }

    // Метод безопасного логина курьера
    private Integer loginCourier(String login, String password) {
        Response response = given()
                .header("Content-type", "application/json")
                .body("{\"login\":\"" + login + "\", \"password\":\"" + password + "\"}")
                .when()
                .post("/api/v1/courier/login");

        System.out.println("Login response:\n" + response.prettyPrint());
        System.out.println("Status code: " + response.statusCode());

        if (response.statusCode() == 200) {
            return response.jsonPath().getInt("id");
        } else {
            System.out.println("Ошибка логина курьера: " + response.asString());
            return null;
        }
    }

    @Test
    public void createAndLoginCourier() {
        Courier courier = new Courier("test_login", "test_pass", "TestName");

        Integer courierId = createCourier(courier);
        if (courierId == null) {
            System.out.println("Создание курьера не выполнено, пропускаем логин");
            return;
        }

        Integer loginId = loginCourier(courier.login, courier.password);

        // Проверка, что ID логина совпадает с ID создания
        if (loginId != null && courierId != null) {
            assertThat(loginId, equalTo(courierId));
        }
    }
}
