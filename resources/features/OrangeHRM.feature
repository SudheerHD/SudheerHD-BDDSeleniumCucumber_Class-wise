Feature: OrangeHRM Login
	
	Scenario: Logo presence on orangeHRM home page
	
		Given I launch chrome browser
		When I open OrangeHRM home page
		Then I verify that logo present at home page
		And Close browser of OrangeHRM