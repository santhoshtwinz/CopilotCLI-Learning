Feature: Google Search Functionality
  As a user
  I want to search for items on Google
  So that I can find relevant information

  Scenario: Search for tshirt on Google
    Given I navigate to Google homepage
    When I search for "tshirt"
    And I wait for search results to load
    Then I should see search results
    And I extract and log search result details
