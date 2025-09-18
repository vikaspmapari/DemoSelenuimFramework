package com.testProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.testProject.utils.WaitUtils;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DashboardPage {
    private WebDriver driver;

    @FindBy(xpath = "//*[text()='Managed Applications']//following::h1[1]")
    private WebElement managedApplicationsCount;

    @FindBy(xpath="//*[@class='apphome_cloudEagleLogoVisible__YC2ZQ']//following::span[1]")
    private WebElement clickDashboard;
    
    @FindBy(xpath = "//*[text()='Managed Applications']")
    private WebElement clickManagedApplications;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public int getManagedApplicationsCountFromDashboard() {
    	 WaitUtils.getWait(driver).until(ExpectedConditions.visibilityOf(clickDashboard));
    	 clickDashboard.click();
        WaitUtils.getWait(driver).until(ExpectedConditions.visibilityOf(managedApplicationsCount));
        String text = managedApplicationsCount.getText().trim();
        String digits = text.replaceAll("[^0-9]", "");
        if (digits.isEmpty()) return 0;
        return Integer.parseInt(digits);
    }

    public ApplicationsPage clickManagedApplicationsCard() {
        WaitUtils.getWait(driver).until(ExpectedConditions.elementToBeClickable(clickManagedApplications));
        clickManagedApplications.click();
        return new ApplicationsPage(driver);
    }
}
