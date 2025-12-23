package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/Cucumber",glue="StepDefination",monochrome=true, tags="@ShopAccessory", plugin="html:target/cucumber.html")
public class Testrunner extends AbstractTestNGCucumberTests{

}
