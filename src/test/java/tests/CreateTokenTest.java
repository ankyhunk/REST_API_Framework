package tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import static utils.SpecBuilder.reqspec;
import static utils.SpecBuilder.resspec;

import java.util.Map;

import org.testng.annotations.Test;

import listeners.RetryAnalyzer;
import testcomponents.BaseTest;

public class CreateTokenTest extends BaseTest{
	@Test(groups = {"api"}, retryAnalyzer = RetryAnalyzer.class)
	public void createToken() {
				given()
	                .spec(reqspec())
	                .body(Map.of(
	                        "username", dotenv.get("API_USERNAME"),
	                        "password", dotenv.get("API_PASSWORD")))
		        .when()
	                .post("auth")
		        .then()
		        	.spec(resspec(200))
		            .body("token", notNullValue());
    }
}
