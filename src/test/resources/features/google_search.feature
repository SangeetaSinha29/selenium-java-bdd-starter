
@smoke
Feature: Google Search

  Scenario: Search for a term
    Given I am on Google
    When I search for "Selenium WebDriver"
    Then I should see results
