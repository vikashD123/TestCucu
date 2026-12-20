Feature: Functionality to validate page object model 
Scenario: Validate login functionality on sauce demo app using POM
Given User is on saucedemo login page 
When User enters <Username> and <Password> on login page
And clicks on login button 
Then user is navigated to sauce demo home page

Examples:

|Username|Password|
|xyz|123|
|standard_user|secret_sauce|


