package RevCucu;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/revfeature/ScenarioOutLine.feature"},
glue={"RevCucu"},plugin={"pretty","html:Reports/htmlreports/outline.html",
		"json:Reports/jsonReports/outline.json",
		"junit:Reports/xmlReports/outline.xml"})
public class ScenarioOutlineRunner extends AbstractTestNGCucumberTests{

	
}
