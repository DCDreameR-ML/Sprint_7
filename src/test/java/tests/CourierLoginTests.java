package tests;

import io.restassured.response.Response;
import models.Courier;
import models.LoginRequest;
import models.LoginResponse;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import utils.CourierApi;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.greaterThan;

public class CourierLoginTests {

    private final CourierApi courierApi = new CourierApi();
    private Courier testCourier;
    private int courierId;

    @Before
    public void setUp() {

        testCourier = new Courier("login_" + System.currentTimeMillis(), "pass123", "TestName");
        Response createResponse = courierApi.createCourier(testCourier);

        LoginRequest loginRequest = new LoginRequest(testCourier.getLogin(), testCourier.getPassword());
        Response loginResponse = courierApi.loginCourier(loginRequest);
        courierId = loginResponse.as(LoginResponse.class).getId();
    }

    @After
    public void tearDown() {
        if (courierId != 0) {
            courierApi.deleteCourier(courierId);
        }
    }

    @Test
    public void loginCourierSuccessfully() {
        LoginRequest loginRequest = new LoginRequest(testCourier.getLogin(), testCourier.getPassword());

        Response loginResponseRaw = courierApi.loginCourier(loginRequest);
        LoginResponse loginResponse = loginResponseRaw.as(LoginResponse.class);

        assertThat("ID курьера должен быть >0", loginResponse.getId(), greaterThan(0));
        System.out.println("Logged in courier id: " + loginResponse.getId());
    }
}
