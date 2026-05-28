package restAssuredAutomation;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC01_PostRequest {
	
	
	@Test
	
	void RegistartionSuccessful() {
		
		RestAssured.baseURI="http://restapi.demoqa.com/customer";
		
		RequestSpecification httpRequest=RestAssured.given();
		
		//Response Object
		
		JSONObject reqparams=new JSONObject();
		
		//Request Payload
		reqparams.put("FirstName" ,"Testxyz");
		reqparams.put("LastName" ,"Mathewxyz");
		reqparams.put("UserName" ,"Teatxyz");
		reqparams.put("Password" ,"Testxyz");
		reqparams.put("Email" ,"Testxyz@gmail.com");	
		
		httpRequest.header("Content-Type" ,"application/json");
		httpRequest.body(reqparams.toJSONString());
		
		//Response object
		
		Response response=httpRequest.request(Method.POST,"/register");
		
		String responseBody=response.getBody().asString();
		System.out.println("Response Body is "+responseBody);
		
		int statusCode=response.getStatusCode();
		System.out.println("Status code is "+ statusCode);
		Assert.assertEquals(statusCode, 201);
		
		String successCode=response.jsonPath().getString("SuccessCode");
		Assert.assertEquals(successCode, "OPERATION_SUCCESS");
		
		
		
	}

}
