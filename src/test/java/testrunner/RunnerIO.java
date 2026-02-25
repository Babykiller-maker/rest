package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"./src/test/java/featurefile/LoginTest.feature"},glue = "stepdefination",dryRun = false)
public class RunnerIO extends AbstractTestNGCucumberTests{

}
