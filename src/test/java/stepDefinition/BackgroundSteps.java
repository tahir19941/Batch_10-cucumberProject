package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import pageObject.MainManu;

public class BackgroundSteps {
MainManu obj= new MainManu(BaseClass.grtDriver());

@Given("user should be in the registration page")
public void user_should_be_in_the_registration_page() throws InterruptedException {
    ((JavascriptExecutor) BaseClass.grtDriver()).executeScript("document.body.style.zoom='50%'");
    obj.registrationNavigate();
}

@Given("user is in the login page")
public void user_is_in_the_login_page()  {
    obj.clickOnLoginIcon();
}

@Given("user is in the practice page")
    public void user_is_in_the_practice_page() {
        // Write code here that turns the phrase above into concrete actions
    //((JavascriptExecutor) BaseClass.grtDriver()).executeScript("document.body.style.zoom='50%'");

     obj.clickOnPractice();
    }


}
