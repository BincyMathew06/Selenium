package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.awt.Color;

public class Att2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://att.com");
		
		driver.manage().window().maximize();
		
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(3000));
		
		//WebElement connections=driver.findElement(By.xpath("//h1[text()='Great connections start here']"));
		
		//WebElement element = driver.findElement(By.xpath("//h1[@class='mar-b-xs heading-xxl color-att-blue']")); // Replace with actual selector
		//WebElement element = driver.findElement(By.cssSelector(".mar-b-xs")); //works fine
		WebElement element = driver.findElement(By.cssSelector(".mar-b-xs.heading-xxl.color-att-blue")); 
		String color = element.getCssValue("color"); // or "background-color"
		System.out.println("Color: " + color);  //Color: rgba(0, 159, 219, 1)

		//*[@id="__next"]/div[1]/div[3]/div/div[3]/div[1]/div/h1
		
		
		

    /*   // this is not working
		String rgba = element.getCssValue("color");
		Color color1 = Color.decode(rgba);
		//String hex = String.format("#%02x%02x%02x", color1.getRed(), color1.getGreen(), color1.getBlue());
		String hex = String.format("#%02x%02x%02x", color1.getRed(), color1.getGreen(), color1.getBlue());

		System.out.println("HEX Color: " + hex);*/
		
		
		WebElement textElement = driver.findElement(By.cssSelector("h1")); // or any text element
		System.out.println("Font Family: " + textElement.getCssValue("font-family"));
		System.out.println("Font Size: " + textElement.getCssValue("font-size"));
		System.out.println("Letter Spacing: " + textElement.getCssValue("letter-spacing"));
		System.out.println("Line Height: " + textElement.getCssValue("line-height"));
		
		// check whether text is readable
		//check for gramatical mistake
		// check the alignment of the text left aligned or not
		
		//verify font size , color and family
		// text overlapping with any element
		// text going outside the page
		// verify the layout
		//page heading and text distiquished properly
		
		

		//You can compare the actual values with expected design spec.


		WebElement logo = driver.findElement(By.cssSelector("img.att-logo"));
		String src = logo.getAttribute("src");
		System.out.println("Logo src: " + src);
		Assert.assertTrue(src.contains("att-logo.png"));

		String altText = logo.getAttribute("alt");
		Assert.assertEquals(altText, "AT&T Logo");

		//*[@id="z1_left_zone"]/att-gnav-home-button/div/a/i/svg

	}

}
