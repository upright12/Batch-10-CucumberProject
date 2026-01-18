package testRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "C:\\Users\\islam\\IdeaProjects\\Batch-10-cucumber-project\\src\\test\\java\\features\\Practice.feature",
        glue="stepDefinition",
        plugin = {"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        tags= "@smoke"
)

public class Runner extends AbstractTestNGCucumberTests {


}
