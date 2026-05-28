package SpringBoot.SpringBoot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

//The @RestController annotation tells Spring Boot to automatically serialize the return values of controller methods into JSON format.


public class MyJson {
	
	@GetMapping("/user")
	
	public User getUser() {
		
		return new User("Bincy","Mathew");
	}

	
	
	    
}
