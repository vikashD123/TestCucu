package stepdef2;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/resources/Feature2/Hook.feature",
glue={"stepdef2"},plugin={"pretty","html:target/htmlReports/hook.html"})
public class OrangehookRunner extends AbstractTestNGCucumberTests {

	
}
