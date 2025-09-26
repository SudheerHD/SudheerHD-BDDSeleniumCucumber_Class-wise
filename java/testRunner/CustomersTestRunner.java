package testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
@RunWith(Cucumber.class)
@CucumberOptions( 
			    // features = "src/test/resources/features/Customers.feature",   //If you want specific then give file name
		         features = "src/test/resources/features",  //If you want run multiple feature file. Just give folder name 
			   //features = {"src/test/resources/features/Customers.feature","src/test/resources/FeatureFile/LoginnopCommerce.feature"},  //If you want specific selective feature files then you can give like this 
				 glue = "StepDefinitions",
			 	 //dryRun=true, //this will check before execution all method implemented properly are not
			 	 dryRun=false,  // Cucumber will run the actual test scenarios.
			 	 monochrome=true,   //monochrome is added for clean output
			 	 publish=true,  //to give report link in console
			 	 plugin={"pretty","summary",
						    "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
						    "timeline:test-output-thread/"}  //,
			 			// "pretty","summary", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
				 //plugin = {"pretty", "summary", "html:target/test-output"} 
			    // tags= "@sanity"  // to run group by test scenarios used @annotation in feature file based on that it will run
			     //tags= {"@sanity" , "@regression"} // multiple scenario running by using group
			     
				 )
public class CustomersTestRunner 
{

}
