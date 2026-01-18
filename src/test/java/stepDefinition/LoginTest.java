package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pageObject.LoginPage;

import java.time.Duration;
import java.util.List;

public class LoginTest {
LoginPage Lt=new LoginPage(BaseClass.grtDriver());


@When("user enters username")

public void user_enters_username(){
Lt.enterUserName();
}

@And("user enters password")
public void user_enters_password(){
Lt.enterPassword();

}
@And("user click on login button")
public void user_click_on_login_button(){

    Lt.clickLoginButton();

}
@Then("user should be redirected to the profile page")
    public void user_should_be_redirected_to_the_profile_page(){
Lt.verifyLoginPage();

}


    @When("user enters valid or invalid {string} and {string}")
    public void userEntersValidOrInvalidAnd(String featureUsername,String featurePassword) throws InterruptedException {
Lt.enterValidOrInvalidUsername(featureUsername);
Lt.validOrInvalidPassword(featurePassword);
//Thread.sleep(4000);
}



@Then("verify that user receive an error {string}")
    public void verifyThatUserReceiveAnError(String expectedMessage) {

//String errorText = Lt.errorMassage();
//Assert.assertEquals(errorText,expectedMessage);

//    Assert.assertEquals(Lt.errorMassage(),expectedMessage);
//    System.out.println("Error massage assertion done");

    //soft assert
    SoftAssert soft=new SoftAssert();
    soft.assertEquals(Lt.errorMassage(),expectedMessage);
    System.out.println("Error massage assertion done");
}


}
