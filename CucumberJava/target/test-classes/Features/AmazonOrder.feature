Feature: Amazon Order feature

	Background: 
		Given Browser is open
		Then User is login to the page by giving username and password
		And hit enter
		Then Search a phone

	Scenario: click on searcch
		Then Click on search button
		
	Scenario: Amazon Buy again order
		Then Click on Buy again order
		
	Scenario: Amazon Not yet shipped order
		Then Click on Not yet shipped order