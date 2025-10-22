Feature: Login Function

Background: 
Given user in on login page

Scenario: Valid Login
 When user enters username "student" and password "Password123"
 And user clicks on Submit button
 Then user is navigated to a page
 
 Scenario: Invalid Username
 When user enters username "stude" and password "Password123"
 And user clicks on Submit button
 Then error message is generated "Your username is invalid!"
 
 Scenario: Invalid Password
 When user enters username "student" and password "Password"
 And user clicks on Submit button
 Then error message is generated "Your password is invalid!"
 
 Scenario: Blank inputs
 When user clicks on Submit button
 Then error message is generated "Both username and password are empty" 