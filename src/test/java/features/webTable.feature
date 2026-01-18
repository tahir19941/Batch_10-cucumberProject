Feature: WebTable functionality

  Background: Page Connection
    Given User is in the webtable page


  Scenario: Work with the web table
    When User get the number of rows and column of the webtable
    Then user get the individual cell value