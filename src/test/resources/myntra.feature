Feature: Myntra T-Shirt Selection

  Scenario: Search and select Men's T-shirt on Myntra
    Given user launches browser
    And user opens Myntra website
    When user clicks on Men section
    And user searches for "T_shirts"
    Then one T-Shirt Should  be displayed