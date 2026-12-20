Feature:  feature for facebook login functionality 

Scenario: facebook login functionality using valid credentials 

Given when user is on facebook login page
When user provide valid Facebook userId and PassId
And click on  login option 
Then user is navigated to users profile page 
