package Stepdef3;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/Feature3/ScenarioOutline.feature"},
glue={"Stepdef3"},plugin={"pretty","html:Report/html/Scenario_outline.html",
		"json:Report/json/Scenario_outline.json",
		"junit:Report/xml/Scenario_outline.xml"})
public class ScenarioOutline_Runner extends AbstractTestNGCucumberTests {

}
