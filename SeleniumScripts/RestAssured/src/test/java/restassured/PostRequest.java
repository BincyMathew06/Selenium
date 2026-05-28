package restassured;
import io.restassured.RestAssured;


//add static packages manually
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

//check post man  session

import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class PostRequest {

@Test (priority=1)

void testpost() {	
	HashMap data=new HashMap();
	
	data.put("name", "Test");
	data.put("location", "France");
	data.put("phone", "1234");
	String courseArr[]= {"C","java"};
	data.put("courses", courseArr);
	
	System.out.println(data);
	
	given()
	.contentType("application/json")
	.body(data)
	
	.when()
	
	.post("https://localhost:3000/students")
    .then()
	
	.statusCode(200)
	.body("name", equalTo("Test"))
	.body("location", equalTo("France"))
	.body("phone", equalTo("1234"))
	.body("courses[0]", equalTo("C"))
	.body("courses[0]", equalTo("java"))
	.header("Content-Type", "Application/json ; charset=utf-8")
	.log().all()
	
	;

	
}

@Test

void testdelete() {	
	given()
	
	.when()
	.post("https://localhost:3000/students")
	
	.then()
	.statusCode(200);
	
	
}

//post request using org.json library
//convert to string

@Test

void testpostorg() {	
	JSONObject data1=new JSONObject();
	
	data1.put("name", "Test2");
	data1.put("location", "France");
	data1.put("phone", "1234");
	String courseArr[]= {"C","java"};
	data1.put("courses", courseArr);
	
	
	given()
	.contentType("application/json")
	.body(data1.toString())
	
	.when()
	
	.post("https://localhost:3000/students")
    .then()
	
	.statusCode(200)
	.body("name", equalTo("Test"))
	.body("location", equalTo("France"))
	.body("phone", equalTo("1234"))
	.body("courses[0]", equalTo("C"))
	.body("courses[0]", equalTo("java"))
	.header("Content-Type", "Application/json ; charset=utf-8")
	.log().all()
	
	;

	
}

//POST using POJO

@Test

void testpostpojo() {	
	POJO_POST data2=new POJO_POST();

	String courseArr[]= {"C","java"};

	data2.setName("Test3");
	data2.setLocation("France");
	data2.setPhone("1234");
	data2.setCourses(courseArr);
	
	given()
	.contentType("application/json")
	.body(data2)
	
	.when()
	
	.post("https://localhost:3000/students")
    .then()
	
	.statusCode(200)
	.body("name", equalTo("Test"))
	.body("location", equalTo("France"))
	.body("phone", equalTo("1234"))
	.body("courses[0]", equalTo("C"))
	.body("courses[0]", equalTo("java"))
	.header("Content-Type", "Application/json ; charset=utf-8")
	.log().all()
	
	;

	
}


//using external json file

@Test

void testpostexternalfile() throws FileNotFoundException {	
	

	File f=new File(".\\body.json");
	FileReader  fr=new FileReader(f);
	JSONTokener jt=new JSONTokener(fr);
	
	JSONObject data3=new JSONObject(jt);
	
	
	
	given()
	.contentType("application/json")
	.body(data3.toString())
	
	.when()
	
	.post("https://localhost:3000/students")
    .then()
	
	.statusCode(200)
	.body("name", equalTo("Test"))
	.body("location", equalTo("France"))
	.body("phone", equalTo("1234"))
	.body("courses[0]", equalTo("C"))
	.body("courses[0]", equalTo("java"))
	.header("Content-Type", "Application/json ; charset=utf-8")
	.log().all()
	
	;

	
}


}
