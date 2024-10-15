package core.pages;

import core.utils.ConfigLoader;
import org.openqa.selenium.*;
import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.selenium.utils.ElementContextLocatorFactory;
import io.selenium.utils.FieldContextDecorator;

import static core.constants.FrameworkConstants.ATTRIBUTE_VALUE;
import static core.constants.FrameworkConstants.EXPLICIT_WAIT;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

public class BasePage {
	protected WebDriver driver;
	protected WebDriverWait wait;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
		PageFactory.initElements(new FieldContextDecorator(new ElementContextLocatorFactory(
				driver, Duration.ofSeconds(EXPLICIT_WAIT), Arrays.asList(StaleElementReferenceException.class, InvalidElementStateException.class))), this);
	}

	public void goToUrl(String url) {
		driver.get(url);
	}

	public String getCurrentUrl() {
		ExpectedCondition<Boolean> urlIsNotEmpty = arg0 -> {
			try {
				return !driver.getCurrentUrl().isEmpty();
			} catch (StaleElementReferenceException e) {
				return false;
			}
		};
		wait.until(urlIsNotEmpty);
		return driver.getCurrentUrl();
	}

	public void load(String endPoint) {
		driver.get(ConfigLoader.getInstance().getBaseUrl() + endPoint);
	}

	public String getIDOfOriginalWindow(){
		return driver.getWindowHandle();
	}

	public int getNumberOfCurrentTab(){
		return driver.getWindowHandles().size();
	}

	public void openNewTab(){
		driver.switchTo().newWindow(WindowType.TAB);
	}

	public void switchToNextTab(int numberOfCurrentTab){
		wait.until(ExpectedConditions.numberOfWindowsToBe(numberOfCurrentTab));
		List<String> listStringWindows = new ArrayList<>(driver.getWindowHandles());
		int indexOfCurrentWindow = listStringWindows.indexOf(driver.getWindowHandle());
		driver.switchTo().window(listStringWindows.get(indexOfCurrentWindow+1));
	}

	public void switchToTab(String windowTab){
		driver.switchTo().window(windowTab);
	}

	public void closeCurrentTab(){
		driver.close();
	}

	/************************** Query Element **************************/

	public List<WebElement> findElements(By locator){
		return driver.findElements(locator);
	}

	public WebElement findElement(By locator){
		return driver.findElement(locator);
	}

	public List<WebElement> findElements(String locatorType, String locatorValue) {
		switch (locatorType.toLowerCase()) {
			case "id":
				return driver.findElements(By.id(locatorValue));
			case "name":
				return driver.findElements(By.name(locatorValue));
			case "classname":
				return driver.findElements(By.className(locatorValue));
			case "tagname":
				return driver.findElements(By.tagName(locatorValue));
			case "linktext":
				return driver.findElements(By.linkText(locatorValue));
			case "partiallinktext":
				return driver.findElements(By.partialLinkText(locatorValue));
			case "cssselector":
				return driver.findElements(By.cssSelector(locatorValue));
			case "xpath":
				return driver.findElements(By.xpath(locatorValue));
			default:
				throw new IllegalStateException("INVALID LOCATOR TYPE: " + locatorType);
		}
	}

	public WebElement findElement(String locatorType, String locatorValue) {
		switch (locatorType.toLowerCase()) {
			case "id":
				return driver.findElement(By.id(locatorValue));
			case "name":
				return driver.findElement(By.name(locatorValue));
			case "classname":
				return driver.findElement(By.className(locatorValue));
			case "tagname":
				return driver.findElement(By.tagName(locatorValue));
			case "linktext":
				return driver.findElement(By.linkText(locatorValue));
			case "partiallinktext":
				return driver.findElement(By.partialLinkText(locatorValue));
			case "cssselector":
				return driver.findElement(By.cssSelector(locatorValue));
			case "xpath":
				return driver.findElement(By.xpath(locatorValue));
			default:
				throw new IllegalStateException("INVALID LOCATOR TYPE: " + locatorType);
		}
	}

	/************************** Interact with  Element **************************/
	public void clearAndSendKeys(WebElement element, String value) {
		try{
			ExpectedCondition<Boolean> elementIsAbleToEnter = arg0 -> {
				try {
					waitForElementVisibility(element);
					scrollToElement(element);
					element.clear();
					element.sendKeys(value);
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsAbleToEnter);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for element enable to enter located by %s (tried for %d second(s) with 500 milliseconds interval)",element.toString().split("->")[1].replace("]]","]"),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
	}

	public void clearAndSendKeys(By by, String value) {
		try{
			ExpectedCondition<Boolean> elementIsAbleToEnter = arg0 -> {
				try {
					WebElement element = waitForVisibilityOfElementLocated(by);
					scrollToElement(element);
					element.clear();
					element.sendKeys(value);
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsAbleToEnter);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for element enable to enter located by %s (tried for %d second(s) with 500 milliseconds interval)",by.toString(),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
	}

	public void click(WebElement element) {
		try{
			ExpectedCondition<Boolean> elementIsClickable = arg0 -> {
				try {
					scrollToElement(element);
					element.click();
					return true;
				} catch (ElementClickInterceptedException e) {
					scrollFromElementByGivenAmount(element, new Point(0,70));
					return false;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsClickable);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for clickable of element located by %s (tried for %d second(s) with 500 milliseconds interval)",element.toString().split("->")[1].replace("]]","]"),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
	}

	public void click(By by) {
		try{
			ExpectedCondition<Boolean> elementIsClickable = arg0 -> {
				try {
					WebElement element = waitForElementToBeClickable(by);
					scrollToElement(element);
					findElement(by).click();
					return true;
				} catch (ElementClickInterceptedException e) {
					scrollFromElementByGivenAmount(findElement(by), new Point(0,70));
					return false;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsClickable);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for clickable of element located by %s (tried for %d second(s) with 500 milliseconds interval)",by.toString(),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
	}

	public void click(By by, int index) {
		try{
			ExpectedCondition<Boolean> elementIsClickable = arg0 -> {
				try {
					scrollToElement(findElements(by).get(index));
					findElements(by).get(index).click();
					return true;
				} catch (ElementClickInterceptedException e) {
					scrollFromElementByGivenAmount(findElements(by).get(index), new Point(0,70));
					return false;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsClickable);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for clickable of element located by %s (tried for %d second(s) with 500 milliseconds interval)",by.toString(),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
	}

	public void doubleClick(By by) {
		try {
			ExpectedCondition<Boolean> elementIsClickable = arg0 -> {
				try {
					WebElement element = waitForElementToBeClickable(by);
					scrollToElement(element);
					Actions actions = new Actions(driver);
					actions.doubleClick(findElement(by)).perform();
					return true;
				} catch (ElementClickInterceptedException e) {
					scrollFromElementByGivenAmount(findElement(by), new Point(0,70));
					return false;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsClickable);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for clickable of element located by %s (tried for %d second(s) with 500 milliseconds interval)",by.toString(),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
	}

	public void tickCheckbox(WebElement element) {
		try {
			ExpectedCondition<Boolean> elementIsTicked = arg0 -> {
				try {
					scrollToElement(element);
					element.click();
					sleep(200);
					return element.getAttribute("aria-checked").equals("true");
				} catch (ElementClickInterceptedException e) {
					scrollFromElementByGivenAmount(element, new Point(0,70));
					return false;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsTicked);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for clickable of element located by %s (tried for %d second(s) with 500 milliseconds interval)",element.toString().split("->")[1].replace("]]","]"),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
	}

	public void scrollToElement(WebElement element) {
		Actions actions = new Actions(driver);
		actions.moveToElement(element).perform();
	}

	public void scrollToElement(By by) {
		WebElement element = waitForVisibilityOfElementLocated(by);
		Actions actions = new Actions(driver);
		actions.moveToElement(element).perform();
	}

	public void scrollToTopOfPage(){
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.PAGE_UP).perform();
	}

	public void scrollToBottomOfPage(){
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.PAGE_DOWN).build().perform();
	}

	public void scrollFromElementByGivenAmount(WebElement element, Point point){
		WheelInput.ScrollOrigin scrollOrigin = WheelInput.ScrollOrigin.fromElement(element,0,-70);
		new Actions(driver).scrollFromOrigin(scrollOrigin,point.getX(), point.getY()).perform();
	}

	public void selectDropdownOption(WebElement element, String option){
		try{
			ExpectedCondition<Boolean> dropdownIsAbleToSelect = arg0 -> {
				try {
					waitForElementToBeClickable(element);
					scrollToElement(element);
					Select select = new Select(element);
					select.selectByVisibleText(option);
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				} catch (NoSuchElementException e){
					throw new NoSuchElementException("Cannot locate option with text: " + option);
				}
			};
			wait.until(dropdownIsAbleToSelect);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for visibility of element located by %s (tried for %d second(s) with 500 milliseconds interval)",element.toString().split("->")[1].replace("]]","]"),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
	}

	public void selectDropdownOption(WebElement element, int index){
		try{
			ExpectedCondition<Boolean> dropdownIsAbleToSelect = arg0 -> {
				try {
					waitForElementToBeClickable(element);
					scrollToElement(element);
					Select select = new Select(element);
					select.selectByIndex(index);
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(dropdownIsAbleToSelect);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for visibility of element located by %s (tried for %d second(s) with 500 milliseconds interval)",element.toString().split("->")[1].replace("]]","]"),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
	}

	public void selectDropdownOption(By by, String option){
		try{
			ExpectedCondition<Boolean> dropdownIsAbleToSelect = arg0 -> {
				try {
					WebElement element = waitForElementToBeClickable(by);
					scrollToElement(element);
					Select select = new Select(element);
					select.selectByVisibleText(option);
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				} catch (NoSuchElementException e){
					throw new NoSuchElementException("Cannot locate option with text: " + option);
				}
			};
			wait.until(dropdownIsAbleToSelect);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for visibility of element located by %s (tried for %d second(s) with 500 milliseconds interval)",by.toString(),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
	}

	public void selectDropdownOption(By by, int index){
		try{
			ExpectedCondition<Boolean> dropdownIsAbleToSelect = arg0 -> {
				try {
					WebElement element = waitForElementToBeClickable(by);
					scrollToElement(element);
					Select select = new Select(element);
					select.selectByIndex(index);
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(dropdownIsAbleToSelect);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for visibility of element located by %s (tried for %d second(s) with 500 milliseconds interval)",by.toString(),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
	}

	public String getElementTextAndScrollUpToElement(WebElement element) {
		AtomicReference<String> elementText = new AtomicReference<>();
		waitForElementVisibility(element);
		try{
			ExpectedCondition<Boolean> elementIsAbleToGetText = arg0 -> {
				try {
					scrollFromElementByGivenAmount(element, new Point(0,70));
					elementText.set(element.getText());
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsAbleToGetText);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for visibility of element located by %s (tried for %d second(s) with 500 milliseconds interval)",element.toString().split("->")[1].replace("]]","]"),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
		return elementText.get();
	}

	public String getElementTextAndScrollUpToElement(By by) {
		AtomicReference<String> elementText = new AtomicReference<>();
		try{
			ExpectedCondition<Boolean> elementIsAbleToGetText = arg0 -> {
				try {
					WebElement element = waitForElementToBeClickable(by);
					scrollFromElementByGivenAmount(element, new Point(0,70));
					elementText.set(element.getText());
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsAbleToGetText);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for visibility of element located by %s (tried for %d second(s) with 500 milliseconds interval)",by.toString(),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
		return elementText.get();
	}

	public String getElementTextAndScrollUpToElement(By by, int index) {
		AtomicReference<String> elementText = new AtomicReference<>();
		try{
			ExpectedCondition<Boolean> elementIsAbleToGetText = arg0 -> {
				try {
					WebElement element = findElements(by).get(index);
					scrollFromElementByGivenAmount(element, new Point(0,70));
					elementText.set(element.getText());
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsAbleToGetText);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for visibility of element located by %s (tried for %d second(s) with 500 milliseconds interval)",by.toString(),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
		return elementText.get();
	}

	public String getElementText(WebElement element) {
		AtomicReference<String> elementText = new AtomicReference<>();
		try{
			waitForElementVisibility(element);
			ExpectedCondition<Boolean> elementIsAbleToGetText = arg0 -> {
				try {
					elementText.set(element.getText());
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsAbleToGetText);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for visibility of element located by %s (tried for %d second(s) with 500 milliseconds interval)",element.toString().split("->")[1].replace("]]","]"),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
		return elementText.get();
	}

	public String getElementText(By by) {
		AtomicReference<String> elementText = new AtomicReference<>();
		try{
			ExpectedCondition<Boolean> elementIsAbleToGetText = arg0 -> {
				try {
					WebElement element = waitForElementToBeClickable(by);
					elementText.set(element.getText());
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsAbleToGetText);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for visibility of element located by %s (tried for %d second(s) with 500 milliseconds interval)",by.toString(),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
		return elementText.get();
	}

	public String getElementText(By by, int index) {
		AtomicReference<String> elementText = new AtomicReference<>();
		try{
			ExpectedCondition<Boolean> elementIsAbleToGetText = arg0 -> {
				try {
					WebElement element = findElements(by).get(index);
					elementText.set(element.getText());
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsAbleToGetText);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for visibility of element located by %s (tried for %d second(s) with 500 milliseconds interval)",by.toString(),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
		return elementText.get();
	}

	public List<String> getListElementText(By by) {
		AtomicReference<List<String>> listElementText = new AtomicReference<>();
		try{
			ExpectedCondition<Boolean> elementIsAbleToGetText = arg0 -> {
				try {
					List<String> listElement = new ArrayList<>();
					findElements(by).forEach(value -> listElement.add(value.getText()));
					listElementText.set(listElement);
					return true;
				} catch (StaleElementReferenceException stale) {
					return false;
				}
			};
			wait.until(elementIsAbleToGetText);
		} catch (TimeoutException timeoutException){
			throw new TimeoutException(String.format("Expected condition failed: waiting for visibility of element located by %s (tried for %d second(s) with 500 milliseconds interval)",by.toString(),Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
		}
		return listElementText.get();
	}

	public String getElementAttributeValue(By by) {
		return waitForVisibilityOfElementLocated(by).getAttribute(ATTRIBUTE_VALUE);
	}

	public String getElementCustomAttribute(By by, String customAttribute) {
		return waitForVisibilityOfElementLocated(by).getAttribute(customAttribute);
	}

	public String getElementCustomAttribute(WebElement element, String customAttribute) {
		return waitForElementVisibility(element).getAttribute(customAttribute);
	}

	public void uploadFile(WebElement element, String path){
		File file = new File(path);
		element.sendKeys(file.getAbsolutePath());
	}

	public void uploadFile(By by, String path){
		ExpectedCondition<Boolean> ableToUpload = arg0 -> {
			try {
				WebElement element = driver.findElement(by);
				File file = new File(path);
				element.sendKeys(file.getAbsolutePath());
				return true;
			} catch (StaleElementReferenceException stale) {
				return false;
			}
		};
		wait.until(ableToUpload);
	}

	/************************** Wait Element **************************/
	public void sleep(long millis){
		try{
			Thread.sleep(millis);
		} catch (InterruptedException ignored){}
	}

	public WebDriverWait setWaitForMillis(int waitingMillis){
		return new WebDriverWait(driver, Duration.ofMillis(waitingMillis));
	}

	public boolean waitForNavigateToUrl(String url) {
		return wait.until(ExpectedConditions.urlToBe(url));
	}

	public WebElement waitForElementVisibility(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	public WebElement waitForElementVisibility(WebElement element, int waitingMillis) {
		return new WebDriverWait(driver, Duration.ofMillis(waitingMillis)).until(ExpectedConditions.visibilityOf(element));
	}

	public WebElement waitForVisibilityOfElementLocated(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public WebElement waitForVisibilityOfElementLocated(By locator, int waitingMillis) {
		return new WebDriverWait(driver, Duration.ofMillis(waitingMillis)).until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public void waitForVisibilityOfAllElementsLocatedBy(By locator) {
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}

	public void waitForElementInvisibility(WebElement element) {
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

	public void waitForElementInvisibility(WebElement element, int waitingMillis) {
		new WebDriverWait(driver, Duration.ofMillis(waitingMillis)).until(ExpectedConditions.invisibilityOf(element));
	}

	public void waitForInvisibilityOfElementLocated(By locator) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}

	public void waitForInvisibilityOfElementLocated(By locator, int waitingMillis) {
		new WebDriverWait(driver, Duration.ofMillis(waitingMillis)).until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}

	public WebElement waitForElementToBeClickable(WebElement element) {
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public WebElement waitForElementToBeClickable(By by) {
		return wait.until(ExpectedConditions.elementToBeClickable(by));
	}

	public void waitForNumberOfElementsToBeMoreThan(By by, int number){
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(by, number));
	}

	public void waitForAttributeOfElementToBe(By by, String attribute, String value){
		wait.until(ExpectedConditions.attributeToBe(by,attribute,value));
	}

	public void waitForAttributeOfElementNotToBe(WebElement element, String attribute, String value){
		wait.until(ExpectedConditions.not(ExpectedConditions.attributeToBe(element,attribute,value)));
	}

	public void waitForAttributeOfElementNotToBe(By by, String attribute, String value){
		wait.until(ExpectedConditions.not(ExpectedConditions.attributeToBe(by,attribute,value)));
	}

	public void waitForElementTextNotEmpty(By by) {
		ExpectedCondition<Boolean> isEmptyText = arg0 -> {
			try {
				WebElement element = waitForVisibilityOfElementLocated(by);
				scrollToElement(element);
				return (!findElement(by).getText().trim().equals(""));
			} catch (StaleElementReferenceException e) {
				return false;
			}
		};
		wait.until(isEmptyText);
	}

	public void waitForFileFinishedDownload(String filePath){
		ExpectedCondition<Boolean> isEmptyText = arg0 -> {
			File file = new File(filePath);
			if (file.exists()) {
				return true;
			} else return false;
		};
		wait.until(isEmptyText);
	}

	public boolean isElementExisted(By locator) {
		return !driver.findElements(locator).isEmpty();
	}

	public boolean isElementDisplayed(By locator){
		try{
			wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			return true;
		} catch (TimeoutException e){
			return false;
		}
	}

	public boolean isElementDisplayed(By locator, int waitingMillis){
		try{
			new WebDriverWait(driver, Duration.ofMillis(waitingMillis)).until(ExpectedConditions.visibilityOfElementLocated(locator));
			return true;
		} catch (TimeoutException e){
			return false;
		}
	}

	public boolean isElementDisplayed(WebElement element){
		try{
			wait.until(ExpectedConditions.visibilityOf(element));
			return true;
		} catch (TimeoutException e){
			return false;
		}
	}

	public boolean isElementDisplayed(WebElement element, int waitingMillis){
		try{
			new WebDriverWait(driver, Duration.ofMillis(waitingMillis)).until(ExpectedConditions.visibilityOf(element));
			return true;
		} catch (TimeoutException e){
			return false;
		}
	}

	public boolean isElementDisplayedWithBackgroundColor(WebElement element, String expectedColor){
		Color backgroundColor = Color.fromString(element.getCssValue("background-color"));
		return backgroundColor.equals(Color.fromString(expectedColor));
	}

	public boolean isElementDisplayedWithColor(WebElement element, String expectedColor){
		Color elementColor = Color.fromString(element.getCssValue("color"));
		return elementColor.equals(Color.fromString(expectedColor));
	}

	public boolean isElementNotDisplayed(By locator){
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			return false;
		} catch (TimeoutException e) {
			return true;
		}
	}

	public boolean isElementDisappeared(By locator){
		try{
			wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
			return true;
		} catch (TimeoutException e){
			return false;
		}
	}

	public boolean isElementDisappeared(By locator, int waitingMillis){
		try{
			new WebDriverWait(driver, Duration.ofMillis(waitingMillis)).until(ExpectedConditions.invisibilityOfElementLocated(locator));
			return true;
		} catch (TimeoutException e){
			return false;
		}
	}

	public boolean isElementDisappeared(WebElement element){
		try{
			wait.until(ExpectedConditions.invisibilityOf(element));
			return true;
		} catch (TimeoutException e){
			return false;
		}
	}

	public boolean isElementDisappeared(WebElement element, int waitingMillis){
		try{
			new WebDriverWait(driver, Duration.ofMillis(waitingMillis)).until(ExpectedConditions.invisibilityOf(element));
			return true;
		} catch (TimeoutException e){
			return false;
		}
	}

	public boolean isElementClickable(By by){
		try{
			wait.until(ExpectedConditions.elementToBeClickable(by));
			return true;
		} catch (TimeoutException e){
			return false;
		}
	}
}
