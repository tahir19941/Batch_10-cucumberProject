package stepDefinition;

import config.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utility.CommonUtility;

import java.io.IOException;

import static utility.CommonUtility.screenShot;

public class Hooks {

    @Before
    public void launchBrowser() throws InterruptedException, IOException {
        BaseClass.setDriver();
    }

    @After (order = 0)
    public static void  captureScreenshotOnFailure(Scenario scenario) throws IOException {

        if (scenario.isFailed())
            screenShot();

    }

    @After (order = 1)
public void tearDown(){
     //  BaseClass.grtDriver().quit();
}

}
