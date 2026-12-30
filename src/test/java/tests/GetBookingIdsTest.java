package tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasItem;
import static utils.SpecBuilder.reqspec;
import static utils.SpecBuilder.resspec;

import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import listeners.RetryAnalyzer;
import testcomponents.BaseTest;
public class GetBookingIdsTest extends BaseTest{
	
	@Test(dataProvider="filters",groups = {"api"}, retryAnalyzer = RetryAnalyzer.class)
	public void bookingIds(Map<String,String> mapParams) {
        given()
        	.spec(reqspec())
	        .queryParams(mapParams)
        .when()
            .get("booking")
        .then()
        	.spec(resspec(200))
            .body("bookingid", hasItem(id));
    }
	
	@DataProvider
	public Object[][] filters(){
		return new Object[][]{
			{Map.of()},
			{Map.of("firstname",booking.getFirstname(),
					"lastname",booking.getLastname())},
			{Map.of("checkin","2024-08-31",
					"checkout","2024-09-10")}
		};
	}
}
