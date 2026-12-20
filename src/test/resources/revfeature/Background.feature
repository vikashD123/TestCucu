Feature: Feature to validate "Background" functionality for cucumber


Background: Login and logout functionality for orangehrm app credentials
Given user is on orange-hrm login page
When user add userId and passwords details 
And hit the login button 


Scenario: validate user navigated to home successfully 
Given user see profile dropdown 
Then user is navigated to home page successfully 

Scenario: Validate user gets logout successfully 
When user click on profile dropdown 
Then user should be move login page successfully 




