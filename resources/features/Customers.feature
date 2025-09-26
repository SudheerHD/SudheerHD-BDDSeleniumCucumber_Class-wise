Feature: Customers

	#### Comments ---> Whenever we have common steps
    #### Comments ---> Then we can write in Scenario Background

	Background:
		Given User launch chrome browser
		When User open URL "https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F"
		And User enter email as "admin@yourstore.com" and password as "admin"
		And Click on Login
		Then User can view Dashboard

	@sanity
	Scenario: Add a new Customer
		####Given User launch chrome browser
		####When User open URL "https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F"
		####And User enter email as "admin@yourstore.com" and password as "admin"
		####And Click on Login
		####Then User can view Dashboard
		When User Click on Customer menu
		And Click on customer menu item
		And Click on add new button
		Then User can view Add new customer page
		When User enter customer info
		And Click on Save button
		Then User can view confimation message "The new customer has been added successfully."
		And Close browser nopCommerce demo store
	
	@regression
 	Scenario: Search Customer by EmailID
		####Given User launch chrome browser
		####When User open URL "https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F"
		####And User enter email as "admin@yourstore.com" and password as "admin"
		####And Click on Login
		####Then User can view Dashboard
		When User Click on Customer menu
		And Click on customer menu item
		And Enter Email ID
		When Click on Search button
		Then User should found email in the Search table
		And Close browser nopCommerce demo store
	
	@sanity	
	Scenario: Search Customer by Name
		####Given User launch chrome browser
		####When User open URL "https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F"
		####And User enter email as "admin@yourstore.com" and password as "admin"
		####And Click on Login
		####Then User can view Dashboard
		When User Click on Customer menu
		And Click on customer menu item
		And Enter Customer First Name
		And Enter Customer Last Name
		When Click on Search button
		Then User should found Name in the Search table
		And Close browser nopCommerce demo store
		
		