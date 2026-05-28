package selenium;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandle {
	

	private static WebDriver driver;
	
	// Generic method using Arraylist
	public static boolean SwitchToRightWindow(String WindowTitle, List<String> list) {
		
		for(String windowIds:list) {
			
			String title=driver.switchTo().window(windowIds).getTitle();
			
			if(title.contains(WindowTitle)) {
				
				System.out.println("got the title ");
				
				return true;
			}
			
		}
		return false;
		
		
	}
	
	//Method using Set
	
public static boolean SwitchToRightWindowSet(String WindowTitle, Set<String> list) {
		
		for(String windowIds:list) {
			
			String title=driver.switchTo().window(windowIds).getTitle();
			
			if(title.contains(WindowTitle)) {
				
				System.out.println("got the title from set ");
				
				return true;
			}
			
		}
		return false;
		
		
	}


//Close all window except parent window

public static boolean CloseExceptParent(String ParentId, List<String> list) {
		
		for(String windowId:list) {
			
		
			if(!windowId.equals(ParentId)) {
				
				driver.switchTo().window(windowId);
				
				driver.close();
			}
			
		}
		return false;
		
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		
		driver.get("http://www.seleniumpractise.blogspot.com/2017");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[text()=' Click here for Google ']")).click();
		driver.findElement(By.xpath("//a[text()=' Click here for Facebook ']")).click();
		driver.findElement(By.xpath("//a[text()=' Click here for Gmail ']")).click();
		
		String ParentId = driver.getWindowHandle();
		
		// Set of Strings
		
		Set<String> Ids = driver.getWindowHandles();
		
		for(String Id: Ids) {
			
			String title=driver.switchTo().window(Id).getTitle();
			
			System.out.println(driver.switchTo().window(Id).getTitle());
			
		}
		
		

		
		
		ArrayList list=new ArrayList(Ids);
		
		
		if(SwitchToRightWindow("Google" ,list)) {
			
			System.out.println(driver.getTitle());
		}
		
if(SwitchToRightWindowSet("Facebook" ,Ids)) {
			
			System.out.println(driver.getTitle());
		}


CloseExceptParent(ParentId,list);
	}

}
