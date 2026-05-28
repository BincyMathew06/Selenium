package SpringBoot.SpringBoot;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomResponse {
	
	
	@GetMapping("/custom")
	
	public ResponseEntity<Map<String, Object>> customResponse(){
		
		Map<String,Object> response=new HashMap<String,Object>();
		
		response.put("message","Success");
		response.put("data", new User("Alice", "Smith"));
		
		
		
		return ResponseEntity.ok(response);
		
		
	}

}
