package Testing.Testing;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import static org.hamcrest.Matchers.greaterThan;

import static org.hamcrest.Matchers.*;

import org.junit.Test;

public class apiValidations {
	
	@Test
	public void getProduct3() {


		String endpoint="http://localhost:8888/api_testing/product/read.php";
		
		//RequestSpecification response =given().queryParam("id" ,2).when();
		System.out.println("ResponsesValidation");
		
	given().when().get(endpoint).then().log().body();

	//given().queryParam("id" ,1001).when().get(endpoint).then().statusCode(200);
	
	//records an array

	given().when().get(endpoint).then().assertThat().statusCode(200).body("records.size()", equalTo(50));
	
	given().when().get(endpoint).then().assertThat().statusCode(200).body("records.size()", greaterThan(0));
	
	given().when().get(endpoint).then().assertThat().statusCode(200).body("records.id", everyItem(notNullValue()));
	
	given().when().get(endpoint).then().assertThat().statusCode(200).body("records.name", everyItem(notNullValue()));
	
	given().when().get(endpoint).then().assertThat().statusCode(200).body("records.description", everyItem(notNullValue()));
	
	given().when().get(endpoint).then().assertThat().statusCode(200).body("records.price", everyItem(notNullValue()));
	
	given().when().get(endpoint).then().assertThat().statusCode(200).body("records.category_id", everyItem(notNullValue()));
	
	given().when().get(endpoint).then().assertThat().statusCode(200).body("records.id", everyItem(notNullValue()));
	
	given().when().get(endpoint).then().assertThat().statusCode(200).body("records.id[0]", equalTo(1032));
	
	given().when().get(endpoint).then().assertThat().statusCode(200).header("Content-Type",equalTo("application/json; charset=UTF-8"));
	
	
	
	/*
	.body("name", equalTo("shoe"))
	.body("description", equalTo("test123"))
	.body("price", equalTo("100.00")); */
		
	}	

}
