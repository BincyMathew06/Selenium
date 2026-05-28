package Utility;



import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.google.common.base.Function;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

//import gov.seattle.itd.automation.utilities.Utilities;
//import gov.seattle.itd.base.ServiceHooksBase;

public class AllMethods {

	//public static void main(String[] args) {
		// TODO Auto-generated method stub
	

			private WebDriver driver;
			private WebDriverWait wait;
			private FluentWait<WebElement> fWait;
			private JavascriptExecutor js;
			private int pollTime;
			private int timeOut;
			private final Logger logger = LogManager.getLogger(AllMethods.class);

			private static final String URL_REGEX = "^(https?)://[-a-zA-Z0-9+&@#/%?=~_|!:,.;]*[-a-zA-Z0-9+&@#/%=~_|]";
			private static final Pattern URL_PATTERN = Pattern.compile(URL_REGEX);

			public AllMethods(final WebDriver driver, final WebDriverWait webDriverWait) {
				this.driver = driver;
				this.wait = webDriverWait;
				this.js = (JavascriptExecutor) driver;
			}

			public AllMethods(final WebDriver driver, int pollTime, int timeOut) throws IOException {
				this.driver = driver;
				this.pollTime = pollTime;
				this.timeOut = timeOut;
			}

			public void click(WebElement element) {
				StringBuilder sbWebElement = new StringBuilder();

				try {
					waitForElement(element);
					sbWebElement.append(element.toString());
					logger.debug("Waiting for element '" + sbWebElement.toString() + "' to be clickable");
					wait.until(ExpectedConditions.elementToBeClickable(element));
					logger.debug("Element " + sbWebElement.toString() + " is clickable");
					logger.debug("Attempting click on element '" + sbWebElement.toString() + '"');
					element.click();
					utilities.reportInfo("Click on element '" + sbWebElement.toString() + "' successful");
					logger.debug("Click on element '" + sbWebElement.toString() + "' successful");
					utilities.implicitWait(30);
				} catch (Exception e) {
					if (sbWebElement.length() == 0) {
						sbWebElement.append(element.toString());
					}
					e.printStackTrace();
					logger.debug("element '" + sbWebElement.toString() + "' could not be clicked");
					utilities.reportFail("element '" + sbWebElement.toString() + "' could not be clicked");
					Assert.fail("element '" + sbWebElement.toString() + "' could not be clicked");
				}
			}

			public void clickAndVerifyPageTitle(WebElement element, String title, int tries) {
				int attempts = 0;
				while (attempts < tries) {
					utilities.implicitWait(100);
					if (driver.getTitle().contains(title)) {
						break;
					}
					if (!driver.getTitle().contains(title)) {
						click(element);
					}
					attempts++;
				}
			}

			public String getPageTitle() {
				return driver.getTitle();
			}

			public void clickAndVerifyPageTitleDoesNotContain(WebElement element, String title, int tries) {
				int attempts = 0;
				while (attempts < tries) {
					if (!driver.getTitle().contains(title)) {
						break;
					}
					if (driver.getTitle().contains(title)) {
						click(element);
					}
					utilities.implicitWait(100);
					attempts++;
				}
			}

			public boolean clickOnElement(WebElement element, String message) {
				try {
					wait.until(ExpectedConditions.elementToBeClickable(element));
					jsClick(element);
					logger.debug("\n " + message + " " + element + " was successful");
					return true;
				} catch (Exception e) {
					logger.debug("\n " + message + " " + element + " failed" + e.getMessage());
					Assert.fail("\n Failed to click on the " + element + " web element \n");
				}
				return false;
			}

			public boolean isClickable(WebElement element) {
				try {
					wait.until(ExpectedConditions.elementToBeClickable(element));
					return true;
				} catch (Exception e) {
					e.printStackTrace();
					utilities.reportFail("element '" + element + "' is not clickable");
					Assert.fail("element '" + element + "' is not clickable");
				}
				return false;

			}

			public void doubleClick(WebElement element) {
				try {
					Actions action = new Actions(this.driver);
					action.moveToElement(element).doubleClick(element).build().perform();
					utilities.reportInfo("clicked on '" + element + "'");
				} catch (Exception e) {
					e.printStackTrace();
					utilities.reportFail("element '" + element + "' is not displayed");
					Assert.fail("element '" + element + "' is not displayed");
				}
			}

			public void scroll(int pixels) {
				utilities.implicitWait(1000);
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("window.scrollTo(0," + pixels + ");");
				utilities.implicitWait(1000);
			}

			public void scroll(WebElement element) {
				try {
					js.executeScript("arguments[0].scrollIntoView();", element);
					utilities.implicitWait(50);
				} catch (Exception e) {
					Assert.fail("Exception has occured while scrolling to the element " + e.getMessage());
				}
			}

			public void scrollBy(int pixels) {
				try {
					String command = String.format("window.scrollBy(0,%d);", pixels);
					js.executeScript(command, "");
				} catch (Exception e) {
					Assert.fail("Exception has occured while scrolling by pixels" + e.getMessage());
				}
			}

			public void adjustedScroll(WebElement element, int pixelAdjustmentToEnsureElementIsVisible, int delay) {
				logger.debug("Start adjustedScroll");
				scroll(element);
				utilities.implicitWait(50);
				scrollBy(pixelAdjustmentToEnsureElementIsVisible);
				String driverInstance = getWebDriver().toString();

				// Internet Explorer does not need a delay to find the element
				if (driverInstance.contains("Explorer")) {
					String template = "calling wait(element) driverInstance %s";
					String msg = String.format(template, driverInstance);
					logger.debug(msg);
					waitForElement(element);
				}
				// Chrome uses a delay instead of a wait(element) because otherwise a
				// java.lang.AssertionError occurs with message "no such element: Unable to locate element" 
				// when looking for the xpath
				//
				// Firefox uses a delay instead of a wait(element) because otherwise a
				// org.openqa.selenium.ElementClickInterceptedException may occur with message
				// "Element ... is not clickable at point ... because another element ...
				// obscures it". 
				//
				// These problems are seen in the AngularJS StarterKit tests.
				else {
					String template = "calling Utilities.implicitWait(%d) for driverInstance %s";
					String msg = String.format(template, delay, driverInstance);
					logger.info(msg);
					utilities.implicitWait(delay);
				}
				logger.debug("Finish adjustedScroll");
			}

