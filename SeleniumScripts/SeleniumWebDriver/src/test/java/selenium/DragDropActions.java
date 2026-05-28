package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;



public class DragDropActions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("http://dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		
		System.out.println("ho");
		
		driver.manage().window().maximize();
		
		WebElement field1= driver.findElement(By.id("box6"));
		WebElement field2= driver.findElement(By.id("box106"));
		
		WebElement field3= driver.findElement(By.id("box3"));
		WebElement field4= driver.findElement(By.id("box103"));
		
		
		Actions act=new Actions(driver);
		
		act.dragAndDrop(field1, field2).perform();
		act.dragAndDrop(field3, field4).perform();
		
		
		
		
		driver.close();

	}

}
