package com.testProject.pages;

import com.testProject.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.testProject.utils.WaitUtils;

public class LoginPage {
    private WebDriver driver;

    @FindBy(name = "emailField")
    private WebElement usernameInput;

    @FindBy(name = "passField")
    private WebElement passwordInput;

    @FindBy(xpath = "//*[text()='Sign in']")
    private WebElement loginButton;

    @FindBy(css = ".login-error")
    private WebElement loginError;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public void enterUsername(String username) {
        WaitUtils.getWait(driver).until(ExpectedConditions.visibilityOf(usernameInput));
        usernameInput.clear();
        usernameInput.sendKeys(username);
    }

    public void enterPassword(String password) {
        WaitUtils.getWait(driver).until(ExpectedConditions.visibilityOf(passwordInput));
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickLogin() {
        WaitUtils.getWait(driver).until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }

    public DashboardPage loginAsValidUser() {
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new DashboardPage(driver);
    }

    public boolean isLoginErrorShown() {
        try {
            return loginError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