			public void adjustedScroll(WebElement element, int pixelAdjustmentToEnsureElementIsVisible) {
				adjustedScroll(element, pixelAdjustmentToEnsureElementIsVisible, 50);
			}

			public void jsClick(WebElement element) {
				try {
					wait.until(ExpectedConditions.elementToBeClickable(element));
					JavascriptExecutor js = (JavascriptExecutor) this.driver;
					js.executeScript("arguments[0].click();", element);
					logger.debug("\n Clicked on " + element + " element");
				} catch (Exception e) {
					logger.info("\n Failed to click on " + element + " element");
					e.printStackTrace();
				}
			}

			public boolean isClicked(WebElement element) {
				try {
					jsClick(element);
					return true;
				} catch (Exception e) {
					Assert.fail("\n Failed to click on " + element + " element ", e);
				}
				return false;
			}

			public void sendKeys(WebElement element, String value) {
				sendKeys(element, value, false);
			}

			public void sendKeys(WebElement element, String value, boolean clickElement) {
				waitForElement(element);
				logger.debug("Writing value '" + value + "' to element '" + element + "'");
				clear(element);
				if (clickElement) {
					click(element);
					utilities.implicitWait(100);
				}
				element.sendKeys(value);
				utilities.implicitWait(100);
				logger.debug("'" + value + "' was sent to '" + element + "'");
				utilities.reportInfo("'" + value + "' was sent to '" + element + "'");
				String sentValue = element.getAttribute("value");
				if (sentValue != null) {
					if (!sentValue.equals(value)) {
						logger.debug("Attempted to enter '" + value + "' but instead entered '" + sentValue + '"');
						utilities.reportFail("Attempted to enter '" + value + "' but instead entered '" + sentValue + '"');
						Assert.fail("Attempted to enter '" + value + "' but instead entered '" + sentValue + '"');
					}
				} else {
					String sentText = element.getText();
					if (!sentText.equals(value)) {
						logger.debug("Attempted to enter '" + value + "' but instead entered '" + sentText + '"');
						utilities.reportFail("Attempted to enter '" + value + "' but instead entered '" + sentText + '"');
						Assert.fail("Attempted to enter '" + value + "' but instead entered '" + sentText + '"');
					}
				}
			}

			public void sendKeysToFileInput(WebElement element, String value) {
				waitForElement(element);
				logger.debug("Writing value + '" + value + "' + to element '" + element + '"');
				element.clear();
				element.sendKeys(value);
			}

			public void jsSendKeys(WebElement element, String value) {
				waitForElement(element);
				JavascriptExecutor js = (JavascriptExecutor) this.driver;

				js.executeScript("arguments[0].setAttribute('value','" + value + "')", element);
				if (!element.getAttribute("value").equals(value)) {
					js.executeScript("arguments[0].innerText=arguments[1];", element, value);
				}
				if (!element.getAttribute("value").equals(value)) {
					Assert.fail("Unable to perform a JsSendKeys");
				}
			}

			public void sendKeys_NonChar(WebElement element, Keys key) {
				element.sendKeys(key);
			}

			public void sendKeyRepeat(WebElement element, Keys key, int count, int waitTime) {
				for(int i=1; i<=count; i++) {
					sendKeys(element, key);
					utilities.implicitWait(waitTime);
				}
			}
			
			public boolean selectTextInDropdown(WebElement element, String value) {
				try {
					Select dropdown = getSelectElement(element);
					dropdown.selectByVisibleText(value);
					logger.debug("'" + value + "' was selected on dropdown '" + element + "'");
					return true;
				} catch (Exception e) {
					logger.debug("Exception", e);
					Assert.fail("'" + value + "' was not found on dropdown '" + element + "'");
				}
				return false;
			}

			public Select getSelectElement(WebElement element) {
				waitForElement(element);
				Select dropdown = new Select(element);
				return dropdown;
			}

			public boolean trySelector(String selector) {
				try {
					driver.findElement(By.xpath(selector));
					logger.debug("Valid selector found - " + selector);
					return true;
				} catch (Exception e) {
					return false;
				}
			}

			public String getSelectedValueInDropdown(WebElement element) {
				String value = "value not retrieved";

				try {
					waitForElement(element);
					logger.debug("Getting value from element '" + element + '"');
					Select dropdown = new Select(element);
					value = dropdown.getFirstSelectedOption().getText();
					logger.debug("'" + value + "' was retreived '" + element + "'");
					utilities.reportInfo("'" + value + "' was retreived '" + element + "'");
					return value;
				} catch (Exception e) {
					logger.debug("element '" + element + "' is not displayed");
					utilities.reportFail("element '" + element + "' is not displayed");
					Assert.fail("element '" + element + "' is not displayed");
					e.printStackTrace();
				}
				return value;
			}

