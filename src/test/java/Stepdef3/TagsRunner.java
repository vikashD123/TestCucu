package Stepdef3;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/Feature3/Tags.feature"},
glue={"Stepdef3"},plugin={"pretty","html:Report/html/tag.html"},
tags="(@Smoke or @Sanity) and not @Regression")
public class TagsRunner extends AbstractTestNGCucumberTests{

}
