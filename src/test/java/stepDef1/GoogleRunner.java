package stepDef1;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/Feature1/googleC.feature"},
glue={"stepDef1"},plugin={"pretty","html:target/htmlReports/googlec.html",
"junit:target/validatereports/googlec.xml",
"json:target/jsonrepots/googlec.json"
})
public class GoogleRunner extends AbstractTestNGCucumberTests{

}