			public void setWait(int wait) {
				this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(wait));
			}

			public String windowHandle() {
				String handle = null;
				try {
					handle = driver.getWindowHandle();
					Set<String> handles = driver.getWindowHandles();
					Iterator<String> i = handles.iterator();
					while (i.hasNext()) {
						driver.switchTo().window(i.next());
					}
					Thread.sleep(5000);
				} catch (Exception e) {
					e.printStackTrace();
				}
				return handle;
			}

			public void switchToParentWindow() {
				logger.info("Switching to main window..");
				Set<String> handles = driver.getWindowHandles();
				String secondwinHandle = this.driver.getWindowHandle();
				handles.remove(secondwinHandle);
				driver.close(); // Closing the child window and then moving to parent window
				String winHandle = handles.iterator().next();
				if (winHandle != secondwinHandle) {
					String firstWinHandle = winHandle;
					this.driver.switchTo().window(firstWinHandle);
				}
			}

			public void switchToSecondWindow(String firstWinHandle) throws InterruptedException {
				wait.until(ExpectedConditions.numberOfWindowsToBe(2));
				Set<String> handles = driver.getWindowHandles();
				handles.remove(firstWinHandle);
				String winHandle = handles.iterator().next();
				if (winHandle != firstWinHandle) {
					String secondWinHandle = winHandle;
					driver.switchTo().window(secondWinHandle);
					utilities.implicitWait(2000);
				}
			}

			public void switchToSpecificWindow(String strWindowTitle) {
				Set<String> windows = driver.getWindowHandles();
				for (String string : windows) {
					driver.switchTo().window(string);
					if (driver.getTitle().contains(strWindowTitle.trim())) {
						break;
					}
				}
			}

			public void switchToTab(int tabIndex) {
				List<String> tabs = new ArrayList<String>(this.driver.getWindowHandles());
				if (tabIndex >= tabs.size()) {
					Assert.fail("Invalid tab");
				}
				driver.switchTo().window(tabs.get(tabIndex));
			}

			public void switchToActiveElement() {
				driver.switchTo().activeElement();
			}

			public void switchToDefaultFrame() {

				try {
					driver.switchTo().defaultContent();
				} catch (Exception e) {
					logger.info("Unable to switch to DefaultFrame" + e.getMessage());
				}
			}

			public void switchToFrame(WebElement frame, int tries) {
				boolean switched = false;
				int attempts = 0;
				while (!switched && attempts < tries) {
					try {
						wait.until(ExpectedConditions.visibilityOf(frame));
						this.driver.switchTo().frame(frame);
						switched = true;
					} catch (Exception e) {
						logger.info("Unable to switch " + e.getMessage());
						utilities.implicitWait(100);
					}
					attempts++;
				}

			}

			public void switchToFrame(String frameName, int tries) {
				boolean switched = false;
				int attempts = 0;
				while (!switched && attempts < tries) {
					try {
						driver.switchTo().defaultContent();
						driver.switchTo().frame(frameName);
						logger.debug("Switched to '" + frameName + "' frame.");
						switched = true;
					} catch (Exception e) {
						logger.info("\n Unable to switch to " + frameName + " " + e.getMessage());
						utilities.implicitWait(100);
					}
					attempts++;
				}
			}

			public void switchToFrame(int index) {
				try {
					wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(index));
					driver.switchTo().frame(index);
					utilities.reportInfo("Navigated to frame index" + index);
				} catch (Exception e) {
					utilities.reportFail("Unable to navigate to frame index" + index);
				}
			}

			public boolean switchToSubFrame(String frameName) {
				boolean switched = false;
				int attempts = 0;
				utilities.implicitWait(1000);
				while (!switched && attempts < 50) {
					try {
						driver.switchTo().frame(frameName);
						switched = true;
						logger.debug("Switched to '" + frameName + "' subframe.");
					} catch (Exception e) {
						logger.info("Unable to switch " + e.getMessage());
						utilities.implicitWait(100);
					}
					attempts++;
				}
				return switched;
			}

			public boolean isTextPresent(String text) {
				try {
					boolean b = driver.getPageSource().contains(text);
					return b;
				} catch (Exception e) {
					return false;
				}
			}
			
//}

			/**
			 * implicit wait until element is enabled
			 *
			 * @param element
			 * @param time       milliseconds
			 * @param numRetries number of rechecks.
			 */
			
