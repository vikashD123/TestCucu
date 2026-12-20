
Feature: Feature to background funnctionality for orangehrm app

Background: Validate background functionality 
Given user is on orangehrm application login page 
When user enter user and pass
And hit enter then user is navigated to homepage 

Scenario: Profile dropdown validation 
Given user is able to see profile dropdown 
When user click drop down 
Then logout option is available 

Scenario: To validate logout option working as expected 
Given when user click logout option from dropdown
Then user is navigated to login page of orange hrm page 



