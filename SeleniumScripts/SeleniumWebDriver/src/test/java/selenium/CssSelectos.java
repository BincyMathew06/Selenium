package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class CssSelectos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
/* tag and Id    tagname#id
 * tag and class name  tagname.classname
 * tag and attribute   tagname[attribute="value"]
 * tag class and attribute tagname.classname [attribute="value"]
 * 
 */
//ctrl shift o  to import packages
		
	
	WebDriver driver=new ChromeDriver();
	//driver.get("https://amazon.in");
	driver.get("https://demo.nopcommerce.com");
	driver.manage().window().maximize();  //maximize the driver window
	
	//tag and Id    tagname#id   #id
	driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T");
	
	driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("Shirts");
	
	//tag and class name  tagname.classname
	
	
	// search-box-text ui-autocomplete-input  remove space  input.search-box-text   important
	
	driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Bags");
	driver.findElement(By.cssSelector(".search-box-text")).sendKeys("Bags");
	
	//tag and attribute   tagname[attribute="value"]
	
	driver.findElement(By.cssSelector("input[name='q']")).sendKeys("purse");
	
	driver.findElement(By.cssSelector("[name='q']")).sendKeys("watch");
	
	driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("jacket");
	
	// tag class and attribute tagname.classname [attribute='value']
			 
	driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("purse");
 
	}

}
