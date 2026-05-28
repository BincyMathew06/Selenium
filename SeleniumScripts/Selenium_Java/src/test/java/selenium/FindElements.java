package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElements {
	
	public static void main(String[] args) {
	
	WebDriver driver =new ChromeDriver();
	
	driver.get("http://www.amazon.in");
	
	driver.manage().window().maximize();
	
	//findElement()  single webelement
	
	WebElement searchStore =driver.findElement(By.xpath("//a[@id='nav-link-accountList']"));
	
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
