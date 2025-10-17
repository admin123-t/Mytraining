package restassured_pgms;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
public class HttpMethods {
	String id;
@Test(priority=1)
void getMethod() {
	given()
	
	.when()
	.get("http://localhost:3000/students")
	.then()
	.statusCode(200)
	.body("[0].id", equalTo("1"))
	.body("[0].name", equalTo("John Doe"));
}

//@Test(priority =2)
void postMethodDemo() {
	HashMap<String , Object> data = new HashMap<>();
	data.put("name", "Scott");
	data.put("age", "15");
	data.put("grade", "9th");
	String subjectArr[] = {"c","c++","c#"};
	data.put("subjects",subjectArr);
	
	 id = given()
	    .contentType("application/json")
	    .body(data)
	.when()
	    .post("http://localhost:3000/students")
	    
	.then()
		.statusCode(201)
		.body("name",equalTo("Scott"))
		.body("age",equalTo("15"))
		.body("grade",equalTo("9th"))
		.body("subjects[0]",equalTo("c"))
		.body("subjects[1]",equalTo("c++"))
		.body("subjects[2]",equalTo("c#"))
		.extract().path("id");
		
	}

@Test(priority =2)
void deleteCreatedUser() {
	when()
		.delete("http://localhost:3000/students/"+id)
	.then()
		.statusCode(200);
}


}
