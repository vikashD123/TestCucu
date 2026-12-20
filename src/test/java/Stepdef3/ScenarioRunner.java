package Stepdef3;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/Feature3/Sceanrio.feature"},
glue={"Stepdef3"},plugin={"pretty","html:Report/html/scenario.html",
		"json:Report/json/scenario.json",
		"junit:Report/xml/scenario.xml"})
public class ScenarioRunner extends AbstractTestNGCucumberTests{

}
