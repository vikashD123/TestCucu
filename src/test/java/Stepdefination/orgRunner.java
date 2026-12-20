package Stepdefination;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features="src/test/resources/features",
glue={"Stepdefination"},plugin={"pretty","html:target/htmlReports/report.html"}
		)
public class orgRunner extends AbstractTestNGCucumberTests{

}
