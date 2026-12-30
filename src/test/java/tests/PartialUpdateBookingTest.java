package tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static utils.SpecBuilder.reqspec;
import static utils.SpecBuilder.resspec;

import java.util.Map;

import org.testng.annotations.Test;

import listeners.RetryAnalyzer;
import testcomponents.BaseTest;
public class PartialUpdateBookingTest extends BaseTest{
	@Test(groups = {"api"}, retryAnalyzer = RetryAnalyzer.class)
    public void partialUpdate() {
    	given()
    		.spec(reqspec())
	        .auth().preemptive().basic(dotenv.get("API_USERNAME"), dotenv.get("API_PASSWORD"))
	        .pathParam("id",id)
	        .body(Map.of("firstname","James"))
        .when()	
            .patch("booking/{id}")
        .then()
        	.spec(resspec(200))
            .body("firstname", equalTo("James"));          
	}
}
