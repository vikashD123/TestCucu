Feature: Feature to validate background functionality on saucedemo app

Background: User is Login page of suacedemo application
Given User enter userId and passId on sauce demo application 
When click on login option of saucedemo 
Then user is moved to saucedemo home page 

Scenario: when user is on home page  
Given user see add to cart option is available 
When user select any item by clicking on add to cart option 
Then selected item moved to cart

Scenario: when user click on cart option 
Given user click on cart option 
Then user should  see item  in the cart



 