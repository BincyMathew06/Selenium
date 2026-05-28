package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class ConditionalMethods {

	public static void main(String[] args) {
		

	WebDriver driver=new ChromeDriver();
	//driver.get("https://amazon.in");
	driver.get("https://demo.nopcommerce.com/register");
	driver.manage().window().maximize();  //maximize the driver window
	
	WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
	
	boolean status =driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
	
	System.out.println("Displayed Status"+status);
	
	//isEnabled  for input box , dropbox , radio button,checkbox  element is operational or not
	
	boolean enabled =driver.findElement(By.xpath(" //input[@id='small-searchterms']")).isEnabled();
	System.out.println("Enabled Status"+enabled);
	
	boolean enabled1 =driver.findElement(By.xpath(" //input[@id='gender-male']")).isEnabled();
	System.out.println("Enabled1 Status"+enabled1);
	
	
	// isSelected()  check boxes or radio button
	
	WebElement male =driver.findElement(By.xpath(" //input[@id='gender-male']"));
	WebElement female  =driver.findElement(By.xpath(" //input[@id='gender-female']"));
	
	boolean selected =driver.findElement(By.xpath(" //input[@id='gender-male']")).isSelected();
	boolean selected1 =driver.findElement(By.xpath(" //input[@id='gender-female']")).isSelected();
	
	System.out.println("before selection"+selected);
	System.out.println("before selection"+selected1);
	
	male.click();
	female.click();
	// only one can be selected at a time
	
	boolean selected2 =driver.findElement(By.xpath(" //input[@id='gender-male']")).isSelected();
	boolean selected3 =driver.findElement(By.xpath(" //input[@id='gender-female']")).isSelected();
	
	System.out.println("After selection"+selected2);
	System.out.println("After selection"+selected3);
	
	//checkbox
	
	WebElement news =driver.findElement(By.xpath("//input[@id='Newsletter']"));
	
	//scroll();
	
	news.click();
	
	System.out.println(news.isSelected());
	
	
	
	
	}

}
