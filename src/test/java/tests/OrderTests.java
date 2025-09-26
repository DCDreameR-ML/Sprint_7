package tests;

import io.restassured.response.Response;
import models.Order;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import utils.OrderApi;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.equalTo;

@RunWith(Parameterized.class)
public class OrderTests {

    private final List<String> color;
    private final OrderApi orderApi = new OrderApi();

    public OrderTests(List<String> color) {
        this.color = color;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> testData() {
        return Arrays.asList(new Object[][]{
                {List.of("BLACK")},
                {List.of("GREY")},
                {List.of("BLACK", "GREY")},
                {List.of()}
        });
    }

    @Test
    public void createOrderWithColors() {
        Order order = new Order("Naruto", "Uchiha", "Konoha, 142 apt.", "4",
                "+7 800 355 35 35", 5, "2025-09-23", "Test comment", color);

        Response response = orderApi.createOrder(order);
        assertThat(response.statusCode(), equalTo(201));

        int track = response.path("track");
        assertThat(track, notNullValue());
    }
}
