package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.RegistrationPage;
import utility.CommonUtility;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import static config.BaseClass.grtDriver;


public class RegistrationTest {

RegistrationPage rp = new RegistrationPage(BaseClass.grtDriver());

    @When("user enters the username")
    public void user_enters_the_username(){

     rp.enterUserName();

    }
    @When("user enters first name")
    public void user_enters_first_name() throws IOException {

        rp.enterFirstName();
        CommonUtility.screenShot();

    }

    @When("user enters last name")
    public void user_enters_last_name() {
   rp.enterLastName();

    }
    @When("user enters email")
    public void user_enters_email() {

        rp.enterEmail();
    }

    @When("user enters the password")
    public void user_enters_the_password(){

        rp.enterPassword();
    }

    @When("user confirms password")
    public void user_confirms_password() {
rp.enterConfirmPassword();

    }

    @When("user select types")
    public void user_select_types() {
        rp.selectType();
    }
    @When("user select country")
    public void user_select_country() throws InterruptedException {
rp.selectCountry();
    }
    @When("user click register button")

    public void user_click_register_button() throws InterruptedException {

rp.clickRegisterButton();

}

    @Then("verify that user receives a confirmation message")
    public void verify_that_user_receives_a_confirmation_message() {

        rp.alert();

    }
}
