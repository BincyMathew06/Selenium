import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
// testing maturity model

// link  https://phtn-my.sharepoint.com/:v:/g/personal/munna_mushtaque_photon_com/EXPtH10FcqBOuREFJonKYL8BWsWXnNsLOjej_YUs755sDQ?referrer=Teams.TEAMS-ELECTRON&referrerScenario=MeetingChicletGetLink.view

public class AmazonIn {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://amazon.in");
		
		driver.manage().window().maximize();
		
		WebElement Search=driver.findElement(By.id("twotabsearchtextbox"));
				Search.sendKeys("todays deal",Keys.ENTER);
				
				
	  List<WebElement> image=driver.findElements(By.xpath("//img[@class='s-image']"));	
	
		
	  
	  for(int i=0;i<image.size();i++) {
		  
		  if(i==4) {
			  
			  image.get(i).click();
		  }
	  }
				
	  
		
	  WebElement AddToCart=driver.findElement(By.name("submit.addToCart"));
	  AddToCart.click();
	  
	  WebElement checkOut=driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']"));	
	  
	  checkOut.click();
	  
	 
	  
	  WebElement SignIn=driver.findElement(By.xpath("//h1[contains(text(),'Sign in')]"));
	  
	  if(SignIn.isDisplayed()) {
		  
		  System.out.println("Sigin displayed");
	  }
	  else {
		  
		  System.out.println("Sigin not displayed");
	  }
	  
	  WebElement Email=driver.findElement(By.id("ap_email"));
	  
	  
	  if(Email.isDisplayed()) {
		  
		  System.out.println("Email seartch box displayed");
	  }
	  else {
		  
		  System.out.println("Email not displayed");
	  }
	  
WebElement Button=driver.findElement(By.id("continue"));
	  
	  
	  if(Button.isDisplayed()) {
		  
		  System.out.println("Continue Button displayed");
	  }
	  else {
		  
		  System.out.println("Button not displayed");
	  }
	  
	  
	}

}
