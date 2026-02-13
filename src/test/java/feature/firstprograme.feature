Feature: Application Login

Background:
Given Steup entries in data base 
When  launch the browser from config variable
And  Hit the home page url of Banking site


@RegreesionTest
Scenario: Admin page defult login

Given User is on NetBanking landing page
When User is login into application with "Admin" and password "1234"
Then Home Page is displayed
And Cards are displayed

@MobileTest
#Reusable

Scenario: User page defult login

Given User is on NetBanking landing page
When User is login into application with "user" and password 0987
Then Home Page is displayed
And Cards are displayed

@SmokeTest @RegreesionTest
Scenario Outline: User page defult login

Given User is on NetBanking landing page
When User is login into application with "<Username>" and password "<Password>"
Then Home Page is displayed
And Cards are displayed

Examples:
 | Username | Password |
 |debitUser | 1235489   | 
 |rock breauty|58456|
 
 
 
 @SmokeTest 
 Scenario: User page defult signup

Given User is on pratice landing page
When User is signup into application
| kapil |
| kuhire |
| conactkapil@email.com |
|7845895864|

Then Home Page is displayed
And Cards are displayed

 
 
 
 
 
 
 
 
 
 
 
 
 
 
 