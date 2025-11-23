Feature: Yandex Search functionality - Variant 1

  Scenario: Open Yandex homepage
    Given I open the browser
    When I navigate to "https://yandex.com"
    Then The Yandex homepage should be displayed

  Scenario: Search with empty input
    Given I am on Yandex homepage
    When I click on search button without entering text
    Then Homepage should remain displayed

  Scenario: Search irrelevant keyword
    Given I am on Yandex homepage
    When I search for "+++++++"
    Then A suggestion or message should be displayed
