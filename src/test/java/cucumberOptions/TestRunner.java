package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "C://Users//Pratibha Dwivedi//IdeaProjects//seleniumPractice//src//test//Feature//kartPage.feature",
        glue = "stepDefinition",
        plugin = {"pretty", "html:target/cucumber.html"})
public class TestRunner extends AbstractTestNGCucumberTests {
}
