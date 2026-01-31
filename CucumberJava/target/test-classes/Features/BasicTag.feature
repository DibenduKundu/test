Feature: feature to test a basic funtion
	@Smoke
	Scenario: Validate a login working

		Given browser is open
		And user is on the page
		When user enters a text os searh page
		And hits enter
		Then user is navigated to loggedin page