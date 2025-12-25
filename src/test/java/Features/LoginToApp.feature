Feature: Login to Application Feature
  Scenario: S1- login to app using valid credentials
    Given user is on login page
    When user enter username
    And user enter password
    And user click on login btn
    Then Homepage should be visible

    Scenario: S2- Login to app using invalid credentials
      Given user is on login page
      When user enter username
      When user enters invalid username
      When user enter password
      When user enters invalid password
      Then user click on login btn
