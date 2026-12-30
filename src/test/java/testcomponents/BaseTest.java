package testcomponents;

import static io.restassured.RestAssured.given;

import java.io.FileInputStream;
import java.util.Properties;

import org.testng.annotations.BeforeClass;

import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.http.ContentType;
import model.Booking;
import model.BookingDates;

public class BaseTest {
	protected static Dotenv dotenv;
    public String env;
    public static Properties prop;
    public static String Base_Uri;
    protected Booking booking;
    protected int id;
    
    @BeforeClass(alwaysRun=true)
	public void setup() {
	    dotenv = Dotenv.configure().ignoreIfMissing().load();
	    prop=new Properties();
	    env = System.getProperty("env","qa").toLowerCase().trim();
	    try (FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
				+ "/src/test/resources/config."+env+".properties")) {
			prop.load(fis);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	    Base_Uri=prop.getProperty("BASE_URI");
	    id=book();
	}
		
	public int book() {
		booking = new Booking(
    			"Jim",
                "Brown",
                111,
                true,
                new BookingDates("2024-09-01", "2024-09-10"),
                "Breakfast"
        );
		return given()
		        .baseUri(Base_Uri)
		        .contentType(ContentType.JSON)
		        .accept("application/json")
		        .body(booking)
	        .when()
	            .post("booking")
	        .then()
	        	.statusCode(200)
	        	.extract().path("bookingid");
	}
}
