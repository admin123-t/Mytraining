package day1;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;


import org.testng.annotations.Test;


/*
given()
	content type, set cookies, add auth, add param, set headers info....etc
  when()
	get,post,put,delete
  then()
	validate status code,extract response,extract headers cookies and response body.....
	
 */

public class Request {
	
	int id;
	
	@Test(priority = 1)
	void getUser() {
	
		when()
			.get("https://jsonplaceholder.typicode.com/users")
		.then()
			.statusCode(200)
			.body("username[0]", equalTo("Bret"))
			.log().all();
      }
	
	
	@Test(priority = 2)
	void createUser() {
		
		HashMap<String, Object> data = new HashMap<>();
	    data.put("title", "foo");
	    data.put("body", "hi");
	    data.put("userId", 1);
		
		id=given()
			.contentType("application/json")
			.body(data)
		.when()
			.post("https://jsonplaceholder.typicode.com/posts")
			
		.then()
			 .statusCode(201)
             .extract()
             .path("id");
             
		
		}
	
	@Test(priority = 3, dependsOnMethods = {"createUser"})
	void updateUser() {
	    HashMap<String, Object> data = new HashMap<>();
	    data.put("id", 1);
	    data.put("title", "updated title");
	    data.put("body", "updated body");
	    data.put("userId", 1);

	    given()
	        .contentType("application/json")
	        .body(data)
	    .when()
	        .put("https://jsonplaceholder.typicode.com/posts/1")
	    .then()
	        .statusCode(200)
	        .log().all();
	}
	
	@Test(priority = 4)
	void deleteUser() {
		when()
			.delete("https://jsonplaceholder.typicode.com/posts/"+id)
		
		.then()
			.statusCode(200)
			.log().all();
		
	}

	
}