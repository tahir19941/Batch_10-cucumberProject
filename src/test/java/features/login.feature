Feature: Login functionality
Background:opening log in page
  Given user is in the login page
@smoke
  Scenario: Valid user should login to the upright forum application.
    When user enters username
    And user enters password
    And user click on login button
    Then  user should be redirected to the profile page


  Scenario Outline: valid user should login to the Upright Forum Application

    When user enters valid or invalid <username> and <password>
    And user click on login button
    Then verify that user receive an error <expectedMessage>

    Examples:
      | username    |  | password   | expectedMessage                             |  |
      | "TestUser"  |  | "Test@234" | "Password is incorrect. Please try again. " |  |
      | "TestUser3" |  | "Test@123" | "Password is incorrect. Please try again."  |  |
      | "TestUser1" |  | "Test@234" | "Password is incorrect. Please try again."  |  |



