
Feature: to validate hooks functionality 

Scenario: Hooks functionality for Sauce demo app
Given user is on sauce demo login app 
When user put <UserID> and <PassID> at login page
And clicks the login_button 
Then User is moved to swag labs page 

Examples: 
|UserID|PassID|
|srtui|kjkjg1234|
|standard_user|secret_sauce|