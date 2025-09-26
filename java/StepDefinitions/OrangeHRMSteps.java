package StepDefinitions;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrangeHRMSteps 
{
	public WebDriver driver;
		@Given("I launch chrome browser")
		public void i_launch_chrome_browser() 
		{
		    // Write code here that turns the phrase above into concrete actions
			driver = new ChromeDriver(); 
		}

		@When("I open OrangeHRM home page")
		public void i_open_orange_hrm_home_page() throws InterruptedException 
		{
		    // Write code here that turns the phrase above into concrete actions
		    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		    driver.manage().window().maximize();
		    Thread.sleep(5000);
		    driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		    driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		    driver.findElement(By.xpath("//button[@type='submit']")).click();
		}

		@Then("I verify that logo present at home page")
		public void i_verify_that_logo_present_at_home_page() throws InterruptedException 
		{
		    // Write code here that turns the phrase above into concrete actions
			Thread.sleep(5000);
			boolean status = driver.findElement(By.xpath("//img[@src='/web/images/orangehrm-logo.png?v=1721393199309']")).isDisplayed();
		    System.out.println(status);
			Assert.assertEquals(true, status);
		}

		@And("Close browser of OrangeHRM")  // you can use And or Then keyword
		public void close_browser_of_OrangeHRM() 
		{
		    // Write code here that turns the phrase above into concrete actions
			driver.quit();
		    
		}
}
