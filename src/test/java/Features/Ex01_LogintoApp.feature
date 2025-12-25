Feature: login to app using test data
  Scenario: S3- login to app using test data
    Given user is on login page
    When user enter username as "abc"
    And user enter password as "xyz"
    And user click on login btn
    And user enter a pin 1234
    Then home should be visible with "dfgfg" logo text
