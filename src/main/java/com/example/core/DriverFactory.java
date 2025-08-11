
package com.example.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static void initDriver(String browser, boolean headless){
        if(browser == null || browser.isEmpty()) browser = "chrome";
        switch(browser.toLowerCase()){
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions fopts = new FirefoxOptions();
                if(headless) fopts.addArguments("-headless");
                tlDriver.set(new FirefoxDriver(fopts));
                break;
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions copts = new ChromeOptions();
                if(headless) copts.addArguments("--headless=new");
                copts.addArguments("--window-size=1366,768");
                tlDriver.set(new ChromeDriver(copts));
        }
    }

    public static WebDriver getDriver(){
        return tlDriver.get();
    }

    public static void quitDriver(){
        if(tlDriver.get()!=null){
            tlDriver.get().quit();
            tlDriver.remove();
        }
    }
}
