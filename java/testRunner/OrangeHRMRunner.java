package testRunner;


import org.junit.runner.RunWith;

//import cucumber.api.junit.Cucumber;
import io.cucumber.junit.Cucumber;
//import io.cucumber.testng.CucumberOptions;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(features = "src/test/resources/FeatureFile/OrangeHRM.feature",
				 glue = "StepDefinitions")
public class OrangeHRMRunner 
{
}
