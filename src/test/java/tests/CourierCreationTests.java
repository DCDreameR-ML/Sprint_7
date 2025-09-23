package tests;

import io.restassured.response.Response;
import models.Courier;
import models.SuccessResponse;
import org.junit.Test;
import utils.CourierApi;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class CourierCreationTests {

    private final CourierApi courierApi = new CourierApi();

    @Test
    public void createCourierSuccessfully() {
        Courier courier = new Courier("login_" + System.currentTimeMillis(), "pass123", "TestName");
        Response response = courierApi.createCourier(courier);

        SuccessResponse success = response.as(SuccessResponse.class);
        assertThat(success.isOk(), equalTo(true));
    }


}

