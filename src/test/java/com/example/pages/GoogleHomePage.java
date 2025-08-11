
package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class GoogleHomePage {
    private WebDriver driver;
    private By searchBox = By.name("q");

    public GoogleHomePage(WebDriver driver){
        this.driver = driver;
    }

    public void open(String baseUrl){
        driver.get(baseUrl);
    }

    public void search(String query){
        WebElement box = driver.findElement(searchBox);
        box.clear();
        box.sendKeys(query);
        box.sendKeys(Keys.ENTER);
    }

    public boolean resultsShown(){
        return driver.getTitle().toLowerCase().contains("google");
    }
}
