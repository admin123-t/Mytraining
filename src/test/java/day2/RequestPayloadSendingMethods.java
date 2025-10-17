package day2;


import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;


/*
Ways to create request body
1. using hashmap
2.using org.json
3.using POJO (plain old java object)
4.using external json file
 */

//1. using hashmap
public class RequestPayloadSendingMethods {
	String id ;
	@Test(priority=1)
	void postRequestHashMap() {
		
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
	
	//deleting student record
	@Test(priority = 2)
	void deleteCreatedUser() {
		when()
			.delete("http://localhost:3000/students/"+id)
		.then()
			.statusCode(200);
	}

	//2.using org.json
	public class RequestPayloadOrgJson {
		String id ;
	
	    @Test(priority=1)
		void postRequestOrgJson() {
			
			JSONObject data = new JSONObject();
			data.put("name", "Scott");
			data.put("age", "15");
			data.put("grade", "9th");
			String subjectArr[] = {"c","c++","c#"};
			data.put("subjects",subjectArr);
			 id = given()
			    .contentType("application/json")
			    .body(data.toString())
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
	   @Test(priority=2)
	    void deleteUser() {
			when()
				.delete("http://localhost:3000/students/"+id)
			.then()
				.statusCode(200);
		}
	}
	
	//using POJO class
	public class PostRequestUsingPOJO{
		String id;
		@Test(priority=1)
		void requestPOJO() {
			Pojo_postrequest data= new Pojo_postrequest();
			data.setName("Scott");
			data.setAge(15);
			data.setGrade("9th");
			String subjects[] = {"c","c++","c#"};
			data.setSubjects(subjects);
			 id = given()
			    .contentType("application/json")
			    .body(data)
			.when()
			    .post("http://localhost:3000/students")
			    
			.then()
				.statusCode(201)
				.body("name",equalTo("Scott"))
				.body("age",equalTo(15))
				.body("grade",equalTo("9th"))
				.body("subjects[0]",equalTo("c"))
				.body("subjects[1]",equalTo("c++"))
				.body("subjects[2]",equalTo("c#"))
				.extract().path("id");
			 
			}
	    @Test(priority=2)
	    void deleteUser() {
			when()
				.delete("http://localhost:3000/students/"+id)
			.then()
				.statusCode(200);
		}
	}
			
		//using external json file	
	    public class PostRequestUsingExternalFile{
	    	String id;
			@Test(priority=1)
			void requestExternalFile() throws FileNotFoundException {
				File f = new File(".//body.json");
				FileReader fr = new FileReader(f);
				JSONTokener jt = new JSONTokener(fr);
				JSONObject data = new JSONObject(jt);
			
				
				 id = given()
				    .contentType("application/json")
				    .body(data.toString())
				.when()
				    .post("http://localhost:3000/students")
				    
				.then()
					.statusCode(201)
					.body("name",equalTo("Scott"))
					.body("age",equalTo(15))
					.body("grade",equalTo("9th"))
					.body("subjects[0]",equalTo("c"))
					.body("subjects[1]",equalTo("c++"))
					.body("subjects[2]",equalTo("c#"))
					.extract().path("id");
				 
				}
		    @Test(priority=2)
		    void deleteUser() {
				when()
					.delete("http://localhost:3000/students/"+id)
				.then()
					.statusCode(200);
			}
		
	}
	
	
}