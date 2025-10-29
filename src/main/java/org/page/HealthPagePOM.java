package org.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HealthPagePOM {

	public WebDriver driver;

	public HealthPagePOM(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Medication

	// Heading name

	@FindBy(xpath = "//h2[text()='Add Medication']")
	WebElement AddMedicationText;

	public String addMedicationText() {
	    return AddMedicationText.getText();
	}

	// Health Module left side button
	
	@FindBy(xpath = "//nav[@class='nav-links']//a[2]")
	WebElement healthModuleLeftSideIcon;

	public void leftSideHealthButton() throws InterruptedException {
		Thread.sleep(2000);
		healthModuleLeftSideIcon.click();
	}
	
	// Medication "+" button

	@FindBy(xpath = "(//i[@class='fas fa-plus plus-icon'])[1]")
	WebElement MedicationPlusButton;

	public void medicationPlusButton() {
		MedicationPlusButton.click();
	}

	// View Screen Medication 
	@FindBy(xpath = "//div[text()='Medication']")
	WebElement medication;

	public void viewScreenMedicationDirectClick() {
		medication.click();
	}

	// Medical Condition

	public void medicalCondition(String name) {

		driver.findElement(By.xpath("//mat-option//span[normalize-space(text()='" + name + "']"));
	}

	@FindBy(xpath = "//input[@formcontrolname='medicationName']")
	WebElement medicationNameInputField;

	public void medicationName(String text) {
		medicationNameInputField.clear();
		medicationNameInputField.sendKeys(text);
	}

	@FindBy(xpath = "//input[@type='number']")
	WebElement strength;

	public void strengthValue(String text) {
		strength.clear();
		strength.sendKeys(text);
	}

	@FindBy(xpath = "//div[@class='mat-mdc-select-trigger ng-tns-c18-5']")
	WebElement units;

	public void unitClickAndSelect(String name) {
		units.click();
		driver.findElement(By.xpath("//mat-option//span[normalize-space(text())='" + name + "']")).click();
	}

	@FindBy(xpath = "//label[@for='mat-select-2']")
	WebElement Frequencys;

	public void frequencyClickAndSelect(String name) {
		Frequencys.click();
		driver.findElement(By.xpath("//mat-option//span[normalize-space(text())='" + name + "']")).click();
	}

	// StartDate
	@FindBy(xpath = "(//button[@aria-label='Open calendar']//span[@class='mat-mdc-focus-indicator'])[1]")
	WebElement StartDate;

	public void startDate() {
		StartDate.click();
	}

	// EndDate
	@FindBy(xpath = "(//button[@aria-label='Open calendar']//span[@class='mat-mdc-focus-indicator'])[1]")
	WebElement EndDate;

	public void endDate() {
		EndDate.click();
	}

	@FindBy(xpath = "(//div[@class='mat-calendar-header']//span[@class='mat-ripple mat-mdc-button-ripple'])[2]")
	WebElement CalendarMonth;

	public void calendarMonthSelect() {
		CalendarMonth.click();
	}

	@FindBy(xpath = "(//div[@class='mat-calendar-header']//span[@class='mat-ripple mat-mdc-button-ripple'])[2]")
	WebElement calendarLeft;

	public void calendarLeftArrow() {
		calendarLeft.click();
	}

	@FindBy(xpath = "(//div[@class='mat-calendar-header']//span[@class='mat-ripple mat-mdc-button-ripple'])[3]")
	WebElement calendarRight;

	public void calendarRightArrow() {
		calendarRight.click();
	}

	public void daySelect(String day) {
		driver.findElement(By.xpath("//td//button//span[text()='" + day + "']")).click();
	}

	public void monthSelect(String month) {
		driver.findElement(By.xpath("//td//button//span[text()='" + month + "']")).click();
	}

	public void yearSelect(String year) {
		driver.findElement(By.xpath("//td//button//span[text()='" + year + "']")).click();
	}

	public void DateSelect(String year, String month, String day) {
		calendarMonthSelect();
		yearSelect(year);
		monthSelect(month);
		daySelect(day);
	}

	@FindBy(xpath = "//input[@formcontrolname='comment']")
	WebElement comment;

	public void commentInputField(String text) {
		comment.clear();
		comment.sendKeys(text);
	}

	@FindBy(xpath = "//span[text()='Cancel']")
	WebElement Cancelbtn;

	public void cancelButton() {
		Cancelbtn.click();
	}

	@FindBy(xpath = "//span[text()='Save']")
	WebElement Savebtn;

	public void saveButton() {
		Savebtn.click();
	}

	@FindBy(xpath = "//mat-icon[text()='close']")
	WebElement Closebtn;

	public void closeButton() {
		Closebtn.click();
	}

}
