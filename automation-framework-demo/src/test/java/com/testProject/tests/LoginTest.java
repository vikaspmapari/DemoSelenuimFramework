package com.testProject.tests;

import com.testProject.pages.LoginPage;
import com.testProject.base.BaseTest;
import com.testProject.pages.DashboardPage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
	private static final Logger logger = LogManager.getLogger(LoginPage.class);
	
    @Test(groups = {"smoke", "regression"}, description = "Valid login flow")
    public void validLoginTest() {
        logger.info("Login Test -> LoginPage");
        LoginPage login = new LoginPage(driver);
        logger.info("Dashboard Page test -> loginAsValidUser");
        DashboardPage dashboard = login.loginAsValidUser();

        logger.info("Dashboard Page test-> getManagedApplicationsCountFromDashboard");
        int count = dashboard.getManagedApplicationsCountFromDashboard();
        logger.info("Managed Applications count on dashboard: " +count);
        logger.info("Dashboard loaded");
        Assert.assertTrue(count >= 0, "Dashboard loaded and count obtained.");
    }
}
