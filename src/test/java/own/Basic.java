package own;


	import io.restassured.RestAssured;
	import io.restassured.response.Response;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Test;

	import static io.restassured.RestAssured.*;
	import static org.hamcrest.Matchers.*;

	public class Basic {

	    @BeforeClass
	    public void setup() {
	        RestAssured.baseURI = "https://reqres.in";       // Base URI
	        RestAssured.basePath = "/api";                   // Base Path
	    }

	    @Test
	    public void getSingleUser() {
	        given()
	        .when()
	            .get("/users/2")
	        .then()
	            .statusCode(200)
	            .body("data.id", equalTo(2))
	            .body("data.first_name", equalTo("Janet"));
	    }
	}



