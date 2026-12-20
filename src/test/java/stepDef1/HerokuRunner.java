package stepDef1;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/Feature1/ParametrizedTest.feature"},
glue={"stepDef1"},plugin={"pretty","html:target/htmlReports/heroku.html",
		"json:target/jsonrepts/hroku.json",
		"junit:target/validatereprts/heroku.xml"})
public class HerokuRunner extends AbstractTestNGCucumberTests{

}
