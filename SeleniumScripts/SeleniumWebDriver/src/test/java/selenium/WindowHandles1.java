package selenium;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class WindowHandles1 {
	
	public static void main(String[] args) {

	
	
	WebDriver driver=new ChromeDriver();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
	
	
	driver.get("https://testautomationpractice.blogspot.com");
	
	driver.findElement(By.xpath("//button[text()='New Browser Window']")).click();
	
	Set<String> windowIds=driver.getWindowHandles();
	System.out.println(windowIds);
	
	Iterator its =windowIds.iterator();
	
	while(its.hasNext()){
		
		String parent =(String) its.next();
		
		String child =(String) its.next();
		
		if (!parent.equals(child)) {
			
			String title=driver.switchTo().window(child).getTitle();
			
			System.out.println(title);
			
			
		}
		
		
	}
	
	
}
}
