package stepdef2;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/Feature2/Background.feature"},
glue={"stepdef2"},plugin={"pretty","html:target/htmlReports/background.html",
		"junit:target/validatereports/background.xml",
		"json:target/jsonrepts/back.json"})
public class BackgroundRunner extends AbstractTestNGCucumberTests{

	
}
