package restAssuredAutomation;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC02_PostRequest2 {
	
	
	@Test
	
	void RegistartionSuccessful() {
		
		RestAssured.baseURI="https://postman-rest-api-learner.glitch.me/";
		
		RequestSpecification httpRequest=RestAssured.given();
		
		//Response Object
		
		JSONObject reqparams=new JSONObject();
		
		//Request Payload
		
		reqparams.put("name" ,"Testxyz");
		
		
			
		
		httpRequest.header("Content-Type" ,"application/json");
		httpRequest.body(reqparams.toJSONString());
		
		//Response object
		
		Response response=httpRequest.request(Method.POST,"/info");
		
		String responseBody=response.getBody().asString();
		System.out.println("Response Body is "+responseBody);
		
		int statusCode=response.getStatusCode();
		System.out.println("Status code is "+ statusCode);
		Assert.assertEquals(statusCode, 200);
		
		String successCode=response.jsonPath().getString("message");
		Assert.assertEquals(successCode, "You made a POST request with the following data!");
		
		Assert.assertEquals(responseBody.contains("Testxyz"), true);
		
		   JsonPath jsonpath=response.jsonPath();
			
			jsonpath.get("name");
			
			System.out.println("name is " +jsonpath.get("data"));
		
			System.out.println("test" +response.getBody().jsonPath().get("data"));
			
			//response.getBody().jsonPath().getJsonObject(path)
			
			//response.getBody().jsonPath().get("data")
		
	}

}
