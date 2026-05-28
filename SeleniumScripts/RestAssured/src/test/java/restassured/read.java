package restassured;

import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.json.JSONObject;


public class read {
	
    public String generateStringFromResource(String path) throws IOException {

        return new String(Files.readAllBytes(Paths.get(path)));

    }

    /*   
     * not working 
     * public static void main(String[] args) throws IOException {
            String jsonBody = JsonFileReader.readJsonFile("src/test/resources/payload.json"); // Assuming payload.json exists

            RestAssured.given()
                .contentType(ContentType.JSON)
                .body(jsonBody)
                .when()
                .post("/api/resource")
                .then()
                .statusCode(200);
        }
        
        */
   
    public static void main(String[] args) throws IOException {
    // Read JSON file into String
    String jsonBody = new String(Files.readAllBytes(Paths.get("src/test/resources/request.json")));

    // Use in RestAssured POST request
    Response response = RestAssured.given()
            .baseUri("https://reqres.in")
            .header("Content-Type", "application/json")
            .body(jsonBody)
            .when()
            .post("/api/users")
            .then()
            .statusCode(201)
            .extract().response();

    System.out.println(response.asPrettyString());
    
    //modify
    
    String jsonData = new String(Files.readAllBytes(Paths.get("src/test/resources/request.json")));

    JSONObject requestJson = new JSONObject(jsonData);
    requestJson.put("job", "QA Engineer"); // modify before sending

    RestAssured.given()
            .baseUri("https://reqres.in")
            .header("Content-Type", "application/json")
            .body(requestJson.toString())
            .when()
            .post("/api/users")
            .then()
            .statusCode(201);
    
    RestAssured.config = RestAssured.config().httpClient(HttpClientConfig.httpClientConfig().setParam("CONNECTION_TIMEOUT", 5000));
    
   // then().body("key", equalTo("value"));


    
    }
    
    

}
