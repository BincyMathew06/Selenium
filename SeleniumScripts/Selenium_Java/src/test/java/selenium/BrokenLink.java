package selenium;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLink {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver =new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		
		driver.manage().window().maximize();
	
		driver.get("http://www.deadlinkcity.com/");
	    
	    List<WebElement> links=driver.findElements(By.tagName("a"));
	    
	    System.out.println(links.size());
	    
	   
	    for(WebElement link:links) {
	    	
	    	
	    	String linkurl=link.getAttribute("href");
	    	
	    	//System.out.println(linkurl);
	    	
	    	// convert the String url to URL
	    	
	    	URL url=new URL(linkurl);
	    	
	    	//System.out.println("haha"+url);
	    	
	    	// its an 
	    	
	    	HttpURLConnection conn=(HttpURLConnection) url.openConnection();
	    	
	    	conn.connect();
	    	
	    	
	    	if(linkurl==null || linkurl.isEmpty())
        	{
        		
        		System.out.println("not possible to check");
        		
        		continue;
        	}
	    	
	   	if(conn.getResponseCode()!=200) {
	    		
	    		System.out.println(url+"broken link");
	    	}
	    	
	    	else{
	    		
	    		System.out.println(url+"not broken link");
	    	}
	    	
	    	/*if(linkurl.equals("http://www.deadlinkcity.com/comparison.aspnot")) {
	    		
	    		System.out.println("got it");
	    		
	    	}*/
	    }

	}

}
