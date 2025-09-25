@smoke
Feature: Login functionality testing
Description: User should login with valid credentials 
Background: 
Given Open the browser
And pass the URL 
|https://auth.blazemeter.com/auth/realms/blazect/login-actions/registration?client_id=blazemeter&tab_id=d1h-y4IiZuU|
@Positive
Scenario: As a Blazemeter user, I want to Regester an account with valid credentials,
so that I can use the website successfully
When Click on Register button in homepage
And Enter First Name in the First Name field 
|Tasmim|
And Enter Last Name in the Last Name field 
|Rahman|
And Enter Email in the Email field 
|awasim0001@hotmail.com|
And Enter Company name in the Company field 
|Smart tech|
And Click on Register button
Then Validate that Register  is successful


@TC01 @Positive
Scenario: As a BlazeMeter user, I want to login with valid credential,
so that I can use the website
When Enter email in the email field 
|awasim0001@hotmail.com|
And  Enter password in the password field 
|Tasmim25#|
And click on login button
Then Validate that login  is successful

 @TC02 @Negative
 Scenario: As a BlazeMeter user, I want to login with invalid credential,
so that I can find the error
When Enter email in the email field 
|tasmim111@gmail.com|
And  Enter password in the password field 
|123456|
And click on login button
Then Validate that login  is not successful

@TC03 @Negative
Scenario: As a BlazeMeter user, I want to login with invalid email and valid password,
so that I can find the error
When Enter email in the email field 
|tasmim111@gmail.com  |
And  Enter password in the password field 
|Tasmim1$|
And click on login button
Then Validate that login  is not successful



@TC04 @Negative
Scenario: As a BlazeMeter user, I want to login with invalid password and valid email,
so that I can find the error
When Enter email in the email field "<email>"
|taswas21@gmail.com  |
And  Enter password in the password field "<password>"
|123456|
And click on login button
Then Validate that login  is not successful


@TC05 @Negative
Scenario: As a BlazeMeter user, I want to login with null email and valid password,
so that I can find the error
When Enter email in the email field 
||
And  Enter password in the password field 
|Tasmim1$ |
And click on login button
Then Validate that login  is not successful

@TC06 @Negative
Scenario: As a BlazeMeter user, I want to login with null email and valid password,
so that I can find the error
When Enter email in the email field 
|taswas21@gmail.com  |
And  Enter password in the password field 
||
And click on login button
Then Validate that login  is not successful

@TC07 @Negative
Scenario: As a BlazeMeter user, I want to login with null email and valid password,
so that I can find the error
When Enter email in the email field 
||
And  Enter password in the password field 
||
And click on login button
Then Validate that login is not successful

