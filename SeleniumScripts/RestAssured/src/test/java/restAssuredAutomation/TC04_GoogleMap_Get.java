package restAssuredAutomation;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC04_GoogleMap_Get {
	
	
	@Test
	
	void RegistartionSuccessful() {
		
		RestAssured.baseURI="https://maps.googleapis.com";
		
		RequestSpecification httpRequest=RestAssured.given();
		
		//Response Object
		
		JSONObject reqparams=new JSONObject();
		
		
	//Response object
		
		Response response=httpRequest.request(Method.GET,"/info");

	
		String responseBody=response.getBody().asString();
		System.out.println("Response Body is "+responseBody);
		
		int statusCode=response.getStatusCode();
		System.out.println("Status code is "+ statusCode);
		Assert.assertEquals(statusCode, 200);
		
		String successMessage=response.jsonPath().getString("message");
		System.out.println("Success message  is "+ successMessage);
		Assert.assertEquals(successMessage, "You made a GET request!");
		
		
		
	}

}
