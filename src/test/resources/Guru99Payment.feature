@functional 
Feature: Guru99 Website Payment Gateway testing
Description: User should have access to a browser and URL to the Guru99 Website
#Background:
@TC1 @smoke
Scenario Outline: As a user, I want to go to the Guru99 Website, 
so that I can purchase four baby toys from the Website
and get the associate order ID number

Given Open the browser
And Pass the Guru99 website URL "<URL>"
When Click on Quantity and Select Quantity 
And Click on cross on the Pop-Up window
And Click on BUY NOW button
And Pass on Card Number "<CardNo>"
And Select the Expiration Month
And Select the Expiration Year
And Pass CVV code "<CVV>"
And Click on Pay button
Then Validate Payment is Successfull 
And Validate Order ID is Visible
And Get the Order ID number
Given Quit all browser

Examples: 
|URL                                               |CardNo            |CVV  |
|https://demo.guru99.com/payment-gateway/index.php |1111222211112222  |538  | 



