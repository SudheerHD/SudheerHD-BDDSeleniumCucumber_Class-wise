package PageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByCssSelector;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class sample {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://admin-demo.nopcommerce.com/Admin/Customer/Create");
		
		driver.manage().window().maximize();
		driver.findElement(ByCssSelector.id("Email")).clear();
		driver.findElement(ByCssSelector.id("Email")).sendKeys("admin@yourstore.com");
		driver.findElement(ByCssSelector.id("Password")).clear();
		driver.findElement(ByCssSelector.id("Password")).sendKeys("admin");
		driver.findElement(By.xpath("//div//button[@class='button-1 login-button']")).click();
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[@class='select2-selection__choice__remove']")).click();
		Select custrole = new Select(driver.findElement(ByCssSelector.id("SelectedCustomerRoleIds")));
		custrole.deselectAll();
		Thread.sleep(3000);
		custrole.selectByVisibleText("Guests");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@data-select2-id='19']//div[@class='select2-blue']//span[1]//ul//li[2]")).click();
		
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-select2-id='19']//div[@data-select2-id='16']"))).click();
	//	driver.findElement(By.xpath("//select[@id='SelectedNewsletterSubscriptionStoreIds']/parent::*/span//span[@class='select2-selection select2-selection--multiple']")).click();
	//	driver.findElement(By.xpath("//ul//li[@class='select2-results__option select2-results__option--highlighted']")).click();
		/*
		WebElement ele = driver.findElement(By.xpath("//label[@for='SelectedNewsletterSubscriptionStoreIds']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", ele);
		*/
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//div[@class='input-group' and @data-select2-id='16']")).click();
		WebElement drplstNewsletter = driver.findElement(ByCssSelector.id("SelectedCustomerRoleIds"));
		Select listnewsltr = new Select (drplstNewsletter);
		List<WebElement> li = listnewsltr.getOptions();
		System.out.println(li.size());
		for(int i =0 ; i<li.size();i++)
		{
		String a =li.get(i).getText();
		System.out.println(a);
		}
		
		//listnewsltr.selectByVisibleText("nopCommerce admin demo store");
	
	}

}
