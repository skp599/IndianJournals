Feature: Login functionality using Excel data

  Scenario: Verify login with Excel driven data
    Given user is on login page
    When user logs in using excel data
    Then login result should be validated
