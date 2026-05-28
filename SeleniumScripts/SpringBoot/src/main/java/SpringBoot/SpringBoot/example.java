package SpringBoot.SpringBoot;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.stereotype.*;
import org.springframework.web.bind.annotation.*;

@RestController
@EnableAutoConfiguration

public class example {
	
	@RequestMapping("/")
	
	String home() {
		
		return "Hello World";
	}
	
	/*int m1() {
		
		int x=10;
		int y=30;
		 
		 return x*y;
	}*/

}
