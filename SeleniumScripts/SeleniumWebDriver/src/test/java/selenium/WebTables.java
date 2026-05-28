package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


// Assignment blazedemo.com select citys   lowest price in the table  click on choose flight  validate text Thank you


public class WebTables {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
	
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
	
		driver.get("https://testautomationpractice.blogspot.com");
		
		driver.manage().window().maximize();
		
		// Scrolling
		
		JavascriptExecutor javascriptexecutor=(JavascriptExecutor)driver;
		javascriptexecutor.executeScript("window.scrollBy(0,2000)");
		
		Thread.sleep(5000);
		
		javascriptexecutor.executeScript("window.scrollBy(0,-2000)");
		
		Thread.sleep(5000);
		
		
		//scrolldown by webelement
		
		WebElement w= driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]"));
		
		javascriptexecutor.executeScript("arguments[0].scrollIntoView();",w);
		
		
	      
	    //find total number of rows
		
		// if multiple tables use this
	      
	      int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
	      
	     
	      
	      System.out.println(rows);  //7
	      
	      //if only one table use this
           int rows1 = driver.findElements(By.tagName("tr")).size();   
	      
	      System.out.println(rows1);  //14
	      
	   // if multiple tables use this

	      int columns = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
	      
	      System.out.println("columns" +columns);  //7
	      
	    //if only one table use this
          int column1 = driver.findElements(By.tagName("th")).size();   
	      
	      System.out.println(column1); 
	      
	      
	      //Read data from specific data from the table
	     List<WebElement>  values= driver.findElements(By.xpath("//table[@name='BookTable']//tr//td"));
	      
	      int size=values.size();
	      
	      for(WebElement i: values) {
	    	  
	    	  //System.out.print(i.getText()+"\t");
	    	  
	    	  if (i.getText().equals("Master In Selenium")) {
	    		  
	    		  System.out.println("found");
	    	  }
	    	  
	    	  
	    	  
	      }
	      
	      String values1= driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
	      
	      System.out.println(values1);
	      
	      
          String values2= driver.findElement(By.xpath("//table[@name='BookTable']//tr[4]//td[3]")).getText();
	      
	      System.out.println(values2);
	    	  //exclude r=1  because of header
	    	  
	   for(int r=2;r<=rows;r++) {
		   
		   for(int c=1;c<=columns;c++) {
			   
			   String values3= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
			  
			   System.out.print(values3+"\t");
			   
		   }
		   
		   System.out.println();
	   }
		
// if you want to print the header
	   
	   List<WebElement> values4= driver.findElements(By.xpath("//table[@name='BookTable']//tr[1]//th"));
	   
	   for(WebElement i: values4) {
	    	  
	    	  System.out.print(i.getText()+"\t");
	   }
	   
	   System.out.println();
	   
	   // Print the Name bookName for Author Mukesh
	   
	   for(int r=2;r<=rows;r++) {
		   
		   WebElement AuthorNames= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]"));
		   
		   String AuthorNamesText=AuthorNames.getText();
		   
		   if (AuthorNamesText.equals("Mukesh")) {
			   
			   
			   WebElement bookName= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]"));
			   
			   String bookNameText=bookName.getText();
			   
			   System.out.println(bookNameText +"\t" + AuthorNamesText);
			   
		   }
		   
	   }
	   
	  //Print the Prices and find the total
	   int total = 0;
	   
	   for(int r=2;r<=rows;r++) {
		   WebElement price= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")); 
		   
		   String priceText=price.getText();
		   
		
		   total=total+Integer.parseInt(priceText);
		  
	   }
	   
	   System.out.println("Total Price "+total);
	   	   
	driver.close();   
	   
	}

}
