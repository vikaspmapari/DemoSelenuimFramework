package com.testProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.testProject.utils.WaitUtils;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ApplicationsPage {
    private WebDriver driver;

    @FindBy(xpath = "//div[@class='tooltip-wrapper']")
    private WebElement appCount;


    public ApplicationsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public int countApplications() {
        WebElement element = WaitUtils.getWait(driver).until(ExpectedConditions.visibilityOf(appCount));
        return Integer.parseInt(element.getText().replaceAll("^([0-9]+).*", "$1"));
    }
}
