

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;


@RunWith(Cucumber.class)
@CucumberOptions(features={".//Features/Customers.feature",".//Features/Login.feature"},
                 glue="stepDefinitions",
                 plugin= {"pretty","html:test-output"},
                 tags= {"@sanity","@regression","@smoke"},
                 dryRun=false,                                                               
                 monochrome=true
                 )
public class TestRun {
	
	

}

//dryRun = dryRun is nothing but checking the complete implementation of all mentioned steps present in the feature file.
//monochrome = This option can either set as true or false(default value is false).If it is set as true, it means that the console output for the cucumber test are much more readable.
//@RunWith = the run with annotation command to run the specified class instead of the created JUnit class.