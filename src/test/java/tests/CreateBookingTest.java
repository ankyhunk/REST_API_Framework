package tests;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static utils.SpecBuilder.reqspec;
import static utils.SpecBuilder.resspec;

import org.testng.annotations.Test;

import listeners.RetryAnalyzer;
import model.Booking;
import model.BookingDates;
import testcomponents.BaseTest;

public class CreateBookingTest extends BaseTest{
	
    @Test(groups = {"api"}, retryAnalyzer = RetryAnalyzer.class)
    public void create() {
    	Booking booking = new Booking(
    			"Jim",
                "Brown",
                111,
                true,
                new BookingDates("2024-09-01", "2024-09-10"),
                "Breakfast"
        );
    	
        given()
	        .spec(reqspec())
	        .body(booking)
        .when()
            .post("booking")
        .then()
        	.spec(resspec(200))
            .body("booking.firstname", equalTo(booking.getFirstname()))
            .body("booking.lastname", equalTo(booking.getLastname()))
            .body(matchesJsonSchemaInClasspath("Booking.json"));
    }
}
