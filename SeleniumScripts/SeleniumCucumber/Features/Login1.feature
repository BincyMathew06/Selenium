#Author: your.email@your.domain.com
Scenario: Login with valid credentials
    Given user launch chrome browser
    #And user opens url "http://admin-demo.nopcommerce.com/login"
    And user opens url https://opensource-demo.orangehrmlive.com/
    #When user enters email as "admin@yourstore.com" and password as "admin"
    When user enters email as "Admin" and password as "admin123"
    And click login
    Then Page Title should be "Dashboard /nopCommerce administartion"
    When user click on Logout link
    Then Page Title should be "Your store.login"
    And close browser