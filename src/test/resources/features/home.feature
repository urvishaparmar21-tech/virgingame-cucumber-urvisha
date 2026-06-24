@author_Urvisha
Feature: HomePage feature
  As a user, I want to test the home page

  Background:
    Given I am on homepage
    And I click on allow cookies

  @sanity
  Scenario: Verify user should be able to click on online slot
    And I click on Online Slots
    Then I should be on Online Slots page "https://www.virgingames.com/uk/slots"

  @regression
  Scenario: Verify user should be able to click on Blog
    And I click on Blog
    Then I should able to see the text "Welcome to the Virgin Games Blog"