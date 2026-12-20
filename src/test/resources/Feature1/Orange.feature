Feature: Feature to test Orange hrm application login functionality
Scenario Outline: Validate orangehrm application login with valid and invalid credentials

Given User launch Orangehrm applicacation 
When User enter valid <UseId> and <PassId>
And Click on  login option in orangehrm app
Then User should be navigated to orangehrm profile page successfully 

Examples:

|UseId|PassId|
|Admi|12344|
|Admin|admin123|


