package stepDef1;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features="src/test/resources/Feature1/demoC.feature",
glue={"stepDef1"},plugin={"pretty","html:target/htmlReports/facebook.html",
		"junit:target/validatereports/facebook.xml",
		"json:target/jsonrepots/facebook.json"})
public class FacebookRunner extends AbstractTestNGCucumberTests{

}
