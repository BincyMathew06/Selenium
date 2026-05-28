package SeleniumMaven.SeleniumMaven;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class findWebElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Launch Browser
		
        WebDriverManager.chromedriver().setup();
		
		WebDriver driver =new ChromeDriver();
		
		driver.get("http://www.amazon.in");
		
		String a= "//a[@id='nav-link-accountList']";
		
		//findElement()  single webelement
		
		WebElement searchStore =driver.findElement(By.xpath("//a[@id='nav-link-accountList']"));
		
		System.out.println(searchStore.getText());
		
		WebElement footer =driver.findElement(By.xpath("//div[@class='navFooterColHead']"));
		
	    System.out.println(footer.getText());
	    
	    //xpath no element  find elemwnts gives error
	    
		//WebElement footer3 =driver.findElement(By.xpath("//div[@class='navFooterColHeads']"));
		
		//findElements
	    
	    //multiple elements
		
		List<WebElement> footer2 =driver.findElements(By.xpath("//div[@class='navFooterColHead']"));
		System.out.println(footer2.size());
			
		for(WebElement e:footer2) {
			
			System.out.println(e.getText());
		}
		
		//single web elements
		
		List<WebElement> footer4 =driver.findElements(By.xpath("//input[@id='twotabsearchtextbox']"));
		System.out.println(footer4.size());
		
		
		
		//xpath no element  find elemwnts gives no error  Size is 0
	    List<WebElement> Footer1 =driver.findElements(By.xpath("//div[@class='navFooterColHeads']"));

	    System.out.println(Footer1.size());
		

	}

}
