package com.testProject.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.testProject.utils.ConfigReader;
import com.testProject.utils.ExtentManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {
    protected WebDriver driver;
    protected ExtentReports extent;
    protected ExtentTest test;
    protected static final Logger log = LogManager.getLogger(BaseTest.class);
    
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        extent = ExtentManager.getExtentReports();
    }

    @BeforeClass(alwaysRun = true)
    @Parameters({"browser"})
    public void setUp(@Optional("chrome") String browser) {
        System.setProperty("browser", browser);
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        String url = ConfigReader.get("url");
        driver.get(url);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        if (extent != null) {
            extent.flush();
        }
    }
}
