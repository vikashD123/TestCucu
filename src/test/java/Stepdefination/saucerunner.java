package Stepdefination;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features="src/test/resources/features/login.feature",
glue={"Stepdefination"},
plugin={"pretty","html:target/validatereports/sauce.html",
		          "json:target/jsonrepots/sauce.json"})


public class saucerunner extends AbstractTestNGCucumberTests {

}
