package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webtable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com");
		
        driver.manage().window().maximize();
        
		JavascriptExecutor javascriptexecutor=(JavascriptExecutor)driver;
		
     //scrolldown by webelement  with out this also code will work
		
      		WebElement w= driver.findElement(By.xpath("//table[@name='BookTable']//tr[1]//th[1]"));
      		
      		javascriptexecutor.executeScript("arguments[0].scrollIntoView();",w);
        
        //Read data from specific data from the table
	     int  rows= driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
	     
	     int  columns= driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
	     
	     
	     String ele=driver.findElement(By.xpath("//table[@name='BookTable']//tr[6]/td[3]")).getText();
	     
	     System.out.println(ele);
	     
	  // if you want to print the header
		   
		   List<WebElement> values4= driver.findElements(By.xpath("//table[@name='BookTable']//tr[1]//th"));
		   
		   for(WebElement i: values4) {
		    	  
		    	  System.out.print(i.getText()+" ");
		   }
		   
		   System.out.println();
	     
	     
	     
	     
	     for(int r=2;r<=rows;r++) {
	    	 
	    	 for(int c=1;c<=columns;c++) {
	    		 
	    		String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td["+c+"]")).getText();
	    		
	    		System.out.print(value+ " ");
	    		
	    	 }
	    	 
	    	 System.out.println();
	     }

	}

}
