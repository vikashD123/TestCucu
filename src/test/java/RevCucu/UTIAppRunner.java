package RevCucu;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features={"src/test/resources/revfeature/Scenario.feature"},
glue={"RevCucu"},plugin={"pretty","html:Reports/htmlreports/utiapp.html",
		"junit:Reports/jsonReports/utiapp.xml",
		"json:Reports/xmlReports/utiapp.xml"})
//tags=("and not smoke"))

public class UTIAppRunner extends AbstractTestNGCucumberTests{

}
