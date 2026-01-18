Feature: Registration Functionality
Background:  page opening
Given user should be in the registration page

  @smoke
  Scenario:TC 1 -user should be able to enter information inside the fields
    When user enters the username
    When user enters first name
    When user enters last name
    When user enters email
    When user enters the password
    When user confirms password
    When user select types
    When user select country
    When user click register button
    Then verify that user receives a confirmation message


    Scenario: Tc 2- userName should not be acceptable more than
      12 characters.

      When user enters invalid username with more than 12 characters
      Then error massage should be appeared in the UI