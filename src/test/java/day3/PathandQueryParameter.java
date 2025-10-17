package day3;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;


public class PathandQueryParameter {
	
	@Test
	void pathandquery() {
		
		//https://reqres.in/api/users?page=2
		given()
			.pathParam("myPath1", "users")
			.queryParam("page", 2)
		
		.when()
			.get("https://reqres.in/api/{myPath1}")
			
		
		.then()
			.statusCode(200)
			.log().all();
		
	}

}
