#Author: your.email@your.domain.com
Feature: Feature to check Login Functionality
Scenario: Login with valid credentials
    Given user launch chrome browser
    And user opens url "https://opensource-demo.orangehrmlive.com/"
    When user enters email as "Admin" and password as "admin123"
    And click login
    Then Page Title should be "Dashboard /nopCommerce administartion"
    When user click on Logout link
    And close browser