package stepDef1;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features={"src/test/resources/Feature1/Orange.feature"},
glue={"stepDef1"},plugin={"pretty","html:target/htmlReports/orange.html",
		"junit:target/validatereports/orange.xml",
		"json:target/jsonrepots/orange.json"}
		)
public class OrangeHrmRunner extends AbstractTestNGCucumberTests{

	
}
