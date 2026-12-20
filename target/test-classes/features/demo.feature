#Author Vikash 
#this testing is to validate the oangerhrm application login functionality


Feature: feature for Login functionality of the application

Scenario: login functionality with valid creadentials

Given user is on login page
When user enters valid username and password
And click on login button
Then user is navigated to home page

 
  
