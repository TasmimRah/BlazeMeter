@smoke
Feature: Login functionality testing
Description: User should login with valid credentials 
Background: 
@positive @TC01
Scenario Outline: As a Blazemeter user, I want to Regester an account with valid credentials,
so that I can use the website successfully
Given Open the browser
And pass the URL "<URL>"
And click on login button in homepage
When Click on Register button in homepage
And Enter First Name in the First Name field "<FirstName>"
And Enter Last Name in the Last Name field "<LastName>"
And Enter Email in the Email field "<Email>"
And Enter Company name in the Company field "<Company>"
And Click on Register button
Then Validate that Register  is successful
Examples:
|URL                        |FirstName|LastName|Email                 |Company  |
|https://www.blazemeter.com/|Tasmim   |Rahman  |awasim0001@hotmail.com|Smart tech|
|https://www.blazemeter.com/|Tasmim   |Rahman  |taswas21@gmail.com    |Smart tech|
@TC02 @Positive
Scenario Outline: As a BlazeMeter user, I want to login with valid credential,
so that I can use the website
Given Open the browser
And pass the URL "<URL>"
And click on login button in homepage
When Enter email in the email field "<Email>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login  is successful
Examples:
|URL                        |Email              |Password|
|https://www.blazemeter.com/|taswas21@gmail.com |Tasmim1$|
 @TC03 @Negative
Scenario Outline: As a BlazeMeter user, I want to login with invalid credential,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
And click on login button in homepage
When Enter email in the email field "<Email>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login  is not successful
Examples:
|URL                        |Email              |Password|
|https://www.blazemeter.com/|tasmim111@gmail.com|123456  |

@TC04 @Negative
Scenario Outline: As a BlazeMeter user, I want to login with invalid email and valid password,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
And click on login button in homepage
When Enter email in the email field "<Email>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login  is not successful

Examples:
|URL                        |Email              |Password|
|https://www.blazemeter.com/|tasmim111@gmail.com|Tasmim1$|

@TC05 @Negative
Scenario: As a BlazeMeter user, I want to login with invalid password and valid email,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
And click on login button in homepage
When Enter email in the email field "<Email>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login  is not successful
Examples:
|URL                        |Email              |Password|
|https://www.blazemeter.com/|taswas21@gmail.com |123456  |

@TC06 @Negative
Scenario: As a BlazeMeter user, I want to login with null email and valid password,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
And click on login button in homepage
When Enter email in the email field "<Email>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login  is not successful
Examples:
|URL                        |Email |Password|
|https://www.blazemeter.com/|      |Tasmim1$|


@TC07 @Negative
Scenario: As a BlazeMeter user, I want to login with null email and valid password,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
And click on login button in homepage
When Enter email in the email field "<Email>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login  is not successful
Examples:
|URL                        |Email              |Password|
|https://www.blazemeter.com/|taswas21@gmail.com |        |


@TC08 @Negative
Scenario: As a BlazeMeter user, I want to login with null email and valid password,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
And click on login button in homepage
When Enter email in the email field "<Email>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login  is not successful
Examples:
|URL                        |Email|Password|
|https://www.blazemeter.com/|     |        |







