package com.automation.stepDefinitions;

import com.automation.utils.DriverManager;
import com.automation.utils.LoggerUtil;
import com.automation.utils.WaitHelper;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class GoogleSearchSteps {
    private WebDriver driver;
    private WaitHelper waitHelper;

    @Before
    public void setUp() {
        LoggerUtil.info("Initializing WebDriver...");
        DriverManager.initializeDriver("chrome");
        driver = DriverManager.getDriver();
        waitHelper = new WaitHelper(driver);
        LoggerUtil.info("WebDriver initialized successfully");
    }

    @After
    public void tearDown() {
        LoggerUtil.info("Closing browser and cleaning up...");
        DriverManager.quitDriver();
        LoggerUtil.info("Test execution completed");
    }

    @Given("I navigate to Google homepage")
    public void iNavigateToGoogleHomepage() {
        LoggerUtil.info("Navigating to Google homepage");
        driver.get("https://www.google.com");
        LoggerUtil.info("Successfully navigated to: " + driver.getCurrentUrl());
    }

    @When("I search for {string}")
    public void iSearchFor(String searchTerm) {
        LoggerUtil.info("Searching for: " + searchTerm);
        try {
            WebElement searchBox = waitHelper.waitForElementToBeVisible(By.name("q"));
            searchBox.clear();
            searchBox.sendKeys(searchTerm);
            searchBox.sendKeys(Keys.ENTER);
            LoggerUtil.info("Search query submitted successfully");
        } catch (Exception e) {
            LoggerUtil.error("Error while searching: " + e.getMessage());
            throw e;
        }
    }

    @And("I wait for search results to load")
    public void iWaitForSearchResultsToLoad() {
        LoggerUtil.info("Waiting for search results to load...");
        try {
            waitHelper.waitForElementToBeVisible(By.id("search"));
            waitHelper.hardWait(2); // Additional wait for all results to render
            LoggerUtil.info("Search results loaded successfully");
        } catch (Exception e) {
            LoggerUtil.error("Error while waiting for results: " + e.getMessage());
            throw e;
        }
    }

    @Then("I should see search results")
    public void iShouldSeeSearchResults() {
        LoggerUtil.info("Verifying search results are displayed");
        try {
            WebElement searchResults = driver.findElement(By.id("search"));
            if (searchResults.isDisplayed()) {
                LoggerUtil.info("Search results are displayed successfully");
            } else {
                throw new AssertionError("Search results not displayed");
            }
        } catch (Exception e) {
            LoggerUtil.error("Search results verification failed: " + e.getMessage());
            throw e;
        }
    }

    @And("I extract and log search result details")
    public void iExtractAndLogSearchResultDetails() {
        LoggerUtil.info("Extracting search result details...");
        LoggerUtil.logSeparator();
        
        try {
            List<WebElement> searchResults = driver.findElements(By.cssSelector("div.g"));
            LoggerUtil.info("Total search results found: " + searchResults.size());
            LoggerUtil.logSeparator();
            
            int count = 0;
            for (WebElement result : searchResults) {
                if (count >= 5) break; // Log first 5 results
                
                try {
                    String title = result.findElement(By.cssSelector("h3")).getText();
                    String link = result.findElement(By.cssSelector("a")).getAttribute("href");
                    
                    WebElement snippetElement = null;
                    try {
                        snippetElement = result.findElement(By.cssSelector("div[data-sncf], div.VwiC3b"));
                    } catch (Exception e) {
                        // Snippet might not be available for all results
                    }
                    
                    String snippet = (snippetElement != null && !snippetElement.getText().isEmpty()) 
                                    ? snippetElement.getText() 
                                    : "No description available";
                    
                    if (!title.isEmpty() && !link.isEmpty()) {
                        count++;
                        LoggerUtil.info("Result #" + count);
                        LoggerUtil.info("Title: " + title);
                        LoggerUtil.info("Link: " + link);
                        LoggerUtil.info("Description: " + snippet);
                        LoggerUtil.logSeparator();
                    }
                } catch (Exception e) {
                    // Skip results that don't have the expected structure
                    continue;
                }
            }
            
            LoggerUtil.info("Successfully extracted " + count + " search result details");
            
        } catch (Exception e) {
            LoggerUtil.error("Error while extracting search results: " + e.getMessage());
            throw e;
        }
    }
}
