package Stepdef3;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/Feature3/hooks.feature"},
glue= {"Stepdef3"},plugin={"pretty","html:Report/html/hook.html",
"junit:Report/xml/hook.xml","json:Report/json/hook.json"})
public class HookRunner extends AbstractTestNGCucumberTests {

}
