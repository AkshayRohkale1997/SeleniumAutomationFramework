Feature: Error Validation
  I want to use this template for my feature file.
  
  Background:
  Given I landed on Ecommerce Page
  
  
  #Login Error validation Test
  @ErrorValidation
  Scenario Outline:
  When I Logged in with username <email> and password <password>
  Then "Incorrect email or password." message is displayed on Login Page
  
  Examples:
    | email               | password      |
    | akshay555@gmail.com | Akshay@123455 |
   
   
  #Product Error Validation Test
  @ErrorValidation
  Scenario Outline:
  Given I Logged in with username <email> and password <password>
  When I add product <productName> to Cart
  Then Correct product <productName> is added into Cart
  
  Examples:
      | email               | password       | productName  |
      | akshay55@gmail.com  | Akshay@12345   | ZARA COAT 3  |
  
  
  #Cupon Error Validation Test
  @ErrorValidation
  Scenario Outline:
  Given I Logged in with username <email> and password <password>
  When I add product <productName> to Cart and checkout
  Then Enter invalid cupon <cuponCode> and validate cupon error 
  
  Examples:
      | email               | password       | productName  | cuponCode   |
      | akshay55@gmail.com  | Akshay@12345   | ZARA COAT 3  | Ak55        |
  