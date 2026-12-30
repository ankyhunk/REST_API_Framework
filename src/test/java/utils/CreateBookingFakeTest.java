package utils;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static utils.SpecBuilder.reqspec;
import static utils.SpecBuilder.resspec;

import java.util.Iterator;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import listeners.APITestListener;
import listeners.RetryAnalyzer;
import model.Booking;
import testcomponents.BaseTest;
@Listeners(APITestListener.class)
public class CreateBookingFakeTest extends BaseTest{
	    
    @Test(retryAnalyzer = RetryAnalyzer.class, dataProvider = "createBookingFakerDataProvider")
    public void createBookingAPIWithFakeDataDrivenTest(Booking booking) {
        createAndVerifyBooking(booking);
    }

    private void createAndVerifyBooking(Booking booking) {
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
    
    @DataProvider()
    public static Iterator<Booking> createBookingFakerDataProvider() {
        int count = Integer.parseInt(System.getProperty("fakerCount", "3"));
        return FakerDataGenerator.generateFakeCreateBookingData(count);
    }
}
