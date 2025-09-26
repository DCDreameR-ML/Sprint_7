package tests;

import io.restassured.response.Response;
import org.junit.Test;
import utils.OrderApi;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.equalTo;

public class OrdersListTests {

    private final OrderApi orderApi = new OrderApi();

    @Test
    public void getOrdersListSuccessfully() {
        Response response = orderApi.getOrdersList();

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("orders"), notNullValue());
    }
}
