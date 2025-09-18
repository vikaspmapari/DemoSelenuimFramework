package com.testProject.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class WaitUtils {
    public static WebDriverWait getWait(WebDriver driver) {
        int seconds = ConfigReader.getInt("implicit.wait.seconds", 10);
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }
}
