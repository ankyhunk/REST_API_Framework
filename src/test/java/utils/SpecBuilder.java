package utils;

import static org.hamcrest.Matchers.lessThan;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import testcomponents.BaseTest;

public class SpecBuilder {
	
	public static RequestSpecification reqspec() {
			return new RequestSpecBuilder()
				.setBaseUri(BaseTest.Base_Uri)
		        .setContentType(ContentType.JSON)
		        .setAccept("application/json").build();
	}
	
	public static ResponseSpecification resspec(int statusCode) {
			return new ResponseSpecBuilder()
				.log(LogDetail.ALL)
		       	.expectStatusCode(statusCode)
		        .expectResponseTime(lessThan(5000L)).build();
	}							
}
