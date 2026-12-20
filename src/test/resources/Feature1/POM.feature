Feature: Feature to validate login functionality using POM model

Scenario Outline: Validate login functionality using page object 

Given User launch Orangehrm applicacation using POM 
When User enter <username> and <password> using POM
And click on orange hrm login option 
Then user is navigate to orangehrm profile page

Examples:
|username|password|
|admin|admin1234|
|Admin|admin123|