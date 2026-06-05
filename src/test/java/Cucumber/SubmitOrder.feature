@Tag
Feature: Purchase the order from Ecommerce Website
I want to use this template for any feature file

Background:
Given I landed on Eccomerce page

@Tag2
Scenario Outline: Positive test of submitting the order

Given  Loggedin with username<Name> and password<Password>
When   I add product <productName> to cart
And    checkout<productName> and submit the order
Then  "THANKYOU FOR THE ORDER." message is displayed on Confirmationpage

Examples:
         |Name                      |Password  | productName      |
         |alkabharti2406@gmail.com  |Ankush@123|ZARA COAT 3       |   

