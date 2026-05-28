package Testing.Testing;

import static io.restassured.RestAssured.given;

import org.junit.Test;

import io.restassured.response.ValidatableResponse;
import models.product;

import static org.hamcrest.Matchers.*;

import java.util.Arrays;

import org.json.JSONObject;



public class ApiTesting {
	
	@Test
	
	public void testing() {
		
		System.out.println("Jesus");
	}
	
	
	@Test

	public void getCategories() {
		
		// Given  specify prerequisites
		
		//When describe the action to take
		
		//Then Describe the expected result
		
		String endpoint="http://localhost:8888/api_testing/category/read.php";
		
		ValidatableResponse response =given().when().get(endpoint).then();
		
        System.out.println("GetCategoryResponse");
		
		response.log().body();
		
		
	}
	
@Test
	
	public void getproducts() {
		
		// Given  specify prerequisites
		
		//When describe the action to take
		
		//Then Describe the expected result
		
		String endpoint="http://localhost:8888/api_testing/product/read.php";
		
		ValidatableResponse response =given().when().get(endpoint).then();
		
		System.out.println("ProductResponse");
		
		response.log().body();
		
		
	}

@Test
public void getProduct() {


	String endpoint="http://localhost:8888/api_testing/product/read_one.php";
	
	//RequestSpecification response =given().queryParam("id" ,2).when();
	
	ValidatableResponse response =given().queryParam("id" ,3).when().get(endpoint).then();
	
	System.out.println("GetProductResponse");
	response.log().body();


}

@Test
public void getProduct1() {


	String endpoint="http://localhost:8888/api_testing/product/read_one.php";
	
	//RequestSpecification response =given().queryParam("id" ,2).when();
	System.out.println("Responsesoio");
	
given().queryParam("id" ,1001).when().get(endpoint).then().assertThat().statusCode(200);

//given().queryParam("id" ,1001).when().get(endpoint).then().statusCode(200);
	
}	

@Test
public void getProduct2() {


	String endpoint="http://localhost:8888/api_testing/product/read_one.php";
	
	//RequestSpecification response =given().queryParam("id" ,2).when();
	System.out.println("ResponsesValidation");
	
given().queryParam("id" ,1001).when().get(endpoint).then().log().body();

//given().queryParam("id" ,1001).when().get(endpoint).then().statusCode(200);

given().queryParam("id" ,1001).when().get(endpoint).then().assertThat().statusCode(200).body("id", equalTo("1001"))
.body("name", equalTo("shoe"))
.body("description", equalTo("test123"))
.body("price", equalTo("100.00"));
	
}	


//@Test

	public void createProduct() {
		

		String endpoint="http://localhost:8888/api_testing/product/create.php";
		
		//RequestSpecification response =given().queryParam("id" ,2).when();
		
      JSONObject jsonObject = new JSONObject();

      // Add key-value pairs to the JSON object
      jsonObject.put("name", "shoe");
      jsonObject.put("description", "test123");
      jsonObject.put("price", 100.99);
      jsonObject.put("category_id", 3);
      
      String JsonString=jsonObject.toString();
		
		//not using
		String[] body =
      
      { "{\"name\":\"Water Bottle\",\"description\":\"test\",\"price\":103, \"category_id\":3}"};
		
		System.out.println(Arrays.toString(body));
		
		System.out.println(JsonString);
		
		ValidatableResponse response =given().body(Arrays.toString(body)).when().post(endpoint).then();
		
		ValidatableResponse response1 =given().body(JsonString).when().post(endpoint).then();
		
		System.out.println("CreatetResponse");
		response1.log().body();


}
	
	
	@Test
	public void updateProduct() {
	

		String endpoint="http://localhost:8888/api_testing/product/update.php";
		
		 JSONObject jsonObject = new JSONObject();

	        // Add key-value pairs to the JSON object
		    jsonObject.put("id", 1001);
	        jsonObject.put("name", "shoe");
	        jsonObject.put("description", "test123");
	        jsonObject.put("price", 100);
	        jsonObject.put("category_id", 3);
	        
	        String JsonString=jsonObject.toString();


		ValidatableResponse response =given().body(JsonString).when().put(endpoint).then();
		
		System.out.println("UpdatedGetProductResponse");
		response.log().body();


}
	// update not all fields required
	
	@Test
	public void deleteProduct() {
	

		String endpoint="http://localhost:8888/api_testing/product/delete.php";
		
		 JSONObject jsonObject = new JSONObject();

	        // Add key-value pairs to the JSON object
		    jsonObject.put("id", 1000);
	        jsonObject.put("name", "shoe");
	        jsonObject.put("description", "test123");
	        jsonObject.put("price", 100);
	        jsonObject.put("category_id", 3);
	        
	        String JsonString=jsonObject.toString();


		ValidatableResponse response =given().body(JsonString).when().delete(endpoint).then();
		
		System.out.println("UpdatedGetProductResponse");
		response.log().body();


}
	
@Test
	
public void createSerializedProduct() {
		
String endpoint="http://localhost:8888/api_testing/product/create.php";

product product1=new product("Water bottle" ,"blue bottle", 109,3);

ValidatableResponse response =given().body(product1).when().post(endpoint).then();

response.log().body();

//use jackson databind
		
}
	

}
