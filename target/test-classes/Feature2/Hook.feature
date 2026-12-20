Feature: Validate Cucumber hook functinality for OrganeHrm application

@Orange
Scenario Outline: Login Functionality for orangehrm application 

Given User is on Login page of OrangeHRM application 
When User add valid <UserId> and <Password> to the application 
And  hit the login option to the application 
Then user should be moved to home page 

Examples:
|UserId|Password|
|adminxyz|admin123|
|Admin|admin123|

