Feature: Application Login

Background:
Given Steup entries in data base 
When  launch the browser from config variable
And  Hit the home page url of Banking site


@RegreesionTest @NetBanking
Scenario: Admin page defult login

Given User is on NetBanking landing page
When User is login into application with "Admin" and password "1234"
Then Home Page is displayed
And Cards are displayed


@SmokeTest @RegreesionTest @Mortgauge
Scenario Outline: User page defult login

Given User is on NetBanking landing page
When User is login into application with "<Username>" and password "<Password>"
Then Home Page is displayed
And Cards are displayed

Examples:
 | Username | Password |
 |debitUser | 1235489   | 
 |rock breauty|58456|
 

 
 
 
 
 
 
 
 
 
 
 
 
 
 
 