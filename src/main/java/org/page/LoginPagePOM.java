package org.page;

import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePOM {

	WebDriver driver;

	// constructor
	public LoginPagePOM(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// locators

	@FindBy(xpath = "//input[@formcontrolname='email']")
	WebElement usernameField;

	@FindBy(xpath = "//input[@formcontrolname='password']")
	WebElement passwordField;

	@FindBy(xpath = "//button[@class='login-button']")
	WebElement loginButton;

	// actions
	public void enterUsername(String username) {
		usernameField.clear();
		usernameField.sendKeys(username);
	}

	public void enterPassword(String password) {
		passwordField.clear();
		passwordField.sendKeys(password);
	}

	public void clickLogin() {
		loginButton.click();
	}

	public boolean isValidEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			System.out.println("❌ Email is required");
			return false;
		}
		String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
		boolean valid = Pattern.matches(regex, email);
		if (!valid)
			System.out.println("⚠️ Invalid email format: " + email);
		else
			System.out.println("✅ Valid email");
		return valid;
	}

	public boolean isValidPassword(String password) {
		if (password == null || password.trim().isEmpty()) {
			System.out.println("❌ Password is required");
			return false;
		}
		// At least 6 chars, one letter, one digit
		String regex = "^(?=.*[A-Za-z])(?=.*\\d).{6,}$";
		boolean valid = Pattern.matches(regex, password);
		if (!valid)
			System.out.println("⚠️ Invalid password format: " + password);
		else
			System.out.println("✅ Valid password");
		return valid;
	}

	public boolean isLoginSuccessful() {
	    try {
	        // Wait briefly for either dashboard or error message
	        Thread.sleep(2000); // can be replaced with explicit wait

	        String currentUrl = driver.getCurrentUrl();

	        // ✅ Success condition (URL changes or dashboard element appears)
	        if (currentUrl.contains("dashboard")) {
	            System.out.println("✅ Login successful. Navigated to: " + currentUrl);
	            return true;
	        }

	        // ⚠️ Failure condition: still on login page
	        if (currentUrl.contains("login")) {
	            try {
	                String errorText = driver.findElement(By.id("errorMessage")).getText();
	                System.out.println("❌ Login failed with message: " + errorText);
	            } catch (Exception e) {
	                System.out.println("❌ Login failed: invalid credentials or same page.");
	            }
	            return false;
	        }

	        // Fallback
	        System.out.println("⚠️ Unexpected page: " + currentUrl);
	        return false;

	    } catch (Exception e) {
	        System.out.println("⚠️ Exception in login check: " + e.getMessage());
	        return false;
	    }
	}


}
