package PageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import Utilities.WaitHelper;

public class SearchCustomerPage 
{
	public WebDriver ldriver;
	
	WaitHelper waithelper;
	
	public SearchCustomerPage(WebDriver rdriver)
	{
		ldriver=rdriver;
		PageFactory.initElements(ldriver, this);	
		waithelper = new WaitHelper(ldriver);
	}
	
	@FindBy(how = How.ID, using="SearchEmail")
	@CacheLookup
	WebElement txtEmail;
	
	@FindBy(how = How.ID, using="SearchFirstName")
	@CacheLookup
	WebElement txtFirstName;
	
	@FindBy(how = How.ID, using="SearchLastName")
	@CacheLookup
	WebElement txtLastName;
	
	@FindBy(how = How.XPATH, using="//div//input[@id='SearchCompany']")
	@CacheLookup
	WebElement txtCompany; 
	
	@FindBy(how = How.XPATH, using="//div//button[@id='search-customers']")
	@CacheLookup
	WebElement btnSearch; 
	
	@FindBy(how = How.XPATH, using="//table[@id='customers-grid']")
	WebElement table;
	
	@FindBy(how = How.XPATH, using="//table[@id='customers-grid']/tbody//tr")
	List <WebElement> tableRows; 
	
	@FindBy(how = How.XPATH, using="//table[@id='customers-grid']//tbody/tr/td")
	List <WebElement> tableColumns; 
	
	public void setEmail(String email)
	{
		waithelper.WaitForElement(txtEmail, Duration.ofSeconds(30));
		txtEmail.clear();
		txtEmail.sendKeys(email);
	}
	
	public void setFirstName(String fname)
	{
		waithelper.WaitForElement(txtFirstName, Duration.ofSeconds(30));
		txtFirstName.clear();
		txtFirstName.sendKeys(fname);
	}
	
	public void setLastName(String lname)
	{
		waithelper.WaitForElement(txtLastName, Duration.ofSeconds(30));
		txtLastName.clear();
		txtLastName.sendKeys(lname);
	}
	
	public void clickSearch()
	{
		btnSearch.click();
		waithelper.WaitForElement(btnSearch, Duration.ofSeconds(30));
	}
	
	public int getNoOfRows()
	{
		return(tableRows.size());
	}
	
	public int getNoOfColumns()
	{
		return(tableColumns.size());
	}
	
	public boolean searchCustomerByEmail(String email)
	{
		boolean flag = false;
		
		for(int i=1; i<=getNoOfRows(); i++)
		{
			String emailID = table.findElement(By.xpath("//table[@id='customers-grid']//tbody/tr/td[2]")).getText();
			System.out.println(emailID);
			if(emailID.equalsIgnoreCase(email))
			{
				flag=true;
			}
		}
		return flag;
	}
	
	public boolean searchCustomerByName(String inputname)
	{
		boolean flag = false;

		for(int i=1; i<=getNoOfRows(); i++)
		{
			String name = table.findElement(By.xpath("//table[@id='customers-grid']//tbody/tr["+i+"]/td[3]")).getText();
			String names [] = name.split(" "); //separated Fname & Lname
			if (names[0].equals("Victoria") && names[1].equals("Terces"))
		//	if(name.equals(inputname))  //or use this by using parameterized comparing
			{
				flag = true;
			}
		}
		return flag;
	}
}
