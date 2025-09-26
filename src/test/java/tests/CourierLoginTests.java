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
import static org.hamcrest.Matchers.equalTo;

public class CourierLoginTests {

    private final CourierApi courierApi = new CourierApi();
    private Courier testCourier;
    private int courierId;

    @Before
    public void setUp() {
        testCourier = new Courier("login_" + System.currentTimeMillis(), "pass123", "TestName");
        courierApi.createCourier(testCourier);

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
        Response response = courierApi.loginCourier(loginRequest);

        assertThat(response.statusCode(), equalTo(200));
        LoginResponse loginResponse = response.as(LoginResponse.class);
        assertThat(loginResponse.getId(), greaterThan(0));
    }

    @Test
    public void loginFailsWithWrongLogin() {
        LoginRequest loginRequest = new LoginRequest("wrongLogin", testCourier.getPassword());
        Response response = courierApi.loginCourier(loginRequest);

        assertThat(response.statusCode(), equalTo(404));
    }

    @Test
    public void loginFailsWithWrongPassword() {
        LoginRequest loginRequest = new LoginRequest(testCourier.getLogin(), "wrongPass");
        Response response = courierApi.loginCourier(loginRequest);

        assertThat(response.statusCode(), equalTo(404));
    }

    @Test
    public void loginFailsForNonexistentUser() {
        LoginRequest loginRequest = new LoginRequest("nonexistent", "123");
        Response response = courierApi.loginCourier(loginRequest);

        assertThat(response.statusCode(), equalTo(404));
    }

    @Test
    public void loginFailsWithoutLogin() {
        LoginRequest loginRequest = new LoginRequest(null, "pass123");
        Response response = courierApi.loginCourier(loginRequest);

        assertThat(response.statusCode(), equalTo(400));
    }

    @Test
    public void loginFailsWithoutPassword() {
        LoginRequest loginRequest = new LoginRequest(testCourier.getLogin(), "");
        Response response = courierApi.loginCourier(loginRequest);

        assertThat(response.statusCode(), equalTo(400));
    }
}
