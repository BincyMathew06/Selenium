

Feature: Feature to check Login Functionality
 
  @smoketest
  Scenario: check Login is successfull with valid credentials
    Given user is on login page
    When user enters username and password
    And clicks on login button
    Then user is navigated to Home Page
