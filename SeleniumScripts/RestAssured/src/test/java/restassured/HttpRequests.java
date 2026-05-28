package restassured;
import io.restassured.RestAssured;
// add static packages manually
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

/*prerequisite or precondition
 * given()
 * Authentication
 * path
 * content type
*/

/*when()
 * post get put delete patch
 * 
 */

/*then()
 * Validation
 * 
 */

public class HttpRequests {
	
	int id;

	//BDD Style gherkin language
	//static pakages needs to import
	//start method no need of .
	
@Test(priority=1)

	void getUsers() {
		
		
		//https://reqres.in/api/users/2
		//https://reqres.in/api/users
		/*
		 * 
		 * {
		 * "name":"x"
		 * "job":"leader"
		 * }
		 * 
		 */
		// delete 204  https://reqres.in/api/users/2
		
		 given()
		.when()
		.get("https://reqres.in/api/users?page=2")
		.then()
		
		.statusCode(200)
		.body("page",equalTo(2))
        .log().all();
		
		
		
	}

	
@Test(priority=2)

//convert HashMap to
void postUsers() {

	HashMap<String,String> data=new HashMap<String ,String>();
	
	data.put("name", "Bincy");
	data.put("job", "Leader");
	
	
id=given()
	.contentType("application/json")
	.body(data)
	
	.when()
	
	.post("https://reqres.in/api/users")
	.jsonPath().getInt("id");
	
	/*.then()
	
	.statusCode(201)
	.body("name",equalTo("Bincy"))
    .log().all(); */
	

}


@Test(priority=3 ,dependsOnMethods= {"postUsers"})

//convert HashMap to
void updateUsers() {

	HashMap<String,String> data=new HashMap<String ,String>();
	
	data.put("name", "Test");
	data.put("job", "Leader");
	
	
  given()
	.contentType("application/json")
	.body(data)
	
	.when()
	
	.put("https://reqres.in/api/users/"+id)
	
	
	.then()
	
	.statusCode(200)
	.body("name",equalTo("Test"))
     .log().all(); 
	

}

@Test(priority=4 ,dependsOnMethods= {"postUsers"})

//convert HashMap to
void deleteUsers() {

     given()
	
	.when()
	
	.delete("https://reqres.in/api/users/"+id)
	
	
	.then()
	
	.statusCode(204)
    .log().all(); 
	

}
}
