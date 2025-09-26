package StepDefinitions;

import java.time.Duration;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageObjects.AddCustomerPage;
import PageObjects.NopCommerceLoginPage;
import PageObjects.SearchCustomerPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class NopCommerce_Steps extends BaseClass
{
	//public static WebDriver driver;  // now this common variable declared in BaseClass that we have extends here (BaseClass)
	//public static NopCommerceLoginPage lp;
	
	@Given("User launch chrome browser")
	public void user_launch_chrome_browser() 
	{
		logger=Logger.getLogger("nopCommerce"); // Added Logger
		PropertyConfigurator.configure("Log4j.properties");   // Added Logger
		
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    logger.info("********* Launching Browser **********");
	    lp = new NopCommerceLoginPage(driver);
	    
	}

	@When("User open URL {string}")
	public void user_open_url(String url) 
	{
		logger.info("********* Opening URL **********");
		driver.get(url);
	}

	@And("User enter email as {string} and password as {string}")
	public void user_enter_email_as_and_password_as(String uname, String pswd) 
	{
		logger.info("********* Providing login details **********");
		lp.setUserName(uname);
		lp.setUserPassword(pswd);  
	}

	@When("Click on Login")
	public void click_on_login() throws InterruptedException 
	{
		logger.info("********* Started Login **********");
	    lp.clickLogin();
	    Thread.sleep(3000);
	}

	@Then("Page title should be {string}")
	public void page_title_should_be(String title) throws InterruptedException 
	{
		if(driver.getPageSource().contains("Login was unsuccessful.")) // this will take full page DOM code and loop for contains match words
		{
			//System.out.println(driver.getPageSource());
			driver.close();
			logger.info("********* Login Passed **********");
			Assert.assertTrue(false); // forcefully failed test case when login was unsuccessful 
		}
		else
		{
			logger.info("********* Login Failled **********");
			Assert.assertEquals(title, driver.getTitle());
			System.out.println(driver.getTitle());
		}
	    
	}

	@When("User click on Logout link")
	public void user_click_on_logout_link() throws InterruptedException 
	{
		logger.info("********* Click On Logout Link **********");
		lp.clickLogout();
		Thread.sleep(3000);
	}
	
	@Then("Close browser nopCommerce demo store")
	public void close_browser_nop_commerce_demo_store() throws InterruptedException 
	{
		logger.info("********* Close Browser **********");
		Thread.sleep(3000);
		driver.quit();
	}
	
	//Customers feature step definitions........
	
	@Then("User can view Dashboard")
	public void user_can_view_dashboard() throws InterruptedException 
	{
		Thread.sleep(2000);
		addcust = new AddCustomerPage(driver);
		Assert.assertEquals("Dashboard / nopCommerce administration", addcust.getPageTitle());
	}

	@When("User Click on Customer menu")
	public void user_click_on_customer_menu() throws InterruptedException 
	{
	    Thread.sleep(2000);
	    addcust.ClickOnCustomersMenu();
	}

	@When("Click on customer menu item")
	public void click_on_customer_menu_item() throws InterruptedException 
	{
		Thread.sleep(2000);
		addcust.ClickOnCustomersMenuItem();
	}

	@When("Click on add new button")
	public void click_on_add_new_button() throws InterruptedException 
	{
		Thread.sleep(2000);
		addcust.ClickOnAddNew();
	}

	@Then("User can view Add new customer page")
	public void user_can_view_add_new_customer_page() throws InterruptedException 
	{
		Thread.sleep(2000);
		Assert.assertEquals("Add a new customer / nopCommerce administration", addcust.getPageTitle());
	}

	@When("User enter customer info")
	public void user_enter_customer_info() throws InterruptedException 
	{
		logger.info("********* Adding New Customer **********");
		logger.info("********* Providing Customer Details **********");
	    String email = randomstring().toString()+"@gmail.com";
	    addcust.SetEmail(email);
	    addcust.SetPassword("test123");
	    addcust.setFirstName("Sudheer");
	    addcust.setLastName("Pavan");
	    addcust.setGender("Male");
	    addcust.setCompanyName("Wellsforgo");
	    addcust.IsTaxExempted();
	    addcust.Newsletter();
	    
	    //registered - default
	    //The customer can not be in both 'guest' or 'Registered' customer role
	    //Add the customer to 'Guest' or 'Registered' customer role
	    addcust.SetCustomerRole("Guests");
	    Thread.sleep(5000);
	    
	    addcust.setManagerOfVendor("Vendor 1");
	    addcust.setAdminComment("This is for testing purpose..........");
	    
	}

	@When("Click on Save button")
	public void click_on_save_button() throws InterruptedException 
	{
		logger.info("********* Saving Customer Details **********");
	    Thread.sleep(3000);
	    addcust.ClickSave();
	}

	@Then("User can view confimation message {string}")
	public void user_can_view_confimation_message(String msg) 
	{
	    Assert.assertTrue(driver.findElement(By.tagName("body")).getText()
	    		.contains("The new customer has been added successfully."));
	}
	
	// steps for searching a customer email ID..........
	
	@When("Enter Email ID")
	public void enter_email_id() 
	{
		searchcust = new SearchCustomerPage(driver);
		searchcust.setEmail("victoria_victoria@nopCommerce.com");
	}

	@When("Click on Search button")
	public void click_on_search_button() throws InterruptedException 
	{
		logger.info("********* Searching Customer By EmailID **********");
	    searchcust.clickSearch();
	    Thread.sleep(3000);
	}

	@Then("User should found email in the Search table")
	public void user_should_found_email_in_the_search_table() 
	{
	    boolean status =  searchcust.searchCustomerByEmail("victoria_victoria@nopCommerce.com");
	    Assert.assertEquals(true, status);
	}

	// steps for searching a customer Name By using FIrst & Last Name..........
	
	@When("Enter Customer First Name")
	public void enter_customer_first_name() 
	{
		logger.info("********* Searching Customer By Name **********");
	    searchcust = new SearchCustomerPage(driver);
	    searchcust.setFirstName("Victoria");
	}

	@When("Enter Customer Last Name")
	public void enter_customer_last_name() 
	{
	    searchcust.setLastName("Terces");
	}

	@Then("User should found Name in the Search table")
	public void user_should_found_name_in_the_search_table() 
	{
		//String name = searchcust.searchCustomerByName1();
		//System.out.println(name);
		
		boolean status =  searchcust.searchCustomerByName("Victoria Terces");
		System.out.println(status);
	    Assert.assertEquals(true, status);
	}




}
