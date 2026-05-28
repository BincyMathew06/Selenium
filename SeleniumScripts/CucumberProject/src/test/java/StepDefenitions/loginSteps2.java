package StepDefenitions;


import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;


import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.LoginPage;

public class loginSteps2 extends BaseClass {
	
	public WebDriver driver;
	public LoginPage lp;
	
	@Before
	public void setup() throws IOException {
		
       logger=LogManager.getLogger(this.getClass());
		
		
		/*driver=new ChromeDriver();
		logger.info("launching url");*/
		
		
		//Reading config properties
		prop=new Properties();
		//FileInputStream fi=new FileInputStream("config.properties");
		FileReader file=new FileReader("/Users/bincymathew/eclipse-workspace/CucumberProject/src/test/resources/config.properties");
		prop.load(file);
		String br=prop.getProperty("browser");
		if(br.contentEquals("chrome")){
			driver=new ChromeDriver();
			logger.info("launching url");
		}
		
		else if(br.contentEquals("safari")){
			driver=new SafariDriver();
			logger.info("launching url");
		}
	}
	
	@Given("user launch chrome browser")
	public void user_launch_chrome_browser() {
		 
		lp=new LoginPage(driver);
	}

	@Given("user opens url {string}")
	public void user_opens_url(String url) throws InterruptedException {
		Thread.sleep(2000);
		driver.get(url);
		logger.info("opening  url");
	}

	@Given("user enters username as {string} and password as {string}")
	public void user_enters_username_as_and_password_as(String email, String pwd) throws InterruptedException {
		Thread.sleep(3000);
		lp.setUserName(email);
		lp.setPassword(pwd);
	    
	}
	
	@Then("click login")
	public void click_login() {
	    lp.clickLogin();
	}



	@Then("when user clicks on logout")
	public void when_user_clicks_on_logout() throws InterruptedException {
		
		Thread.sleep(5000);

		lp.clickLogout(); 
	}

	@Then("close browser")
	public void close_browser() {
		
		driver.quit();
	    
	}

}
