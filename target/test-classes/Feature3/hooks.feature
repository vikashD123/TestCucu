

Feature: Feature to validate hook functionality of cucumber 

@Smoke
Scenario Outline:
Validate hooks functionality for cucumber on utiapp_playground

Given User is utiapp login page
When User enter <UserId> and <Password>
And hits the user login button 
Then user gets the logout option 

Examples:
|UserId|Password|
|vik|test1234|
|vik|pwd|

