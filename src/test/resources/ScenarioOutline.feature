
Feature: Login using multiple datasets
  
  Scenario Outline: Login with different inputs
    Given login page loaded
    When user enters credentials "<username>" and "<password>"
    And user clicked on Submit button
    Then user should see the result as "<expected Result>"

Examples:
  | username | password   | expected Result                 |
  | student  | Password123| Logged In Successfully          |
  | studen   | Password123| Your username is invalid!      |
  | student  | Passwor    | Your password is invalid!      |
  |          |            | Blank inputs                   |
