
@tag  
Feature: As a user I want to log into the application
  So that I can make a Payment

  
  @Loginflow
Scenario Outline: Login to the account and perform make a payment 
  Given Launch the URl and land to login page
  When logged with <username> and <password>
  And Click on login button
  Then I should see the dashboard

  Examples:
    | username       | password     |
    | 100000145      | 100000145    |

    
