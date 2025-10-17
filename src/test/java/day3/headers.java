package day3;
import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
//import java.util.Map;
public class headers {
	// @Test(priority=1)
		void header() {
			given()
			.when()
			.get("https://google.com")
			.then()
			.log().all();
		}

		@Test(priority = 2)
		void getHeader() {

			Response res = given()
					.when()
					.get("https://google.com");

			// getting a single header

			// String headerValue = res.getHeader("Content-Type");
			 //System.out.println(headerValue);

			// getting all headers
			Headers allHeaderValue = res.getHeaders();
			

			for (Header hdr : allHeaderValue) {
				System.out.println(hdr.getName() + "          " + hdr.getValue());
			
			}

		}
}
	


