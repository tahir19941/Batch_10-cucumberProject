Feature: Practice page functionality

  Background: page opening
    Given user is in the practice page

  Scenario: user should be able to test all radio option
    Given verify that radio option one is autoSelected
    Then verify the radio option two once selected
    Then verify deselect radio option one
    When verify radio option three once selected
    Then verify deselect radio Option two

  Scenario: user should be able to test all dropdown option
    When user selects dropdown option one
    Then verify that option one is selected
    When user selects dropdown option two
    Then verify that option two is selected
    When user selects dropdown option three
    Then verify that option three is selected


  Scenario: user should be able to check and uncheck checkbox
    When user checks checkbox1
    Then checkbox1 should be selected
    When user checks checkbox2
    Then checkbox2 should be selelcted
    When user unchecks checkbox1
    Then checkbox1 should be deselcted
    When user unchecks checkbox2
    Then checkbox2 should be deselected

  Scenario: user should be able to mouse hover
    When user mouse hovers


  Scenario: user should be able to use alert function properly
    When user enters name for alert
    Then user clicks try it button for alert and verify the text
    When user enters name for alert
    Then user clicks confirm button for alert and verify the text
    Then user select Cancel to dismiss the alert


  Scenario: user should be able to click for wait
    Then user clicks on click here button for wait and verify

  Scenario: user should be able to check and wait
    Then user checks checkbox and wait for click button to appear


  Scenario: user should handle multiple window properly
    When user clicks Open Window button
    Then verify a text in the new window
    Then verify that user returns to first window


  Scenario: user should be able to click on display element
    Then user clicks on click it button to display element and verify

  @smoke
  Scenario: user should be able to work inside frame
    When user click on Accounts
    When user login using valid credential
    Then a text of login successful and account number should be displayed