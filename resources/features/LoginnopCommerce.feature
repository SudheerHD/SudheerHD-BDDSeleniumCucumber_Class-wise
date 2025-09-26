 Feature: Login

	@regression
	Scenario: Successful Login with valid credentials
	
		Given  User launch chrome browser
		When User open URL "https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F"
		And User enter email as "admin@yourstore.com" and password as "admin"
		And Click on Login
		Then Page title should be "Dashboard / nopCommerce administration"
		When User click on Logout link
		Then Page title should be "nopCommerce demo store. Login"
		And Close browser nopCommerce demo store
	
	@sanity
	Scenario Outline: Login Data Driven 
	
		Given  User launch chrome browser
		When User open URL "https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F"
		And User enter email as "<email>" and password as "<password>"
		And Click on Login
		Then Page title should be "Dashboard / nopCommerce administration"
		When User click on Logout link
		Then Page title should be "nopCommerce demo store. Login"
		And Close browser nopCommerce demo store
	
	Examples:
		| email | password |
		| admin@yourstore.com | admin |
		| wrongusername@gmail.com | wrongpassword |