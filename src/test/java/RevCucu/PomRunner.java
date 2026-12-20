package RevCucu;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/revfeature/POM.feature"},
glue={"RevCucu"},plugin={"pretty","html:Reports/htmlreports/pom.html",
		"junit:Reports/xmlReports/pom.xml",
		"json:Reports/jsonReports/pom.json"})
public class PomRunner extends AbstractTestNGCucumberTests{

}
