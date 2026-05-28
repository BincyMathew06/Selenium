package restAssuredAutomation;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC03_GetRequest3 {
	
	
	@Test
	
	void RegistartionSuccessful() {
		
		RestAssured.baseURI="https://postman-rest-api-learner.glitch.me/";
		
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
		
 //Capture details of header
		
		String contentType=response.getHeader("Content-Type");
		System.out.println("Content Type is "+contentType);
		Assert.assertEquals(contentType, "application/json; charset=utf-8");
		
		//Capture All headers from response
		Headers allHeaders=response.headers();
		
		for(Header header :allHeaders) {
			
			System.out.println(header.getName()+"    "+header.getValue());
		}
		
		Assert.assertEquals(responseBody.contains("You made a GET request!"), true);
		
		// Assert.assertEquals(responseBody.contains("You made a GET requests!"), true);  fail
		
         JsonPath jsonpath=response.jsonPath();
		
		jsonpath.get("message");
		
		System.out.println("test " +jsonpath.get("message"));
		
		
	}

}
