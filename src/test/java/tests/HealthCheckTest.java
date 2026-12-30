package tests;

import static io.restassured.RestAssured.given;
import static utils.SpecBuilder.reqspec;
import static utils.SpecBuilder.resspec;

import org.testng.annotations.Test;

import listeners.RetryAnalyzer;
import testcomponents.BaseTest;
public class HealthCheckTest extends BaseTest{
	
	@Test(groups = {"api"}, retryAnalyzer = RetryAnalyzer.class)
	public void check() {
    	given()
    		.spec(reqspec())
        .when()	
            .get("ping")
        .then()
        	.spec(resspec(201));
	}
}
