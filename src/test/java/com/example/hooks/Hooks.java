
package com.example.hooks;

import com.example.core.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before
    public void setUp(){
        String browser = System.getProperty("browser", "chrome");
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        DriverFactory.initDriver(browser, headless);
    }

    @After
    public void tearDown(Scenario scenario){
        try {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) com.example.core.DriverFactory.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "failure-screenshot");
            }
        } catch (Exception ignored) {}
        DriverFactory.quitDriver();
    }
}
