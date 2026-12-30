package tests;

import static io.restassured.RestAssured.given;
import static utils.SpecBuilder.reqspec;
import static utils.SpecBuilder.resspec;

import org.testng.annotations.Test;

import listeners.RetryAnalyzer;
import testcomponents.BaseTest;
public class DeleteBookingTest extends BaseTest{
	
	@Test(groups = {"api"}, retryAnalyzer = RetryAnalyzer.class)
	public void delete() {
        given()
        	.spec(reqspec())
	        .auth().preemptive().basic(dotenv.get("API_USERNAME"), dotenv.get("API_PASSWORD"))
	        .pathParam("id", id)
        .when()
            .delete("booking/{id}")
        .then()
        	.spec(resspec(201));
    }
}
