package testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
@RunWith(Cucumber.class)
@CucumberOptions( 
				 features = "src/test/resources/FeatureFile/LoginnopCommerce.feature",
				 glue = "StepDefinitions",
			 	 //dryRun=true, //this will check before execution all method implemented properly are not
			 	 dryRun=false,  // Cucumber will run the actual test scenarios.
			 	 monochrome=true,   //monochrome is added for clean output
			 	 //publish=true,
			 	 plugin={"pretty","summary", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
				 //plugin = {"pretty", "summary", "html:target/test-output"} 
			 	 )

public class NopCommerceTestRunner 
{

}
