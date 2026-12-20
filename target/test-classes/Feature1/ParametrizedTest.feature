Feature: Feature to test parametrized testing for Herokuapp login functionality.

Scenario Outline: Validate Heroku app login functionality with valid invalid data set

Given User launch Heroku app 
When User add heroku app login <Username> and <Password>
And clicks on heroku app login button
Then user gets into secure area for valid credentilas


Examples: 

|Username|Password|
|MithaliSinha|Tomhood123|
|tomsmith|SuperSecretPassword!|