import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BankOfAmerica {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.bankofamerica.com/");
		
		driver.manage().window().maximize();
		
		//span[@class='Checking']
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		
		
		
		//span[@class='Checking']
		
		//class[contains(text(),'Checking')]
		
		
		List<WebElement> elements=driver.findElements(By.xpath("//span[contains(text(),'Checking')]"));
		
		for(WebElement e:elements) {
			
			e.click();
			
			System.out.println("clicked");
			break;
			
		}
		
		
		WebElement element=driver.findElement(By.xpath("//a[contains(text(),'Explore checking solutions')]"));
		
		element.click();
		
		//a[contains(text(),'Explore checking solutions')]
		//Thread.sleep(10000);
		
		//Alert alert=driver.switchTo().alert();
		
		//Alert alert1=wait.until(ExpectedConditions.alertIsPresent());
		

		System.out.println("Testing");
		
		
		
	//WebElement elements2=driver.findElement(By.xpath("//a[@id='open-now-advrelation']"));
		
		//elements2.click();
		
		
		
		List<WebElement> elements1=driver.findElements(By.xpath("//input[@data-required-error-message='Please enter a valid zip']"));
		
		
		
for(int i=0;i<elements1.size();i++) {
	
	System.out.println(elements1.size());
	
	if(i==1) {
			
		elements1.get(i).click();
		elements1.get(i).sendKeys("98101");
			
			System.out.println("clicked");
			break;
			
		}
}

List<WebElement> elements2=driver.findElements(By.xpath("//button[contains(text(),'Go')]"));

for(int i=0;i<elements2.size();i++) {
	
	System.out.println(elements2.size());
	
	if(i==2) {
			
		elements2.get(i).click();
		System.out.println("clicked");
			break;
			
		}
}

WebElement elements3=driver.findElement(By.xpath("//a[@id='open-now-advplus-small']"));

List<WebElement> elements4=driver.findElements(By.xpath("//a[@href='/upac/#/get-started/?productCode=FSDPDD00P0HDKJ0N41']"));
//a[@href='/upac/#/get-started/?productCode=FSDPDD00P0HDKJ0N41']

for(int i=0;i<elements2.size();i++) {
	
	System.out.println(elements2.size());
	
	if(i==1) {
			
		elements4.get(i).click();
		System.out.println("clicked");
			break;
			
		}
}
//elements4.click();

//button[contains(text(),'Go')]
		
	/*	Alert alert=wait.until(ExpectedConditions.alertIsPresent());
		
		System.out.println("Test");
		
		//alert1.accept();
		System.out.println("clicked");
		String s="98101";
		
		alert.sendKeys(s);
		System.out.println("clicked");
		
		System.out.println(alert.getText());	
		
*/
		
		/*WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent()); // Wait for the alert
		Alert alert = driver.switchTo().alert(); // Switch to the alert
		System.out.println(alert.getText()); // Print alert text
		alert.accept();*/
		

	}

}
