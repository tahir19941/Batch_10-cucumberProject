package tastRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "C:\\Users\\tahir\\IdeaProjects\\cucumber_project\\src\\test\\java\\features\\login.feature",
      glue="stepDefinition",
        plugin = {"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        tags="@smoke"
)
//
//      features = "C:\\Users\\tahir\\IdeaProjects\\cucumber_project\\src\\test\\java\\features\\Registration.feature",
//        glue="stepDefinition",
//        //plugin = {"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
//        tags="@smoke"
//)
public class Runner extends AbstractTestNGCucumberTests {






}
