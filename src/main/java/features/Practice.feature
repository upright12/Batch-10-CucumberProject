Feature: Practice page functionality

  Background: page opening
    Given user is in the practice page

  Scenario: user should be able to check and uncheck checkbox
    When user checks checkbox1
    When user checks checkbox2
    When user unchecks checkbox1
    When user unchecks checkbox2


    Scenario: user should handle multiple windows properly
      When user click on open Window button
      Then verify a text in the new windows
      Then verify that user returns to first window


  @smoke
      Scenario: user should be able to work inside frame
        When user click on Accounts
        When user login using valid credential
        Then a text of login successful and account number should be displayed


