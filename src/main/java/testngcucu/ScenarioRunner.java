package testngcucu;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/fea/scenario.feature"},
glue= {"testngcucu"},plugin={"pretty","html:Repo/html/scenario.html",
		"junit:Repo/xml/scenario.xml",
		"json:Repo/json/scenario.json"})
public class ScenarioRunner extends AbstractTestNGCucumberTests{

	
}
