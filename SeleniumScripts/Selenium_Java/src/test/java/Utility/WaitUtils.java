package Utility;

	import org.openqa.selenium.*;
	import org.openqa.selenium.support.ui.*;
	import java.time.Duration;

	public class WaitUtils {
	    private WebDriver driver;
	    private WebDriverWait wait;

	    public WaitUtils(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    // Wait for element to be visible
	    public WebElement waitForVisibility(WebElement element) {
	        return wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    // Wait for element to be clickable
	    public WebElement waitForClickability(WebElement element) {
	        return wait.until(ExpectedConditions.elementToBeClickable(element));
	    }

	    // Wait for presence of element in DOM
	    public WebElement waitForPresence(By locator) {
	        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	    }

	    // Wait for an element to disappear (useful for loaders/spinners)
	    public boolean waitForInvisibility(WebElement element) {
	        return wait.until(ExpectedConditions.invisibilityOf(element));
	    }

	    // Wait for the page to fully load
	    public void waitForPageLoad() {
	        new WebDriverWait(driver, Duration.ofSeconds(15)).until(
	            webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete")
	        );
	    }

	    // Handle stale element exception by retrying
	    public WebElement waitForRefreshedElement(By locator) {
	        return wait.until(ExpectedConditions.refreshed(ExpectedConditions.presenceOfElementLocated(locator)));
	    }

	    // Fluent wait example for handling dynamically loaded elements
	    public WebElement waitForElementWithFluentWait(WebElement element) {
	        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
	            .withTimeout(Duration.ofSeconds(15))
	            .pollingEvery(Duration.ofSeconds(2))
	            .ignoring(NoSuchElementException.class)
	            .ignoring(StaleElementReferenceException.class);
	        return fluentWait.until(ExpectedConditions.visibilityOf(element));
	    }
	}



