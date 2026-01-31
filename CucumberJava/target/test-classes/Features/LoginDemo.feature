#Dibendu
 
 Feature: Test a simple login test
 	
 	Scenario Outline: Check login is successful with right id password
 	
 		Given user is on login page
 		When user enters text on "<username>" and "<password>" box
 		Then clicks on login button
 		And user is navigated to logged in page
 		
 		Examples:
 		 | username | password |
 		 | student | Password123 |
 		 | test | test |
