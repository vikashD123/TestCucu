package stepDef1;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/Feature1/Tagexample.feature"},
                  glue={"steDef1"},
                  plugin={"pretty","html:target/htmlReports/tasgs.html"},
tags="(@shouldRun)")
public class TagsRunner extends AbstractTestNGCucumberTests{

}
