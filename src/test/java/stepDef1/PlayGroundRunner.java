package stepDef1;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/Feature1/playground.feature"},
glue={"stepDef1"},plugin={"pretty","html:target/htmlReports/playground.html",
		"json:target/jsonrepots/playground.html",
		"junit:target/validatereports/playground.xml"})
public class PlayGroundRunner extends AbstractTestNGCucumberTests {

}
