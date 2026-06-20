package com.qc.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qc.pages.DashboardPage;
import com.qc.pages.LoginPage;

public class POMTest extends BaseIntegration{

	@Test(dataProvider = "loginData")
	public void doLogin(String testName, String uName, String uPass) throws InterruptedException {
		LoginPage login = new LoginPage(driver);
		if(testName.equals("Both are valid")) {
			DashboardPage dash = login.validLogin(uName, uPass);
			Assert.assertTrue(dash.verifyDashTitle());
			dash.doLogout();
		}else {
			login.invalidLogin(uName, uPass);
			Assert.assertTrue(login.verifyLoginTitle());
		}
		Thread.sleep(2000);
	}
}
