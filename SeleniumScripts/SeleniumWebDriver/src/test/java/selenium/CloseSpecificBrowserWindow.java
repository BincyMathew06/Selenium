package selenium;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class CloseSpecificBrowserWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

				WebDriver driver=new ChromeDriver();
				
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
				
				
				driver.get("https://opensource-demo.orangehrmlive.com/");
				
				driver.manage().window().maximize();
				
				driver.findElement(By.partialLinkText("OrangeHRM")).click();
				
				Set<String> windowIds=driver.getWindowHandles();
				System.out.println(windowIds);
				
				
				for (String WindId:windowIds) {
					
					String title=driver.switchTo().window(WindId).getTitle();
					
					System.out.println(title);
					
					if(title.equals("OrangeHRM") || title.contentEquals("Human Resources Management Software | OrangeHRM")) {
						
						driver.close();
					}
					
				}

		         
			}

		


	}


