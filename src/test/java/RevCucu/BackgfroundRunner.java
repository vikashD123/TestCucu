package RevCucu;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/revfeature/Background.feature"},
glue={"Stepdef3"},plugin={"pretty","html:Reports/htmlreports/background.html",
		"json:Reports/jsonReports/background.json",
		"junit:Reports/xmlReports/back.xml"})
public class BackgfroundRunner extends AbstractTestNGCucumberTests {

}
