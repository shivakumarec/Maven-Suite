
@tag  
Feature: As a user I want to log into the application
  So that I can shop the Accessories

  
  @ShopAccessory
Scenario Outline: Login to the account and Shop Accessories 
  Given Launch the URl and land to login page
  When logged with <username> and <password>
  And  Click on login button
  And Click on managedevice link
  And Click on Shop Accessories link and select the <accessoryname>
  Then Click on continue and reach to the cart
  And Continue from checkout provide contact info and payment deatils 
  And Reach to order summar and validate you order details
  Then Get the order number and print in the console
  

  Examples:
    | username       | password     |                 accessoryname                         |
    | 100000145      | 100000145    |  Apple® Watch Series 8 GPS + Cellular, 41mm Midnight  |

    
