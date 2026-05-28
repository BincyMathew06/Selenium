package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class FileUpload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		
		driver.manage().window().maximize();
		
		//single file upload  (type of the input element has to be file)
		
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("File Location C://");
		
		if(driver.findElement(By.xpath("")).getText().equals("Blank1.txt"))
		{
			System.out.println("FIle uploaded successfully");
			
		}
		else
		{
			
			System.out.println("File upload fialed");
		}
		
		
		// to upload multiple files
		
		String file1 ="C://Desktop/Blank.txt";
		
		String file2 ="C://Desktop/Blank1.txt";
		
		driver.findElement(By.xpath("//input[@id='filesToUpload'")).sendKeys(file1+"\n"+file2);
		
		// 2 files get uploaded
		
		//find xpath to count the number of file
		
		int noOfFiles=driver.findElements(By.xpath("//ul[@id='filesList']//li")).size();
		
		
		if(noOfFiles==2)
		{
			System.out.println("All files uploaded successfully");
			
		}
		else
		{
			
			System.out.println("Files upload fialed");
		}
		
		
		//Verify no of files
		
		if (driver.findElement(By.xpath("//ul[@id='filesList']//li[1]")).getText().equals("Blank.txt")
				
				&& driver.findElement(By.xpath("//ul[@id='filesList']//li[2]")).getText().equals("Blank1.txt"))
			
		{
			
			System.out.println("All files uploaded successfully");
		}

	}

}