//	ADDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDD
	
	
	
	public void waitUntilElementIsEnabled(WebElement element, int time, int numRetries) {
				for (int i = 1; i < numRetries; i++) {
					try {
						waitForElement(element);
						utilities.implicitWait(time);
						if (element.isEnabled()) {
							break;
						}
					} catch (Exception e) {
						e.printStackTrace();
						logger.info("failed to find if element is enabled" + e.getMessage());
					}
				}
			}

			public boolean waitForElementNotVisible(String elementXpath) {
				try {
					logger.info(String.format("Waiting until %s is not visible", elementXpath));
					wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(elementXpath)));
					return true;

				} catch (Exception e) {
					logger.info("invisibilityOfElementLocated by the given xpath failed ", e);
				}
				return false;
			}

			public boolean waitForElement(WebElement element) {
				try {
					logger.debug("Waiting for element '" + element + "' to be visible");
					wait.until(ExpectedConditions.visibilityOf(element));
					logger.debug("Element '" + element + "' is visibile");
					return true;
				} catch (Exception e) {
					logger.info("Couldn't find the given element ", e);
				}
				return false;
			}

			public boolean isElementDisplayed(WebElement element) {
				boolean flag = false;
				try {
					waitForElement(element);
					flag = element.isDisplayed();
				} catch (Exception e) {
					flag = false;
					logger.info("Exception occured while waiting for element" + "\n" + e);
				}
				return flag;
			}
			
			/* return True or False for the existence of WebElement */
	
	
			public boolean waitForElementPresent(WebElement element) {
				return isElementDisplayed(element);
			}

			public boolean waitForElements(WebElement[] elements) {
				try {
					for(int i = 0; i < elements.length; ++i) {
						logger.debug("Waiting for element '" + elements[i] + "' to be visible");
						wait.until(ExpectedConditions.visibilityOf(elements[i]));
					}
				
					return true;
				} catch (Exception e) {
					logger.info("Couldn't find the given element ", e);
				}
				return false;
			}

			public boolean waitForElements(List<WebElement> element) {
				try {
					int i = 0;
					while(i < element.size()) {
						logger.debug("Waiting for element '" + element.get(i) + "' to be visible");
						wait.until(ExpectedConditions.visibilityOf(element.get(i)));
						return true;
					}
				} catch (Exception e) {
					logger.info("Couldn't find the given element ", e);
				}
				return false;
			}

			public boolean waitUntilExpectedNumberOfWndowsToBe(int expectedNumberOfWindows) {
				try {
					logger.debug("Waiting for number of windows to be " + expectedNumberOfWindows);
					wait.until(ExpectedConditions.numberOfWindowsToBe(expectedNumberOfWindows));
					logger.debug(expectedNumberOfWindows + " windows are avaialble");
					return true;
				} catch (Exception e) {
					logger.info("Couldn't find the expected number of windows " + expectedNumberOfWindows, e);
				}
				return false;

			}

			public Alert waitUntilExpectedAlertPresent() {
				try {
					logger.info("Waiting for expected alert");
					Alert alert = wait.until(ExpectedConditions.alertIsPresent());
					logger.info("Expected alert is present");
					return alert;
				} catch (Exception e) {
					logger.info("Couldn't find the expected alert", e);
				}
				return null;
			}

			public void SelectTextByVisibleText(WebElement ele, String text) {
				try {
					Select select = new Select(ele);
					utilities.reportInfo("dropdown '" + ele + "' is selected");
					select.selectByVisibleText(text);
					utilities.reportInfo("text '" + text + "' is selected from the dropdown '" + ele + "'");
				} catch (Exception e) {
					utilities.reportFail("'" + ele + "' is not present or text '" + text + "' is not selected");
					Assert.fail("'" + ele + "' is not present or text '" + text + "' is not selected");
				}
			}

			public boolean waitUntilPageLoad() {
				Boolean pageLoadDone = wait.until(new Function<WebDriver, Boolean>() {
					public Boolean apply(WebDriver input) {
						return ((JavascriptExecutor) input).executeScript("return document.readyState").equals("complete");
					}
				});

				return pageLoadDone;
			}

			public void timedWait(String selector) {
				boolean switched = false;
				int attempts = 0;
				while (!switched && attempts < 50) {
					try {
						findElementByXpath(selector);
						switched = true;
					} catch (Exception e) {
						System.out.println("Unable to find " + e.getMessage());
						utilities.implicitWait(100);
					}
					attempts++;
				}
			}

			public boolean verifyElementDisplayed(WebElement element) {
				return isElementDisplayed(element);
			}

			public String getElementText(WebElement element) {
				String elemText = "";
				if (isElementDisplayed(element)) {
					elemText = element.getText().trim();
					if (elemText.equalsIgnoreCase("")) {
						elemText = element.getAttribute("value");
						if (elemText.equalsIgnoreCase("")) {
							logger.debug("Element has Empty Text and Value Attributes - Returning Empty String.");
							return "";
						}
					}
					logger.debug("Retrieved Element Text = '" + elemText + "'.");
				} else {
					logger.info("Element is not Displayed, so Can't Retrieve Text - Returning Empty String.");
				}
				return elemText;
			}

			public Boolean waitForAttributePresent(WebElement element, String attributeName, String expAttributeValue) {
				try {
					fWait = new FluentWait<WebElement>(element);
					fWait.pollingEvery(Duration.ofSeconds(pollTime)).withTimeout(Duration.ofSeconds(timeOut));

					return this.fWait.until(new Function<WebElement, Boolean>() {
						public Boolean apply(WebElement eleToWait) {
							if (eleToWait.getAttribute(attributeName).equalsIgnoreCase(expAttributeValue)) {
								return true;
							} else {
								return false;
							}
						}
					});
				} catch (Exception e) {
					logger.info("Exception has occured while waiting for element " + e.getMessage());
					return false;
				}

			}

			public String readVisibleText(WebElement webElement) {
				Select select = new Select(webElement);
				WebElement tmp = select.getFirstSelectedOption();
				return tmp.getText();
			}

			public boolean acceptAlert() {
				try {
					this.wait.until(ExpectedConditions.alertIsPresent());
					this.driver.switchTo().alert().accept();
					this.driver.switchTo().defaultContent();
					return true;
				} catch (Exception e) {
					Assert.fail("accept Alert failed");
				}
				return false;
			}

			public void SendKeys(WebElement element, String value) {
				try {
					element.sendKeys(value);
					utilities.reportInfo("'" + value + "' is entered in '" + element + "'");
					logger.debug("'" + value + "' is entered in '" + element + "'");
				} catch (Exception e) {
					utilities.reportFail("element '" + element + "' is not displayed");
					logger.debug("element '" + element + "' is not displayed");
					Assert.fail("element '" + element + "' is not displayed");
				}
			}

			public void clearAndSendKeys(WebElement element, String data) {
				element.clear();
				SendKeys(element, data);
			}

			public void clear(WebElement element) {
				int attemptToClear = 0;
				while (!element.getText().isEmpty() && attemptToClear < 6) {
					element.clear();
					attemptToClear++;
				}
				if (element.getText().isEmpty()) {
					logger.debug("Text cleared");
				} else {
					logger.info("Text is not cleared");
				}
			}

			public void selectDropDownByVisibleText(WebElement element, String data) {
				try {
					waitForElement(element);
					new Select(element).selectByVisibleText(data);
				} catch (Exception e) {
					e.printStackTrace();
					logger.info("Error while selecting the dropdown element via visible text");
				}
			}

			public List<String> getAllOptionsFromDrpDwn(WebElement element) {
				List<String> options = new ArrayList<>();
				waitForElement(element);
				Select select = new Select(element);
				select.getOptions().stream().forEach(drpDwnEle -> options.add(drpDwnEle.getText()));
				return options;
			}

			public void selectDropDownByIndex(WebElement element, Integer index) {
				try {
					waitForElement(element);
					new Select(element).selectByIndex(index);
				} catch (Exception e) {
					e.printStackTrace();
					logger.info("Error while selecting the dropdown elemeny via index");
				}
			}

			public ArrayList<String> getRecordsList(List<WebElement> listWebElmnt) {
				wait.until(ExpectedConditions.visibilityOfAllElements(listWebElmnt));
				ArrayList<String> listValues = new ArrayList<String>();
				try {
					for (WebElement elmts : listWebElmnt) {
						if (elmts.isDisplayed()) {
							listValues.add(elmts.getText());
							Collections.sort(listValues);

						}
					}

				} catch (Exception e) {
					e.printStackTrace();

				}
				logger.debug("List of Elements" + listValues);
				return listValues;
			}

			/*
			 * The security package was deprecated in Selenium 3.0 because it wasn't a W3C
			 * web standard. Credentials and UserAndPassword were interfaces to interact
			 * with an alert dialog for login credentials which I suspect were browser-specific 
			 * alert implementations. You can trigger an alert by accessing the artifactory server 
			 * to test this functionality. We may need browser specific implementations, but for now, 
			 * I'll use what we already have.
			 */

		public void loginIntoWindowPopUp(String name, String password) {
				loginIntoSecurityWindowPopUp(name, password);
			}

			public void loginIntoSecurityWindowPopUp(String name, String password) {
				Robot robot = null;
				try {
					robot = new Robot();
				} catch (AWTException e) {
					e.printStackTrace();
				}
				type(robot, name);
				robot.delay(100);
				robot.keyPress(KeyEvent.VK_TAB);
				robot.keyRelease(KeyEvent.VK_TAB);
				robot.delay(1000);
				type(robot, password);
				robot.delay(1000);
				robot.keyPress(KeyEvent.VK_TAB);
				robot.keyRelease(KeyEvent.VK_TAB);
				robot.delay(1000);
				robot.keyPress(KeyEvent.VK_ENTER);
				robot.keyRelease(KeyEvent.VK_ENTER);
				robot.delay(1000);
			}

			public void type(Robot robot, String characters) {
				Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
				StringSelection stringSelection = new StringSelection(characters);
				clipboard.setContents(stringSelection, null);
				robot.keyPress(KeyEvent.VK_CONTROL);
				robot.keyPress(KeyEvent.VK_V);
				robot.delay(100);
				robot.keyRelease(KeyEvent.VK_CONTROL);
				robot.keyRelease(KeyEvent.VK_V);
			}

			public void mouseOn(WebElement element) {
				Actions action = new Actions(driver);
				action.moveToElement(element).perform();
			}

			public void get(String url) {
				logger.info("Leaving url from " + getCurrentUrl() + " to " + url);
				this.driver.get(url);
			}

			public String getCurrentUrl() {
				return this.driver.getCurrentUrl();
			}

			public boolean urlContains(String urlContent) {
				logger.info("Verifying the current url contains " + urlContent);
				if (wait.until(ExpectedConditions.urlContains(urlContent))) {
					logger.info("The  current url contains " + urlContent);
					return true;
				}

				return false;
			}

			public void navigateBack() {
				logger.info("Navigiating back from url " + getCurrentUrl());
				this.driver.navigate().back();
			}

			public void wait(WebElement[] elements) {
				for (int i = 0; i < elements.length; i++) {
					logger.info("Waiting for element '" + elements[i] + "' + to be visibile");
					this.wait.until(ExpectedConditions.visibilityOf(elements[i]));
					logger.info("Element '" + elements[i] + "' is visibile");
				}
			}

			public WebElement findElementByXpath(String xpath) {
				logger.debug("Waiting for element '" + xpath + "' + to be visible");
				this.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
				WebElement element = this.driver.findElement(By.xpath(xpath));
				logger.debug("Element '" + xpath + "' is visible");
				return element;
			}

			public List<WebElement> findElementsByXpath(String xpath) {
				return this.driver.findElements(By.xpath(xpath));
			}

			public List<String> findElementsTextByXpath(String xpath) {
				List<String> list = new ArrayList<String>();
				List<WebElement> WebElements = this.driver.findElements(By.xpath(xpath));
				java.util.Iterator<WebElement> i = WebElements.iterator();
				while (i.hasNext()) {
					WebElement row = i.next();
					list.add(row.getText());
				}
				logger.debug("List: " + list);
				return list;
			}

			public WebElement findElementById(String elementID) {
				WebElement element = this.driver.findElement(By.id(elementID));
				return element;
			}

			public List<String> findElementsTextById(String elementID) {
				List<String> list = new ArrayList<String>();
				List<WebElement> WebElements = this.driver.findElements(By.id(elementID));
				java.util.Iterator<WebElement> i = WebElements.iterator();
				while (i.hasNext()) {
					WebElement row = i.next();
					list.add(row.getText());
				}
				logger.debug("List: " + list);
				return list;
			}

			public List<WebElement> findElementsById(String elementID) {

				List<WebElement> WebElements = this.driver.findElements(By.id(elementID));
				java.util.Iterator<WebElement> i = WebElements.iterator();
				while (i.hasNext()) {
					WebElement row = i.next();
					WebElements.add(row);
				}
				logger.debug("List: " + WebElements);
				return WebElements;
			}
			
			public List<WebElement> findElementsByTagName(String tagName) {
				List<WebElement> WebElements = this.driver.findElements(By.tagName(tagName));
				return WebElements;
			}

			public WebElement findElementByLinkText(String linkText) {
				return this.driver.findElement(By.linkText(linkText));
			}

			public WebElement findElementByCss(String cssSelector) {
				return this.driver.findElement(By.cssSelector(cssSelector));
			}

			public boolean doElementsExistByXpath(String xpath) {
				return !findElementsByXpath(xpath).isEmpty();
			}

			public boolean elementExists(String xpath) {
				if (!findElementsByXpath(xpath).isEmpty()) {
					return true;
				}
				return false;
			}

			public void switchToFrame(String... frames) {
				this.driver.switchTo().defaultContent();
				for (String frame : frames) {
					switchToFrame(frame);
					utilities.implicitWait(200);
				}
			}

			public void switchToFrame(String frameName) {
				if (driver != null) {
					driver.switchTo().frame(frameName);
				} else {
					utilities.implicitWait(200);
					this.driver.switchTo().frame(frameName);
				}
			}

			public boolean isElementTextPresent(WebElement element, String value) {
				boolean textPresentOnElement = false;

				try {
					String elementText = element.getText();
					if (elementText.contains(value)) {
						logger.debug("'" + value + "' is visible text in '" + element + "'");
						textPresentOnElement = true;
					}
				} catch (Exception e) {
					e.printStackTrace();
					logger.debug("element '" + element + "' is not displayed");
					Assert.fail("element '" + element + "' is not displayed");
				}
				return textPresentOnElement;
			}

			public boolean isElementAttributePresent(WebElement element, String attribute) {
				boolean textPresentOnElement = false;

				try {
					String elementText = element.getAttribute(attribute);
					if (!elementText.isEmpty()) {
						logger.debug("'" + elementText + "' is visable text in '" + element + "'");
						textPresentOnElement = true;
					}
				} catch (Exception e) {
					logger.debug("element '" + element + "' is empty");
					Assert.fail("element '" + element + "' is empty");
					textPresentOnElement = false;
				}
				return textPresentOnElement;
			}

			/**
			 * <Description> To read message from pop up
			 *
			 * @param driver
			 * @return
			 * @throws InterruptedException
			 */
		public String readMessageFromPopUp(WebDriver driver) throws InterruptedException {
				String popUpMessage = null;
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
				utilities.implicitWait(200);
				wait.until(ExpectedConditions.alertIsPresent());
				logger.debug("Alert is present, switching");
				popUpMessage = driver.switchTo().alert().getText();
				logger.debug("popupMessage actual text = " + popUpMessage);
				return popUpMessage;
			}

			public void switchToSecondWindow() {
				this.wait.until(ExpectedConditions.numberOfWindowsToBe(2));
				String firstHandle = this.driver.getWindowHandle();
				Set<String> handles = this.driver.getWindowHandles();
				handles.remove(firstHandle);
				String winHandle = handles.iterator().next();
				if (winHandle != firstHandle) {
					String secondWinHandle = winHandle;
					this.driver.switchTo().window(secondWinHandle);
				}
			}

			public boolean closeSecondWindow(String pageTitle)  {
				return Execute.handleLogAndRethrowException(() -> {
					if (waitUntilExpectedNumberOfWndowsToBe(2)) {
						Set<String> windows = driver.getWindowHandles();
						String mainwindow = driver.getWindowHandle();
						for (String handle : windows) {
							driver.switchTo().window(handle);
							logger.debug("switched to " + driver.getTitle() + "  Window");
							String pagetitle = driver.getTitle();
							if (pagetitle.equalsIgnoreCase(pageTitle)) {
								driver.close();
								logger.info("Closed the  '" + pagetitle + "'");
							}
						}
						driver.switchTo().window(mainwindow);
					}
					return waitUntilExpectedNumberOfWndowsToBe(1);
				}, "An error occured while executing closeSecondWindow");

			}

			public String getData(HashMap<String, String> testData, String fieldName) {
				String value = "";
				if (testData.containsKey(fieldName)) {
					value = testData.get(fieldName);
				}
				return value;
			}

			public WebDriver getWebDriver() {
				logger.debug("returning webdriver session " + this.driver);
				return this.driver;
			}

			public void sendKeys(WebElement e, CharSequence... keysToSend) {
				e.sendKeys(keysToSend);
			}

			public void maximizeWindow() {
				driver.manage().window().maximize();
			}

			public void quit() {
				driver.close();
				driver.quit();
			}

			public void clickByLinkText(String linkText) {
				WebElement element = driver.findElement(By.linkText(linkText));
				waitForElement(element);
				logger.debug("Waiting for element '" + element + "' to be clickable");
				wait.until(ExpectedConditions.elementToBeClickable(element));
				element.click();
			}

			public void dropFile(File filePath, WebElement target, int offsetX, int offsetY) {
				if (!filePath.exists()) {
					throw new WebDriverException("File not found: " + filePath.toString());
				}
				JavascriptExecutor jse = (JavascriptExecutor) driver;
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
				String JS_DROP_FILE = "var target = arguments[0]," + "    offsetX = arguments[1],"
						+ "    offsetY = arguments[2]," + "    document = target.ownerDocument || document,"
						+ "    window = document.defaultView || window;" + "" + "var input = document.createElement('INPUT');"
						+ "input.type = 'file';" + "input.style.display = 'none';" + "input.onchange = function () {"
						+ "  var rect = target.getBoundingClientRect(),"
						+ "      x = rect.left + (offsetX || (rect.width >> 1)),"
						+ "      y = rect.top + (offsetY || (rect.height >> 1)),"
						+ "      dataTransfer = { files: this.files };" + ""
						+ "  ['dragenter', 'dragover', 'drop'].forEach(function (name) {"
						+ "    var evt = document.createEvent('MouseEvent');"
						+ "    evt.initMouseEvent(name, !0, !0, window, 0, 0, 0, x, y, !1, !1, !1, !1, 0, null);"
						+ "    evt.dataTransfer = dataTransfer;" + "    target.dispatchEvent(evt);" + "  });" + ""
						+ "  setTimeout(function () { document.body.removeChild(input); }, 25);" + "};"
						+ "document.body.appendChild(input);" + "return input;";
				utilities.implicitWait(3000);
				WebElement input = (WebElement) jse.executeScript(JS_DROP_FILE, target, offsetX, offsetY);
				input.sendKeys(filePath.getAbsoluteFile().toString());
				wait.until(ExpectedConditions.stalenessOf(input));
			}

			public void mouseHover(WebElement element, String value) {
				Actions actions = new Actions(driver);
				actions.moveToElement(element);
				actions.click();
				actions.sendKeys(value);
				actions.build().perform();
			}

			public void tabToElement(WebElement element, String value) {
				Actions actions = new Actions(driver);
				actions.moveToElement(element);
				actions.click();
				actions.sendKeys(value);
				actions.build().perform();
			}

			public void setAttribute(String attribute, WebElement element, String value) {
				this.js.executeScript("arguments[0]." + attribute + "=arguments[1];", element, value);
			}

			public String getAttributeValues(WebElement element, String attributeName) {
				String attributeValue = null;
				try {
					attributeValue = element.getAttribute(attributeName);
					logger.debug("Attribute of element is" + attributeValue);
				} catch (Exception e) {
					logger.error("Error occured while retrivng attribute value " + e.getMessage());
				}
				return attributeValue;
			}

			public void closeWindow() {
				if (this.driver != null) {
					this.driver.close();
				}
			}

			public void takeScreenShot(String fileName) {
				ServiceHooksBase serviceHookBase = new ServiceHooksBase();
				serviceHookBase.takeScreenshot(this.driver, fileName);
			}
			
			/**
			 * Overload for takeScreenShot(). The best way to avoid using a static filename is to use
			 * something unique in the file name like a time stamp converted to milliseconds because
			 * normal date stamps have punctuation characters that wreck havok with file names. This method 
			 * was one of culprits behind the complaint that screenshots were being overwritten. The other 
			 * culprit was a TestHook that used the same default file name as this method.
			 */

		public void takeScreenShot() {
				Timestamp timestamp = new Timestamp(System.currentTimeMillis());
				Long millisecondTime = timestamp.getTime();
				StringBuilder fileName = new StringBuilder("fail" + millisecondTime + ".jpg");
				this.takeScreenShot(fileName.toString());
			}

			/* Switch multiple frames from the default frame */
			public boolean switchFrames(String[] frames) {
				try {
					driver.switchTo().defaultContent();
					if ((frames.length != 0) && frames != null) {
						for (int i = 0; i < frames.length; i++) {
							utilities.implicitWait(1000);
							logger.debug("Switch to '" + frames[i] + "' frame.");
							driver.switchTo().frame(frames[i]);

							logger.debug("Switched to '" + frames[i] + "' frame.");
						}

						return true;
					} else {
						Assert.fail("\n There are no frames to switch");
					}
				} catch (Exception e) {
					Assert.fail("\n Not a valid frame, Unable to switch to frame " + e.getMessage());
				}

				return false;
			}

			/* Click through different web elements */
			public boolean clickWebElements(WebElement[] webElements) {
				try {
					if ((webElements.length != 0) && (webElements != null)) {
						for (int i = 0; i < webElements.length; i++) {
							utilities.implicitWait(100);
							jsClick(webElements[i]);
						}
						return true;
					} else {
						Assert.fail("There are no webelements to switch");
					}
				} catch (Exception e) {
					Assert.fail("Switch webelements failed ", e);
				}
				return false;
			}

			// navigate through sub menus, if two sub menus needed then third
			// and last WebElements will be null.. same goes for frames
			@Deprecated
			public boolean navigateViaSubmenuToPage(String frameName, String subFrameName, WebElement first, WebElement second,
					WebElement third, WebElement last, String targetPage) {
				logger.debug("\n In navigateViaSubmenuToPage...");
				try {
					switchTwoFrames(frameName, subFrameName);
					clickThruTwoMenus(first, second);
					clickThruTwoMenus(third, last);
					logger.info("\n Navigated to " + targetPage);
					return true;

				} catch (Exception e) {
					Assert.fail("\n Failed to navigate to " + targetPage, e);
				}
				return false;
			}

			public void clickThruTwoMenus(WebElement first, WebElement second) {
				if (first != null) {
					jsClick(first);
					logger.debug("Clicked on element '" + first + "' successfully");
				}
				if (second != null) {
					jsClick(second);
					logger.debug("Clicked on element '" + second + "' successfully");
				}
			}

			public void switchTwoFrames(String frameName, String subFrameName) {
				if (frameName != null) {
					switchToFrame(frameName, 5);
				}
				if (subFrameName != null) {
					switchToSubFrame(subFrameName);
				}
			}

			public boolean verifyPageByTitleContainsText(String pageTitle, int waitTime) {
				waitUntilPageLoad();
				utilities.implicitWait(waitTime);
				if (driver.getTitle().contains(pageTitle)) {
					logger.debug("Expected page title '" + pageTitle + "' is found");
					return true;
				}
				String currentTitle = driver.getTitle();
				logger.debug("\n Current page title is \"" + currentTitle + "\" Expected title is \"" + pageTitle + "\"");
				try {

					Set<String> windowHandles = driver.getWindowHandles();
					int numWindows = windowHandles.size();
					if (numWindows > 1) {
						switchToSpecificWindow(pageTitle);
						windowHandle();
					}
					wait.until(ExpectedConditions.titleContains(pageTitle));
					Assert.assertTrue(driver.getTitle().contains(pageTitle),
							"\n Expected title is \"" + pageTitle + "\" Found instead \"" + currentTitle + "\"");
					return true;
				} catch (Exception e) {

					Assert.fail("\n Failed to navigate to the page with \"" + pageTitle + " \"in the title", e);
				}
				return false;
			}

			public void navigate(String url) {
				this.driver.navigate().to(url);
			}

			public boolean isUrlValid(String url) {
				try {
					Matcher urlRegexMatcher = URL_PATTERN.matcher(url);
					return urlRegexMatcher.matches();
				} catch (RuntimeException e) {
					return false;
				}
			}

			public boolean verifyTimedWaitForUrl(String url, int max_attempts, int delay) {
				// Step Definitions will typically call this method for a @Then/@And step
				// which then calls timedWaitForUrl() below
				if (timedWaitForUrl(url, max_attempts, delay)) {
					waitUntilPageLoad();
					return true;
				} else {
					String msg = "Expected to load url %s but instead got %s";
					Assert.fail(String.format(msg, url, getCurrentUrl()));
					return false;
				}
			}

			public boolean timedWaitForUrl(String url, int max_attempts, int delay) {
				// The existing timedWaitForUrl() solution is only for web elements.
				// We need a specific timed wait for waiting for a navigated URL
				// to become the current URL
				// Wait for load or redirect to occur
				// Note: webDriverImpl.waitUntilPageLoad() is not effective here
				// Note: webDriverImpl.timedWait(someWebElement) is not effective here
				// Note: webDriverImpl.sleep() is tagged as deprecated

				// Ensure url is a valid formed URL prior to any load waiting
				if (!isUrlValid(url)) {
					return false;
				}

				boolean switched = false;
				int attempts = 1;
				String currentUrl;
				String msg;

				while (!switched && attempts < max_attempts) {
					msg = "Waiting to load url %s, attempt %d";
					logger.debug(String.format(msg, url, attempts));
					currentUrl = driver.getCurrentUrl();
					switched = url.equals(currentUrl);
					if (!switched) {
						attempts++;
						utilities.implicitWait(delay);
					}
				}
				return switched;
			}

			public void reloadPage() {
				// Some tests require an explicit page refresh
				// such as clearing out a form or helping force a user logout
				String url = getCurrentUrl();
				logger.debug(String.format("Reloading url: %s", url));
				driver.navigate().refresh();
				waitUntilPageLoad();
			}

		    /**
		     * Check all open windows for a url substring
		     * Example:  Verify a .PDF file is open in another browser window:
		     * checkAllOpenWindowsForUrlSubString(".PDF")
		     * @return boolean
		     */
		    public boolean checkAllOpenWindowsForUrlSubString(String substring) {
		        // Check current window first
		        String currentUrl = this.getCurrentUrl();
		        logger.debug("Checking current URL: " + currentUrl + " for substring " + substring);
		        if (currentUrl.contains(substring)) return true;
		        // Next check all other open windows
		        Set<String> windowHandles = driver.getWindowHandles();
		        for(String windowhandle : windowHandles) {
		            driver.switchTo().window(windowhandle);
		            currentUrl = this.getCurrentUrl();
		            logger.debug("Checking current URL: " + currentUrl + " for substring " + substring);
		            if (currentUrl.contains(substring)) return true;
		        }
		        return false;
		    }

			public WebElement getArandomWebElementFromList(String webElementsXpath) {
				List<WebElement> webElements = findElementsByXpath(webElementsXpath);
				Random random = new Random();
				int randomIndex = random.nextInt(webElements.size());
				return webElements.get(randomIndex);
			}

			public boolean compareStringValuesAreEqual(String string1, String string2) {
				logger.info("string1 - " + string1);
				logger.info("string2 - " + string2);
				if (string1.toLowerCase().trim().equals(string2.toLowerCase().trim())) {
					logger.info("Expected result and Actual result are same");
					return true;
				} else {
					logger.info("Expected result and Actual result are not same");
				}
				return false;
			}

			public boolean compareStringValuesContain(String string1, String string2) {
				logger.info("string1 - " + string1.toLowerCase().trim());
				logger.info("string2 - " + string2.toLowerCase().trim());
				if (string1.toLowerCase().trim().contains(string2.toLowerCase().trim())) {
					logger.debug("Expected result contains in actual result");
					return true;
				} else {
					logger.debug("Expected result doesn't contains in actual result");
				}
				return false;
			}
			
			/*
			 * Attempt to click alert
			 * If alert is not available the Exception is caught and the ERROR is logged
			 */
			public void tryClickAlert() {
				logger.debug("looking for alert to click");
				try {
					driver.switchTo().alert().accept();
				}
				catch(Exception e) {
					logger.error("No Alert to Click: " + e.getMessage());
				}
				logger.debug("Alert box clicked");
			}
			
			/**
			 * Get text from alert box
			 * If alert box is not available Exception is caught and null is returned
			 * @return String
			 */
		public String getAlertText() {
				String alertText = null;
				logger.debug("looking for alert message");
				try {
					alertText = driver.switchTo().alert().getText();
				}
				catch(Exception e) {
					logger.error("No Alert box found: " + e.getMessage());
					return null;
				}
				return alertText;
			}
			
			/*
			 * return +value if date2>date1
			 * return -value if date1>date2
			 */
			public long dateDifference(String date1,String date2,String dateFormat) throws ParseException {
				SimpleDateFormat sdf= new SimpleDateFormat(dateFormat);
				Date d1 = sdf.parse(date1);
		        Date d2 = sdf.parse(date2);
		        //Days.between(startDate, endDate);
		        long difference_In_Time
		        = d2.getTime() - d1.getTime();
		        long difference_In_Days= (difference_In_Time / (1000 * 60 * 60 * 24)) % 365;
		        return difference_In_Days;
				
			}



	}


