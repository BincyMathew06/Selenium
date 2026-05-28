package Testing.Testing;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import static org.hamcrest.Matchers.*;
import org.hamcrest.CoreMatchers;




import org.junit.Test;

import junit.framework.Assert;

//import org.junit.jupiter.api.Test;

import models.product;

public class deserialiseResponse {
	
	@Test
	
	public void getProduct2() {


		String endpoint="http://localhost:8888/api_testing/product/read_one.php";
		
		//RequestSpecification response =given().queryParam("id" ,2).when();
		System.out.println("ResponsesValidation");
		
	given().queryParam("id" ,1001).when().get(endpoint).then().log().body();

	//given().queryParam("id" ,1001).when().get(endpoint).then().statusCode(200);

	//given().queryParam("id" ,1001).when().get(endpoint).as(product.class);
	
	
	product expectedProduct =new product(1001, "shoe" ,"test123", 100,3,"Active Wear - Unisex");
	
	product actualProduct=given().queryParam("id",1001).when().get(endpoint).as(product.class);
	
	//assertThat(actualProduct,samePropertyValuesAs(expectedProduct));
	
assertThat(actualProduct,samePropertyValuesAs(expectedProduct));
	
	//Assert.assertEquals(expectedProduct, actualProduct);
		
	}

	
	
}
