package core.hooks;

import core.context.TestContext;
import core.factory.DriverFactory;
import core.utils.ConfigLoader;
import core.utils.CustomSoftAssert;
import core.utils.ZipUtils;
import io.cucumber.java.*;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import static core.constants.FrameworkConstants.*;

public class MyHooks {

	private WebDriver driver;
	private final TestContext context;

	public MyHooks(TestContext context) {
		this.context = context;
	}

	@BeforeAll()
	public static void beforeSuiteSetUp() {
		File allureFolder = new File("allure-results/");
		allureFolder.mkdir();
		Properties envData = new Properties();
		envData.put("OS", System.getProperty("os.name"));
		envData.put("Test URL", ConfigLoader.getInstance().getBaseUrl());
		envData.put("Browser", System.getProperty(PARAMETER_BROWSER, BROWSER_CHROME));

//		// Handle the cookie consent pop-up
//		WebDriver driver = new ChromeDriver();
//		handleCookieConsent(driver);

		try{
			FileOutputStream outputStrem = new FileOutputStream("allure-results/environment.properties");
			envData.store(outputStrem, "Environment properties data for Allure Report");}
		catch(IOException ignored){}
	}

//	public static void handleCookieConsent(WebDriver driver) {
////		// Create an explicit wait
////		WebDriverWait wait = new WebDriverWait(driver,20);
//
//		// Create an explicit wait with a Duration
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		try {
//			// Wait for the cookie consent pop-up to be visible and locate the "Allow All" button
//			WebElement allowAllButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id=\"CybotCookiebotDialog\"]/div/div[4]/div[1]/div[2]/button[4]")));
//
//			// Click the "Allow All" button
//			allowAllButton.click();
//
//			// Optionally wait for the pop-up to disappear
//			wait.until(ExpectedConditions.invisibilityOf(allowAllButton));
//		} catch (Exception e) {
//			System.out.println("Cookie consent pop-up not found or not clickable.");
//		}
//	}

	@Before
	public void before(Scenario scenario) {
		System.out.println(
				"BEFORE: THREAD ID : " + Thread.currentThread().getId() + "," + "SCENARIO NAME: " + scenario.getName());
		driver = DriverFactory.initializeDriver(System.getProperty(PARAMETER_BROWSER, BROWSER_CHROME));
		context.driver = driver;
		context.softAssertion = new CustomSoftAssert(driver);
		context.clientJourneyContext.createJourneySuccessful = false;
		context.clientJourneyContext.onboardJourneySuccessful = false;
	}

	@After(order = 2)
	public void afterEach() {
		context.softAssertion.assertAll();
	}

	@After(order = 1)
	public void after(Scenario scenario) {
		System.out.println(
				"AFTER: THREAD ID : " + Thread.currentThread().getId() + "," + "SCENARIO NAME: " + scenario.getName());
		if (context.clientJourneyContext.createJourneySuccessful && !context.clientJourneyContext.onboardJourneySuccessful){
			Allure.addAttachment("Journey details: ","- Client Name: "+context.clientJourneyContext.getPrimaryApplicantName()+
					"\n- Journey Quote ID: "+context.clientJourneyContext.getQuoteReferenceID());
		} else if (context.clientJourneyContext.onboardJourneySuccessful){
			Allure.addAttachment("Journey details: ","- Client Name: "+context.clientJourneyContext.getPrimaryApplicantName()+
					"\n- Journey Quote ID: "+context.clientJourneyContext.getQuoteReferenceID()+
					"\n- Policy Reference ID: "+context.clientJourneyContext.getPolicyReferenceID());

		}
		if (scenario.isFailed()) {
			byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenshot, "image/png", scenario.getName());
			Allure.addAttachment("Page Screenshot", new ByteArrayInputStream(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES)));
		}
		driver.quit();
	}

	@AfterAll
	public static void afterAll() {
		//ZipUtils.zip();
	}
}
