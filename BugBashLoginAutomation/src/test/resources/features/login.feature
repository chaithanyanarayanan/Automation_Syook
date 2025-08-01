Feature: Login Functionality

  Scenario: Successful login
    Given the user is on the login page
    When the user enters valid username and password
    And clicks on the login button
    Then the user should be redirected to the dashboard

  Scenario: Failed login
    Given the user is on the login page
    When the user enters invalid username or password
    And clicks on the login button
    Then an error message should be displayed
