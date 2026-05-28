package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Iframes {

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		//driver.get("https://amazon.in");
		
		// get method to launch application url
		
		
		WebDriverWait mywait=new  WebDriverWait(driver,Duration.ofSeconds(2));
		
		driver.get("https://ui.vision/demo/webtest/frames");
		
		
		driver.manage().window().maximize();
		
		//driver.switchTo().frame(index);  id , name , webelement
		//driver.switchTo().frame(0);
		
		//frame as a webelement
		
		//driver.switchTo().frame(frameElement)
		
		//driver.switchTo().frame(By.xpath(""))
		
		WebElement frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		
		driver.switchTo().frame(frame1);
		
		//driver.switchTo().frame("//div[normalize-space()='Frame1']");
		
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Hello");
		
		//Go back to the page
		driver.switchTo().defaultContent();
		
		WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		
		//driver.switchTo().frame(1);
		
		driver.switchTo().frame(frame2);
		
		//Frame2
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Hello");
		
		//No Such Element Exception  if it is not switch to frame2
		
		
		driver.switchTo().defaultContent();
		
		
		WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frame3);
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("Hello");
		
		//inner iframe part of frame3
		
		driver.switchTo().frame(0);  //using index
		
		// got to the element  by iframe src tag open in new browser and get the xpath
		
		//div[@id='i8']//div[@class='AB7Lab Id5V1']
		
		//driver.findElement(By.xpath("//div[@id='i8']//div[@class='AB7Lab Id5V1']")).click();
		
		//driver.switchTo().defaultContent();
		
		//Elementnotclickable Element intercepter exception
		
		WebElement rdButton=driver.findElement(By.xpath("//div[@id='i8']//div[@class='AB7Lab Id5V1']"));
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].click();", rdButton);
		
		
		//Assignment
		//switch to 5th frame
		//click on link
		//switch to innerframe
		//check logo present or not
		

	}

}
