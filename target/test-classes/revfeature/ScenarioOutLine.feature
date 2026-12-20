Feature: Feature to test scenario outline for opensauce application 
Scenario Outline: Validate login functionality for opensauce
Given User is on opensauce application 
When User add credentials <username> and <password> 
And hits login button 
Then user is moved to profile page of opensauce

Examples:

|username|password|
|vikas|admon|
|Admin|admin123|

