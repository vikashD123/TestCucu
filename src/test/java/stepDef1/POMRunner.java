package stepDef1;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features={"src/test/resources/Feature1/POM.feature"},
glue={"stepDef1"},plugin={"pretty","html:target/htmlReports/POM.html",
		"json:target/jsonrepots/POM.json",
		"junit:target/validatereports/POM.XML"})
public class POMRunner extends AbstractTestNGCucumberTests{

}
