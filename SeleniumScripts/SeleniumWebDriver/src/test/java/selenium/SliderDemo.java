package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;



public class SliderDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://jqueryscript.net/demo/Price-Range-Slider-JQuery-UI/");
		
		System.out.println("ho");
		
		driver.manage().window().maximize();
		
		//url will not work 
		
		WebElement min_slider =driver.findElement(By.id("field1"));
		
		min_slider.getLocation();  // return point   (x, y)
		
		min_slider.getLocation().getX();  //only x  58
		
		min_slider.getLocation().getY(); //only y  249
		
		// move the x axis value  100 more
		
		
       Actions act=new Actions(driver);		
       
       act.dragAndDropBy(min_slider, 100, 249).perform();  //horizontal slider
       
       //after moving
       
       System.out.println(min_slider.getLocation());
       
       WebElement max_slider =driver.findElement(By.id("field2"));
       
       max_slider.getLocation();  // return point   (x, y)
		
		max_slider.getLocation().getX();  //only x  876
		
		max_slider.getLocation().getY(); //only y  249
		
		act.dragAndDropBy(min_slider, -100, 249).perform();
		
		System.out.println(min_slider.getLocation());
       
	}

}
