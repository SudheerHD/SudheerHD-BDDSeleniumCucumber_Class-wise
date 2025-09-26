package StepDefinitions;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

import PageObjects.AddCustomerPage;
import PageObjects.NopCommerceLoginPage;
import PageObjects.SearchCustomerPage;

public class BaseClass 
{
	public WebDriver driver;
	public NopCommerceLoginPage lp;
	public AddCustomerPage addcust;
	public SearchCustomerPage searchcust;
	public Logger logger;
	
	//<!-- This method used to generate random string -->
	public static String randomstring()
	{
		String generatedstring1 = RandomStringUtils.randomAlphabetic(5);
		return (generatedstring1);
	}

}
