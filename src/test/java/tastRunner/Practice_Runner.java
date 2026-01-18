package tastRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "C:\\Users\\tahir\\IdeaProjects\\cucumber_project\\src\\test\\java\\features\\Practice.feature",
        glue="stepDefinition",
        tags = "@smoke"
)
public class Practice_Runner extends AbstractTestNGCucumberTests {



}
