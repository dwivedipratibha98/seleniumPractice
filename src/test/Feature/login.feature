Feature: Login functionality

  Background:
    Given I launch the URL

  Scenario: Successful login
    When I enter the userName and password
    And I click on sign in button
    Then I should be logged in successfully

  Scenario: Validate the header
    Then Validate the header is displayed