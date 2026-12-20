package Stepdefination;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/resources/features/google.feature",
glue={"Stepdefination"},plugin={"pretty","html:html/target/html.report"})
public class GoogleRunner extends AbstractTestNGCucumberTests {
	
	
}
