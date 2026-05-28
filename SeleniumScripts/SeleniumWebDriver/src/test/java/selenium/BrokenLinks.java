package selenium;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class BrokenLinks {

	public static void main(String[] args) throws IOException{
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		driver.get("http://www.deadlinkcity.com/");
		
		//driver.get("https://bstackdemo.com/");
		
        driver.manage().window().maximize();
        
        List<WebElement> links=driver.findElements(By.tagName("a"));
        
        System.out.println(links.size());
        
        int BrokenlinkCount=0;
		
        for(WebElement linkElement:links) {
        	
        	String hrefvalue=linkElement.getAttribute("href");
        	
        	if(hrefvalue==null || hrefvalue.isEmpty())
        	{
        		
        		System.out.println("not possible to check");
        		
        		continue;
        	}
        	
        try {	
        	URL linkurl=new URL(hrefvalue);
        	
        	HttpURLConnection connection=(HttpURLConnection) linkurl.openConnection(); //open connection to the server
        	
        	//typecasting
        	
        	connection.connect(); //connect to server and send request
        	
        	if (connection.getResponseCode()>=400) {
        		
        		System.out.println(hrefvalue+"Broken Link");
        		BrokenlinkCount++;
        	}
        	
        	else {
        		
        		System.out.println(hrefvalue+"Not a broken Link");
        	}
        	
        }
        
catch(Exception e) {
			
			System.out.println(e.getMessage());
		}
    
        }
        
		System.out.println(BrokenlinkCount);

	}

}
