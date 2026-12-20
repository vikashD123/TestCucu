package RevCucu;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features={"src/test/resources/revfeature/Hooks.feature"}
,glue={"RevCucu"},plugin={"pretty","html:Reports/htmlreports/hooks.html",
		"json:Reports/jsonReports/hooks.json",
		"junit:Reports/xmlReports/hooks.xml"},
tags=(" @smoke"))
public class HooksRunner extends AbstractTestNGCucumberTests{

	
}
