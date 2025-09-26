package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByCssSelector;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddCustomerPage 
{
	public WebDriver ldriver;
	public AddCustomerPage(WebDriver rdriver)
	{
		ldriver=rdriver;
		PageFactory.initElements(ldriver, this);	
	}
	
	By lnkCustomers_menu = By.xpath("//p[contains(text(),'Customers')]/parent::a[@href='#']");
	By lnkCustomers_menuitem = By.xpath("//a[@href='/Admin/Customer/List']//p");
	
	By btnAddNew = By.xpath("//div//a[@class='btn btn-primary']");
	
	By txtEmail = By.xpath("//div//input[@id='Email']");
	By txtPassword = By.xpath("//div//input[@id='Password']");
	
	By txtFirstname = By.xpath("//div//input[@id='FirstName']");
	By txtLastname = By.xpath("//div//input[@id='LastName']");
	
	By rdbtnMale = By.xpath("//div//input[@id='Gender_Male']");
	By rdbtnFemale = By.xpath("//div//input[@id='Gender_Female']");
	
	By txtCompany = By.xpath("//div//input[@id='Company']");
	
	By ckbxIsTaxExempt = By.xpath("//div//input[@id='IsTaxExempt']");
	
	By fieldNewsletter = By.xpath("//span[@class='select2-selection select2-selection--multiple']");
	By drplstNewsletter = By.xpath("//ul//li[@class='select2-results__option select2-results__option--highlighted']");
	
	//By drpCustomerRole = By.xpath("//span[@class='select2-selection select2-selection--multiple']//ul//li[@title='Registered']");
	By drpCustomerRole = By.xpath("//ul//li[@title='Registered']//span[@class='select2-selection__choice__remove']");
	By LstItmAdministrators = By.xpath("//span[@class='select2-results']//ul//li[contains(text(),'Administrators')]");
	By LstItmForumModerators = By.xpath("//span[@class='select2-results']//ul//li[contains(text(),'Forum Moderators')]");
	By LstItmRegistered = By.xpath("//span[@class='select2-results']//ul//li[contains(text(),'Registered')]");
	By LstItmGuests = By.xpath("//span[@class='select2-results']//ul//li[contains(text(),'Guests')]");
	By LstItmVendors = By.xpath("//span[@class='select2-results']//ul//li[contains(text(),'Vendors')]");
	
	
	By slctMangerOfVendor = By.xpath("//div//select[@id='VendorId']");
	//By optnManagerOfVendor = By.xpath("//div//select[@id='VendorId']//option[2]");
	
	By chkbxChangePassword = By.xpath("//div//input[@id='MustChangePassword']");
	By txtbxAdminComment = By.xpath("//div//textarea[@id='AdminComment']");
	
	By btnSave = By.xpath("//div//button[@name='save']");
	
	//Actions Methods...........
	
	public String getPageTitle()
	{
		//String a = ldriver.getTitle();
		//return a;
		return ldriver.getTitle();
	}
	
	public void ClickOnCustomersMenu()
	{
		//WebElement Customers_menu = ldriver.findElement(lnkCustomers_menu);
		//JavascriptExecutor js = (JavascriptExecutor) ldriver;
		//js.executeScript("arguments[0].click();", Customers_menu);

		ldriver.findElement(lnkCustomers_menu).click();
	}
	
	public void ClickOnCustomersMenuItem()
	{
		ldriver.findElement(lnkCustomers_menuitem).click();
	}
	
	public void ClickOnAddNew()
	{
		ldriver.findElement(btnAddNew).click();
	}
	
	public void SetEmail(String email)
	{
		ldriver.findElement(txtEmail).sendKeys(email);
	}
	
	public void SetPassword(String password)
	{
		ldriver.findElement(txtPassword).sendKeys(password);
	}
	
	public void SetCustomerRole(String role) throws InterruptedException
	{
		Thread.sleep(2000);
		ldriver.findElement(drpCustomerRole).click();
		
		
		Select custrole = new Select(ldriver.findElement(ByCssSelector.id("SelectedCustomerRoleIds")));
		custrole.deselectAll();
		Thread.sleep(2000);
		custrole.selectByVisibleText(role);
		
		//this one used to dropdown to hide back because save button is not clickable 
		Thread.sleep(3000);
		ldriver.findElement(By.xpath("//div[@data-select2-id='35']//div[@class='select2-blue']//span[1]//ul//li[2]")).click();
		
		//Thread.sleep(2000);
		//ldriver.findElement(By.xpath("//li[@title='Registered']/parent::*/li[2]")).click();
		/*
		
		WebElement listitem;
		
		Thread.sleep(3000);
		if(role.equals("Administrators"))
		{
			listitem = ldriver.findElement(LstItmAdministrators);
		}
		else if(role.equals("Forum Moderators"))
		{
			listitem = ldriver.findElement(LstItmForumModerators);
		}
		else if(role.equals("Registered"))
		{
			listitem = ldriver.findElement(LstItmRegistered);
		}
		else if(role.equals("Guests"))
		{
			listitem = ldriver.findElement(LstItmGuests);
		}
		else 
		{
			listitem = ldriver.findElement(LstItmVendors);
		}
		
		//listitem.click();
		
		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].click();", listitem);
		*/
	}
	
	public void setManagerOfVendor(String value)
	{
		ldriver.findElement(slctMangerOfVendor).click(); //to list dropdown
		
		Select drp = new Select (ldriver.findElement(slctMangerOfVendor));
		drp.selectByVisibleText(value);
	}
	
	public void setGender(String gender)
	{
		if(gender.equals("Male"))
		{
			ldriver.findElement(rdbtnMale).click();
		}
		else if(gender.equals("Female"))
		{
			ldriver.findElement(rdbtnFemale).click();
		}
		else 
		{
			ldriver.findElement(rdbtnMale).click();  //Default
		}
		
	}
	
	public void setFirstName(String fname)
	{
		ldriver.findElement(txtFirstname).sendKeys(fname);
	}
	
	public void setLastName(String lname)
	{
		ldriver.findElement(txtLastname).sendKeys(lname);
	}

	public void setCompanyName(String compname)
	{
		ldriver.findElement(txtCompany).sendKeys(compname);
	}
	
	public void IsTaxExempted()
	{
		ldriver.findElement(ckbxIsTaxExempt).click();
	}
	
	public void Newsletter() throws InterruptedException
	{
		Thread.sleep(3000);
		ldriver.findElement(fieldNewsletter).click();
		Thread.sleep(3000);
		ldriver.findElement(drplstNewsletter).click();
	}
	
	public void setAdminComment(String adminComment)
	{
		ldriver.findElement(txtbxAdminComment).sendKeys(adminComment);
	}
	
	public void ClickSave() throws InterruptedException
	{
		ldriver.findElement(btnSave).click();
	}

}
