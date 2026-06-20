package com.qc.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "email")
	WebElement emailLoc;
	
	@FindBy(id = "password")
	WebElement passLoc;
	
	@FindBy(id = "submit")
	WebElement signinBtnLoc;
	
	public void enterEmail(String uName) {
		emailLoc.clear();
		emailLoc.sendKeys(uName);
	}
	
	public void enterPass(String uPass) {
		passLoc.clear();
		passLoc.sendKeys(uPass);
	}
	
	public void clickOnSubmit() {
		signinBtnLoc.click();
	}
	
	public boolean verifyLoginTitle() {
		String actResult = driver.getTitle();
		String expResult = "Queue Codes | Log in";
		return actResult.equals(expResult);
	}
	
	public DashboardPage validLogin(String uName, String uPass) {
		enterEmail(uName);
		enterPass(uPass);
		clickOnSubmit();
		return new DashboardPage(driver);
	}
	
	public void invalidLogin(String uName, String uPass) {
		enterEmail(uName);
		enterPass(uPass);
		clickOnSubmit();
	}
}
