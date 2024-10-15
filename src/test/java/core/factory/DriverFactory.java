package core.factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.io.File;
import java.util.HashMap;

import static core.constants.FrameworkConstants.BROWSER_CHROME;
import static core.constants.FrameworkConstants.BROWSER_FIREFOX;
import static core.constants.FrameworkConstants.BROWSER_SAFARI;
import static core.constants.FrameworkConstants.BROWSER_EDGE;

public class DriverFactory {

	public static WebDriver initializeDriver(String browser) {
		WebDriver driver;

		switch (browser) {

		case BROWSER_CHROME: {
			WebDriverManager.chromedriver().setup();
			HashMap<String, Object> chromePrefs = new HashMap<>();
			chromePrefs.put("download.default_directory", System.getProperty("user.dir") + File.separator + "download-results");
			ChromeOptions options = new ChromeOptions();
//			options.addArguments("--headless");
			options.addArguments("--remote-allow-origins=*");
			options.setExperimentalOption("prefs", chromePrefs);
			driver = new ChromeDriver(options);
			break;
		}
		case BROWSER_FIREFOX: {
			WebDriverManager.firefoxdriver().driverVersion("0.32.0").setup();
			driver = new FirefoxDriver();
			break;
		}
		case BROWSER_SAFARI: {
			WebDriverManager.safaridriver().setup();
			driver = new SafariDriver();
			break;
		}
		case BROWSER_EDGE: {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;
		}
		default:
			throw new IllegalStateException("INVALID BROWSER: " + browser);
		}
		driver.manage().window().maximize();
		return driver;
	}
}
