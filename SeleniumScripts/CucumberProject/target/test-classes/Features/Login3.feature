
@tag
Feature: Feature to check Login Functionality

Background: repeat the steps
Given user launch chrome browser
And user opens url "https://opensource-demo.orangehrmlive.com/"

  @smoketest
  Scenario: login with valid credentials
    Given user launch chrome browser
    And user opens url "https://opensource-demo.orangehrmlive.com/"
    And user enters username as "Admin" and password as "admin123"
    Then click login
    And when user clicks on logout
    Then close browser

   @regressiontest
  Scenario Outline: login data driven
    Given user launch chrome browser
    And user opens url "https://opensource-demo.orangehrmlive.com/"
    And user enters username as "<email>" and password as "<password>"
    Then click login
    And when user clicks on logout
    Then close browser  
    
    Examples:
    
    |email|password|
    |Admin|admin123|
    |Admin|admin123|