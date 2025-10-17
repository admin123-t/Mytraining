package restassured_pgms;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class BasicsetupandConfiguration {
@BeforeClass
void setup() {
	RestAssured.baseURI ="https://reqres.in";
	RestAssured.basePath ="/api";
}

@Test
void getSingleUser() {
	given()
	.when()
	.get("/users/2")
	.then()
	.statusCode(200)
	.body("data.id", equalTo(2))
	.body("data.first_name", equalTo("Janet"));
}

}

