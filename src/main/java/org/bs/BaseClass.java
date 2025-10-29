package org.bs;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.page.HealthPagePOM;
import org.page.LoginPagePOM;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public static WebDriver driver;
	public static Properties prop;
	public static LoginPagePOM loginPage;
	public static HealthPagePOM healthPage;

	/** Load configuration file */
	public void loadConfig() {
		if (prop == null) {
			prop = new Properties();
			try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
				prop.load(fis);
				System.out.println("🧾 Configuration loaded successfully.");
			} catch (IOException e) {
				throw new RuntimeException("❌ Failed to load config.properties file.", e);
			}
		}
	}

	public void launchBrowser() {
		if (driver == null) {
			loadConfig();
			String browser = prop.getProperty("browser");
			if (browser.equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
			} else if (browser.equalsIgnoreCase("firefox")) {
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
			} else if (browser.equalsIgnoreCase("edge")) {
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
			} else {
				throw new RuntimeException("Browser not supported!");
			}
			driver.manage().window().maximize();
		}
		// Apply waits from config
		driver.manage().timeouts()
				.implicitlyWait(Duration.ofSeconds(Long.parseLong(prop.getProperty("implicit.wait"))));
		driver.manage().timeouts()
				.pageLoadTimeout(Duration.ofSeconds(Long.parseLong(prop.getProperty("pageLoad.timeout"))));

	}

	public void openUrl() {
		String url = prop.getProperty("Url");
		if (driver != null && url != null && !url.isEmpty()) {
			driver.get(url);
			System.out.println("🔗 Navigated to: " + url);
		} else {
			throw new RuntimeException("❌ URL not found or driver not initialized.");
		}
	}

	// 🔥 Initialize all POMs here (only once)
	public void initializePages() {
		loginPage = new LoginPagePOM(driver);
		healthPage = new HealthPagePOM(driver);

	}

	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
			System.out.println("🚪 Browser closed");
		}
	}
}
