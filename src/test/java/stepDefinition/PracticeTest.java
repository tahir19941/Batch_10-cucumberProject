package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.PracticePage1;

public class PracticeTest {
PracticePage1 pp = new PracticePage1(BaseClass.grtDriver());

    @Given("verify that radio option one is autoSelected")
    public void verifyThatRadioOptionOneIsAutoSelected() {

        pp.verifyRadio1AutoSelected();
}

    @Then("verify the radio option two once selected")
    public void verifyTheRadioOptionTwoOnceSelected() {

        pp.selectAndVerifyRadio2();
}
    @Then("verify deselect radio option one")
    public void verifyDeselectRadioOptionOne() {

        pp.verifyDeselectRadio1();
}
    @When("verify radio option three once selected")
    public void verifyRadioOptionThreeOnceSelected() {

        pp.selectandVerifyRadio3();
 }
    @Then("verify deselect radio Option two")
    public void verifyDeselectRadioOptionTwo() {

        pp.verifyDeselectRadio2();
 }
    @When("user selects dropdown option one")
    public void userSelectsDropdownOptionOne() {
pp.selectDDOption1();
    }
    @Then("verify that option one is selected")
    public void verifyThatOptionOneIsSelected() {
pp.verifySelectOption1();
    }
    @When("user selects dropdown option two")
    public void userSelectsDropdownOptionTwo() {
pp.selectDDOption2();
    }

    @Then("verify that option two is selected")
    public void verifyThatOptionTwoIsSelected() {
pp.verifySelectOption2();
    }
    @When("user selects dropdown option three")
    public void userSelectsDropdownOptionThree() {
pp.selectDDOption3();
    }
    @Then("verify that option three is selected")
    public void verifyThatOptionThreeIsSelected() {
pp.verifySelectOption3();
    }
    @When("user checks checkbox1")
    public void user_checks_checkbox1() {
pp.checkCheckbox1();

    }

    @Then("checkbox1 should be selected")
    public void checkbox1_should_be_selected() {
pp.verifyCheckbox1Selected();
    }
@When("user checks checkbox2")
    public void user_checks_checkbox2() {
pp.checkCheckbox2();

    }

    @Then("checkbox2 should be selelcted")
    public void checkbox2_should_be_selelcted() {

        pp.verifyCheckbox2Selected();
    }
@When("user unchecks checkbox1")
    public void user_unchecks_checkbox1() {
pp.deselectCheckbox1();

    }
    @Then("checkbox1 should be deselcted")
    public void checkbox1_should_be_deselcted() {

        pp.verifyDeselectCheckbox1();
    }
@When("user unchecks checkbox2")
    public void user_unchecks_checkbox2() {
pp.uncheckCheckbox2();

    }


    @Then("checkbox2 should be deselected")
    public void checkbox2_should_be_deselected() {
        pp.verifyDeselectCheckbox2();
    }
@When("user mouse hovers")
    public void user_mouse_hovers() {

        pp.mouseHover();
    }

    @When("user enters name for alert")
    public void userEntersNameForAlert() {
pp.enterName();
    }

    @Then("user clicks try it button for alert and verify the text")
    public void userClicksTryItButtonForAlertAndVerifyTheText() {
pp.clickTryITButtonVerifyTextAccept();
    }


    @Then("user clicks confirm button for alert and verify the text")
    public void userClicksConfirmButtonForAlertAndVerifyTheText() {
pp.clickConfirmButtonAndVerifyText();
    }

    @Then("user select Cancel to dismiss the alert")
    public void userSelectCancelToDismissTheAlert() {
pp.selectCancelAlert();
    }


    @Then("user clicks on click here button for wait and verify")
    public void userClicksOnClickHereButtonForWaitAndVerify() {
    pp.clickOnClickHere();
    }

    @Then("user clicks on click it button to display element and verify")
    public void userClicksOnClickItButtonToDisplayElementAndVerify() {
        pp.elementDisplayClickIt();
    }

    @When("user clicks Open Window button")
    public void userClicksOpenWindowButton() {
pp.clickOpenWindow();

    }

    @Then("verify a text in the new window")
    public void verifyATextInTheNewWindow() {

pp.verifyTextInNewWindow();
    }

    @Then("verify that user returns to first window")
    public void verifyThatUserReturnsToFirstWindow() {
pp.switchFirstWindow();
    }

    @When("user click on Accounts")
    public void userClickOnAccounts() throws InterruptedException {
pp.clickOnAccount();
    }

    @When("user login using valid credential")
    public void userLoginUsingValidCredential() {

    }

    @Then("a text of login successful and account number should be displayed")
    public void aTextOfLoginSuccessfulAndAccountNumberShouldBeDisplayed() {

    }

}