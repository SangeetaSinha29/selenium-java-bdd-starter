
package com.example.steps;

import com.example.core.ConfigReader;
import com.example.core.DriverFactory;
import com.example.pages.GoogleHomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class GoogleSteps {

    private GoogleHomePage google;

    @Given("I am on Google")
    public void i_am_on_google() {
        google = new GoogleHomePage(DriverFactory.getDriver());
        google.open(ConfigReader.getBaseUrl());
    }

    @When("I search for {string}")
    public void i_search_for(String query) {
        google.search(query);
    }

    @Then("I should see results")
    public void i_should_see_results() {
        Assert.assertTrue(google.resultsShown(), "Expected results page to be displayed");
    }
}
