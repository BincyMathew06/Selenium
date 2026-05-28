package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



//Session 33

//Assignment use url below   Pagination table   read the data select the check box ( count lis for count of pages)

//bootstrap table  div  role ="table "  columns and rows divs in orghrm page  click Admin


// driver.get("https://testautomationpractice.blogspot.com");

public class DynamicTablewithPagination {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(5));
		
		driver.get("https://demo.opencart.com/admin");
		driver.manage().window().maximize();
		
		WebElement id= driver.findElement(By.id("input-username"));
		
		 id.clear();
		 
		 id.sendKeys("demo");
		 
		 WebElement pwd=driver.findElement(By.name("password"));
		 
		 pwd.clear();
		//button[@type='submit']
		 pwd.sendKeys("demo");
		 
		 
		 //WebElement login =mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("///button[@type='submit']")));
		 
		 
		 driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		 
		 // find total no of pages . dynamic value  
		 
		 String s="Showing 1 to 10 of 19081 (1909 Pages)";
		 
		 String s1=s.substring(26, 30);
		 
		 System.out.println(s1);
		 
		 //how to get dynamic indexOf("P") also works  index of gives starting index of String
		 
		 int startingIndex=s.indexOf("(")+1;
		 System.out.println("startingIndex is" +startingIndex);
		 
		 int endingIndex=s.indexOf("Pages")-1;
		 
		 System.out.println("endingIndex is" +endingIndex);
		 
		 int totalPages=Integer.parseInt(s.substring(startingIndex,endingIndex));
		 
		 System.out.println("totalPages " +totalPages);
		 
		 //div[Contains(text(),'Pages')) .getText()
		 
		 //first page already displayed
		 
		 for (int p=1;p<=totalPages;p++)
			 
		 {
			 if(p>1) {
				 
				 //click on the pager
				 
				 //a[normalize-space()='p'
				 
				 //ul[@class='Pagination'//*[text()='"+p+"'
				 
				 //store in a webelent
				 
				 // find element . click()
				 
				 
			 }
			 
		
			 
			 //Reading data from particular page  Customer Name and Email
			 
			 // table/tbody/tr    rows  header removed
			 //.size()
			 int rows=4;
			 for (int r=1;r<=rows;r++)
				 
			 { 
				 //customername
				 
				 //tr[1]/td[2]
				 
				 //tr[2]/tr[2]
				 
				 //tr[3]/tr[2]
				 
				 //tr[r]/tr[2]
				 
				 
				 //email
				 
				 //tr[1]/td[3]
				//tr[2]/td[3]
				//tr[r]/td[3]
				 
                //status
				 
				 //tr[1]/td[5]
				//tr[2]/td[5]
				//tr[r]/td[5]
				 
				 
			 
			 }
		

		 }

	}

}
