package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.PageFactory;

public class NopCommerceLoginPage 
{
	public WebDriver ldriver;
	
	public NopCommerceLoginPage(WebDriver rdriver)
	{
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	@FindBy(id="Email")
	@CacheLookup
	WebElement txtEmail;
	
	@FindBy (id="Password")
	@CacheLookup
	WebElement txtPassword;
	
	@FindBy(xpath="//div//button[@class='button-1 login-button']")
	@CacheLookup
	WebElement btnLogin;
	
	@FindBy(xpath = "//ul//li//a[@href='/logout']/parent::li")
	@CacheLookup
	WebElement btnLogout;
	
	public void setUserName(String uname)
	{
		txtEmail.clear();
		txtEmail.sendKeys(uname);
	}
	
	public void setUserPassword(String pswd)
	{
		txtPassword.clear();
		txtPassword.sendKeys(pswd);
	}
	
	public void clickLogin()
	{
		btnLogin.click();
	}
	
	public void clickLogout()
	{
		btnLogout.click();
	}
	
}
