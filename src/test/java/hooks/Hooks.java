package hooks;

import org.bs.BaseClass;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;

public class Hooks extends BaseClass
{

	@BeforeAll
    public static void globalSetUp() {
     
		   BaseClass base = new BaseClass();
	        base.launchBrowser();
	        base.openUrl();
	        base.initializePages();

	        // Perform login once at the beginning
	        System.out.println("🔐 Performing login...");
	        String username = prop.getProperty("username");
	        String password = prop.getProperty("password");
	        loginPage.enterUsername(username);
	        loginPage.enterPassword(password);
	        loginPage.clickLogin();

	        System.out.println("✅ Logged in successfully. Setup complete.");
    }

	@AfterAll
    public static void globalTearDown() {
        if (driver != null) {
            System.out.println("🧹 Closing browser after all tests...");
            driver.quit();
            driver = null;
        }
	}
	}



