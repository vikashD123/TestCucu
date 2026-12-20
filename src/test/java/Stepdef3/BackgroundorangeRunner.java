package Stepdef3;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"src/test/resources/Feature3/Background.feature"},
glue={"Stepdef3"},plugin={"pretty","html:Report/html/background.html"})
public class BackgroundorangeRunner extends AbstractTestNGCucumberTests{

}
