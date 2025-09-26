package tests;

import io.restassured.response.Response;
import models.Courier;
import models.SuccessResponse;
import org.junit.After;
import org.junit.Test;
import utils.CourierApi;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class CourierCreationTests {

    private final CourierApi courierApi = new CourierApi();
    private Courier testCourier;
    private int courierId;

    @After
    public void tearDown() {
        if (courierId != 0) {
            courierApi.deleteCourier(courierId);
        }
    }

    @Test
    public void createCourierSuccessfully() {
        testCourier = new Courier("login_" + System.currentTimeMillis(), "pass123", "TestName");
        Response response = courierApi.createCourier(testCourier);

        assertThat(response.statusCode(), equalTo(201));
        SuccessResponse success = response.as(SuccessResponse.class);
        assertThat(success.isOk(), equalTo(true));

        // сохраняем id для удаления
        Response loginResponse = courierApi.loginCourier(new models.LoginRequest(testCourier.getLogin(), testCourier.getPassword()));
        courierId = loginResponse.as(models.LoginResponse.class).getId();
    }

    @Test
    public void cannotCreateDuplicateCourier() {
        testCourier = new Courier("login_dup", "pass123", "TestName");
        courierApi.createCourier(testCourier);

        Response response = courierApi.createCourier(testCourier);
        assertThat(response.statusCode(), equalTo(409));
    }

    @Test
    public void cannotCreateCourierWithoutLogin() {
        testCourier = new Courier(null, "pass123", "TestName");
        Response response = courierApi.createCourier(testCourier);
        assertThat(response.statusCode(), equalTo(400));
    }

    @Test
    public void cannotCreateCourierWithoutPassword() {
        testCourier = new Courier("login_no_pass", null, "TestName");
        Response response = courierApi.createCourier(testCourier);
        assertThat(response.statusCode(), equalTo(400));
    }
}
