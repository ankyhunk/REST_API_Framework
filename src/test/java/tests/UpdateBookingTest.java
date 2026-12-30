package tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static utils.SpecBuilder.reqspec;
import static utils.SpecBuilder.resspec;

import org.testng.annotations.Test;

import listeners.RetryAnalyzer;
import testcomponents.BaseTest;
public class UpdateBookingTest extends BaseTest{
	@Test(groups = {"api"}, retryAnalyzer = RetryAnalyzer.class)
    public void update() {
		booking.setFirstname("James");
    	given()
    		.spec(reqspec())
	        .auth().preemptive().basic(dotenv.get("API_USERNAME"), dotenv.get("API_PASSWORD"))
	        .pathParam("id",id)
	        .body(booking)
        .when()	
            .put("booking/{id}")
        .then()
        	.spec(resspec(200))
            .body("firstname", equalTo(booking.getFirstname()))
            .body("lastname", equalTo(booking.getLastname()));           
	}
}
