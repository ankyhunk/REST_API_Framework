package tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static utils.SpecBuilder.reqspec;
import static utils.SpecBuilder.resspec;

import org.testng.annotations.Test;

import listeners.RetryAnalyzer;
import testcomponents.BaseTest;
public class GetBookingTest extends BaseTest{
	
	@Test(groups = {"api"}, retryAnalyzer = RetryAnalyzer.class)
	public void booking() {
        given()
        	.spec(reqspec())
	        .pathParam("id", id)
	    .when()
            .get("booking/{id}")
        .then()
        	.spec(resspec(200))
        	.body("firstname", equalTo(booking.getFirstname()))
            .body("lastname", equalTo(booking.getLastname()));
    }
}
