Feature: Purchase the order from Ecommerce Website
  I want to use this template for my feature file
  
  Background:
  Given I landed on Ecommerce Page
  
  #Submit Order End to End Test
  @Regression
  Scenario Outline: Positivee Test of Submitting the order
    Given I Logged in with username <email> and password <password>
    When I add product <productName> to Cart
    And Checkout <productName> and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage
    
    Examples:
      | email               | password       | productName  |
      | akshay55@gmail.com  | Akshay@12345   | ZARA COAT 3  |
      