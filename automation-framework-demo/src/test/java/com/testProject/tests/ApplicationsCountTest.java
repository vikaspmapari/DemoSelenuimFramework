package com.testProject.tests;

import com.testProject.pages.ApplicationsPage;
import com.testProject.pages.DashboardPage;
import com.testProject.pages.LoginPage;
import com.testProject.base.BaseTest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApplicationsCountTest extends BaseTest {

    @Test(groups = {"regression"}, description = "Dashboard managed applications count matches Applications page list")
    public void managedApplicationsCountShouldMatchApplicationsPage() {
    	final Logger logger = LogManager.getLogger(BaseTest.class);
    	logger.info("Verify dashboard count equals actual apps listed on Applications page");

    	logger.info("1) Login -> LoginPage ");
        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = login.loginAsValidUser();
        logger.info("Logged in successfully");

        logger.info("2) Capture number on Dashboard -> getManagedApplicationsCountFromDashboard ");
        int countFromDashboard = dashboard.getManagedApplicationsCountFromDashboard();
        logger.info("countFromDashboard: " + countFromDashboard);

        logger.info("3) Click the Managed Applications card to navigate to Applications page -> clickManagedApplicationsCard ");
        ApplicationsPage applicationsPage = dashboard.clickManagedApplicationsCard();
        logger.info("Navigated to Applications page");

        logger.info("4) Count total number listed on Applications page -> countApplications ");
        int countFromApplicationPage = applicationsPage.countApplications();
        logger.info("countFromApplicationPage: " + countFromApplicationPage);

       logger.info("5) Assert equality ");
        Assert.assertEquals(countFromDashboard, countFromApplicationPage,
                "The number shown on Dashboard and the total applications listed must match.");
    }
}
