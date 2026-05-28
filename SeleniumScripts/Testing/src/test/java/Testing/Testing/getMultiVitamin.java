package Testing.Testing;

import static io.restassured.RestAssured.given;

import org.junit.Test;

import io.restassured.response.ValidatableResponse;
import static org.hamcrest.Matchers.equalTo;



public class getMultiVitamin {
	
	@Test
	
	public void getProduct() {


		String endpoint="http://localhost:8888/api_testing/product/read_one.php";
		
		//RequestSpecification response =given().queryParam("id" ,2).when();
		
		ValidatableResponse response =given().queryParam("id" ,18).when().get(endpoint).then();
		
		System.out.println("GetProductResponse");
		response.log().body();
		
		given().queryParam("id", 18).when().get(endpoint).then().assertThat().statusCode(200)
		.headers("Content-Type" ,equalTo("application/json"))
		.body("name", equalTo("Multi-Vitamin (90 capsules)"))
		.body("price", equalTo("10.00"));

	}


}
