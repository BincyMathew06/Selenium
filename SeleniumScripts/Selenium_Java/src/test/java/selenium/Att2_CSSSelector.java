package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Att2_CSSSelector {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://att.com");
		
		driver.manage().window().maximize();
		
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(5000));
		
		
		
		//WebElement css1 =driver.findElement(By.cssSelector("a#button-\\:r1\\:"));
		//WebElement css1=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[id='button-:r1:']")));
		
		WebElement css1=driver.findElement(By.cssSelector("a.btn-primary "));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		System.out.println("3");
		
		js.executeScript("arguments[0].click();",css1);
		
		//css1.click();
		
		System.out.println("1");
		Thread.sleep(2000);
		WebElement css2=driver.findElement(By.cssSelector("button#Continue-btn-7107"));
		
		js.executeScript("arguments[0].click();",css2);
		
		System.out.println("2");
		Thread.sleep(3000);
		//WebElement css3=driver.findElement(By.cssSelector("div.type-base font-regular line-h-normal color-gray-700 rte-styles"));
		
		// if space remove
		
		WebElement css3=driver.findElement(By.cssSelector("div[aria-label='Add a line'] div[class='type-base font-regular line-h-normal color-gray-700 rte-styles']"));
		
		WebElement css4=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div[aria-label='Add a line'] div[class='type-base font-regular line-h-normal color-gray-700 rte-styles']")));
		js.executeScript("arguments[0].click();",css4);
		
		Actions a =new Actions(driver);
		
		a.doubleClick(css4);

		
		System.out.println("4");
		
		Thread.sleep(3);
		//WebElement close=driver.findElement(By.xpath("//img[@alt='Close chat']"));
		
		//a.doubleClick(css4);
		
		/*WebElement internetFair=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='btn-primary ' and @aria-label='Order AT&T Internet Air']")));
		System.out.println("2");
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		System.out.println("3");
		
		js.executeScript("arguments[0].click();",internetFair);
		
		System.out.println("4");
		
     
        WebElement connections1=driver.findElement(By.xpath("//h1[text()='Home internet with our reliable 5G network']"));
        
        System.out.println(connections1.isDisplayed());
        
        System.out.println("5");
        Thread.sleep(3000);
        
        WebElement button2= driver.findElement(By.xpath("//a[@id='heroPanel-Shop-AT-T-Internet-Air-lnk-2452'][@aria-label='Order AT&T Internet Air']"));
        
        button2.click();
        System.out.println("6");
        
        WebElement input=driver.findElement(By.xpath("//input[@id='input-addressInput' and @aria-label='addressInput']"));
        input.sendKeys("12345 Main St Apt A ,Winter Park, FL 32792");
        
        
        WebElement checkbox=driver.findElement(By.xpath("//input[@id='checkbox-:r0:']"));
        
        checkbox.click();
        
        System.out.println(checkbox.isSelected());
        WebElement button3=driver.findElement(By.xpath("//button[@id='Check-availability-btn-7107']"));
        
        button3.click();*/
      
   
		

	}

}
