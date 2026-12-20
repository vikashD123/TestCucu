Feature: Feature to check login functionality for heroku app 
Scenario Outline:
VAlidate login functionality for hroku app
Given user is on herokuapp login page 
When user enter valid <Username> and <Password>
And click on login button option 
Then Logout option is displayed 

Examples:
|Username|Password|
|abbdik|hjk09797789|
|tomsmith|SuperSecretPassword!|
  