Feature: Search Functionality

  Scenario Outline: Search for a product1
    Given User is on landing page
    When User search with shortName "<shortName>"
  Examples:
  |shortName|
  |Tomato   |
  |Strawberry|
  |Pista     |

 # Scenario: Search for a product2
  #  Given User is on landing page
  #  When User search with shortName "Strawberry"
