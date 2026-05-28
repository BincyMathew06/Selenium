package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class WebTable1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriver driver=new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
        driver.manage().window().maximize();
        
        JavascriptExecutor javascriptexecutor=(JavascriptExecutor)driver;
        WebElement table= driver.findElement(By.xpath("//table[@name='courses']"));
        
        javascriptexecutor.executeScript("arguments[0].scrollIntoView();",table);
        
        int rows =table.findElements(By.tagName("tr")).size();
        
        int cols =table.findElements(By.tagName("th")).size();
        
        
        for (int i=1; i<=1;i++)
        {
        	
        	for (int j=1; j<=cols;j++)
        	{
        		
        		System.out.print(driver.findElement(By.xpath("//table[@name='courses']//tr["+i+"]//th["+j+"]")).getText() + " ");
        	}
        	
        }
        
        System.out.println();
        
        for (int i=2; i<=rows;i++)
        {
        	
        	for (int j=1; j<=cols;j++)
        	{
        		System.out.print(driver.findElement(By.xpath("//table[@name='courses']//tr["+i+"]//td["+j+"]")).getText() + " ");
        	}
        	 System.out.println();
        }

	}

}
