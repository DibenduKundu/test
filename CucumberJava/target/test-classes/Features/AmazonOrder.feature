Feature: Amazon Order feature

	Background: 
		Given Browser is open
		Then User is login to the page by giving username and password
		And hit enter
		Then user go to Your order section

	Scenario: Amazon recent order
		Then Click on recent order
		
	Scenario: Amazon Buy again order
		Then Click on Buy again order
		
	Scenario: Amazon Not yet shipped order
		Then Click on Not yet shipped order