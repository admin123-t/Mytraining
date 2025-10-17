package day3;

import org.testng.annotations.Test;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import java.util.Map;

//import static io.restassured.matcher.RestAssuredMatchers.*;
//import static org.hamcrest.Matchers.*;
//import static io.restassured.module.jsv.JsonSchemaValidator.*;

public class cookie {
	// @Test(priority=1)
	void testCookie() {
		given()
		.when()
		.get("https://google.com")	
		.then()
		.log().all();
	}

	@Test(priority = 2)
	void getCookie() {
		Response res = given()
		.when()
		.get("https://google.com");

		// getting a single cookie

		// String cookieValue = res.getCookie("AEC");
		// System.out.println(cookieValue);

		// getting all cookies
		Map<String, String> allCookieValue = res.getCookies();
	    //System.out.println(allCookieValue.keySet());

		for (String k : allCookieValue.keySet()) {
			String cookie_vl = res.getCookie(k);
			System.out.println(k + "          " + cookie_vl);
		}

	}

}
