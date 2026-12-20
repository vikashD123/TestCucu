package RevCucu;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/revfeature/Tag.feature"},
glue={"RevCucu"},plugin={"pretty","html:Reports/htmlreports/tag.html",
		"junit:Reports/xmlReports/tags.xml",
		"json:Reports/jsonReports/tags.json"},

tags=("not @Sanity")
)
public class TagRunner extends AbstractTestNGCucumberTests{

}
