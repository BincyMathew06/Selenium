package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ShadowDOM {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
//Command+Shift+o
		
//remove unused import Command+Shift+o
		
		ChromeOptions cp=new ChromeOptions();
		cp.addArguments("--start-maximized");
		WebDriver driver=new ChromeDriver(cp);
		
		driver.get("https://jatin99.github.io/ShadowDomAssignment/");
		//driver.manage().window().maximize();
		
		//driver is a object reference variable (non primitive variable)
		
		//WebDriver is an interface  
		//new -> object is getting created in heap memory
		
		By inputTextBoxLocator=By.cssSelector("input#email");
		
		//By is an abstrct class  it has methods for all 8 locators
		
		WebElement inputTextBox=driver.findElement(inputTextBoxLocator);
		
		inputTextBox.sendKeys("Hello");	
		
		//class is .
		
		By divHeaderLocator=By.cssSelector("div.header");
		WebElement divHeader= driver.findElement(divHeaderLocator);
		
		System.out.println(divHeader.getText());
		
		By usernameLocator=By.cssSelector("input[name='username']");
		
        WebElement username= driver.findElement(usernameLocator);

		username.clear();
		username.sendKeys("Hello123");
		
		
By buttonLocator=By.cssSelector("button[type='submit']");
		
        WebElement button= driver.findElement(buttonLocator);

        button.click();
	
		
By combinedclassLocator=By.cssSelector("div.main.header");
		
        WebElement combinedclass= driver.findElement(combinedclassLocator);
        
        System.out.println(combinedclass.getText());
        
        
        
By ItemOneLocator=By.cssSelector("ul>li");
		
        WebElement itemOne= driver.findElement(ItemOneLocator);
        
        System.out.println(itemOne.getText());
        
       List<WebElement> liList= driver.findElements(ItemOneLocator);
       
       System.out.println(liList.size());
       
       
       
       By ItemThreeLocator=By.cssSelector("ul>li:nth-child(3)");
       WebElement itemThree= driver.findElement(ItemThreeLocator);
       
       System.out.println(itemThree.getText());
       
       //nested span  span under div 
       
       
       
       By nestedspanLocator=By.cssSelector("div>span");
       WebElement nestedspan= driver.findElement(nestedspanLocator);
       
       System.out.println(nestedspan.getText());
       
       //checkbox
       
       
       
       By checkboxLocator=By.cssSelector("input:checked");
       WebElement checkbox= driver.findElement(checkboxLocator);
       
       System.out.println(checkbox.isSelected());
       
       //a[contains(@href,'login')]
       
       
      
       
    By linkLocator=By.cssSelector(" a[href*='login']");
    WebElement link= driver.findElement(linkLocator);
    //link.click();
    
    //starts with ^
    
    
    
    By startwithLocator=By.cssSelector("input[placeholder^='Enter']");
    WebElement startwith= driver.findElement(startwithLocator);
    
    startwith.sendKeys("HelloWorld");
    
    //endswith $
    
    By endswithLocator=By.cssSelector("input[placeholder$='email']");
    WebElement endswith= driver.findElement(endswithLocator);
    
    endswith.sendKeys("HelloWorld333");
    
    By mycomponentLocator=By.xpath("//my-component");
    WebElement mycomponent= driver.findElement(mycomponentLocator);
    
    //SearchContext  super interface in selenium  parent interface
    //it contains findEleemnt and FindElements
    //webDriver extends SearchContext
    
   SearchContext mycomponentShadowLocator= mycomponent.getShadowRoot();  
   
   // We can only use shadowdom
   By ShadowDivLocator=By.cssSelector("div.header");
   
   WebElement shadowDiv=mycomponentShadowLocator.findElement(ShadowDivLocator);
   System.out.println(shadowDiv.getText());
    
	}

}
