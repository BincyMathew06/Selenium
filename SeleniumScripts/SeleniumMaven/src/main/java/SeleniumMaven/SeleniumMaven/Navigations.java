package SeleniumMaven.SeleniumMaven;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DriverCommand;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Navigations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		
		//WebDriver driver=new ChromeDriver();
		
		RemoteWebDriver driver=new ChromeDriver();
		
		driver.get("https://www.amazon.in");  // wait till the page load
		
		/* @Override
		  public void get(String url) {
		    execute(DriverCommand.GET(url));
		  }
		 */
		driver.navigate().to("https://www.amazon.com");  // does n't wait for the page load
		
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
		
		
		

	}

}
