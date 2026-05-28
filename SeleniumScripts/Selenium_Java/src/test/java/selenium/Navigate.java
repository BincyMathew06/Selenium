package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Navigate {

	public static void main(String[] args) {
		
		
		//WebDriver driver=new ChromeDriver();
		
				RemoteWebDriver driver=new ChromeDriver();
				
				driver.get("https://www.amazon.in");  // wait till the page load
				
				/* @Override
				  public void get(String url) {
				    execute(DriverCommand.GET(url));
				  }
				 */
				driver.navigate().to("https://www.amazon.com");  // does n't wait for the page load
				
				driver.manage().window().maximize();
				
				/*
				   @Override
				    public void to(String url) {
				      get(url);
				    }

				    @Override
				    public void to(URL url) {
				      get(String.valueOf(url));
				    }
				    */
				
				driver.navigate().back();  //amazon in
				
				driver.navigate().forward();  //amazon com
				
				driver.navigate().refresh(); //reload the page
				
				//Using sendKeys(Keys.F5) on any textbox on the webpage
				
				
				//driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Iphone" ,Keys.F5);
				
				driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Iphone" ,Keys.ENTER);
				
				WebElement e=driver.findElement(By.xpath("//span[@class='a-size-base a-color-base puis-bold-weight-text' and text()='Popular Shopping Ideas']"));
				
				System.out.println(e.getText());

	}

}
