Feature: Registration Functionality

  Background: page opening
    Given user should be in the registration page

  Scenario: TC-1 User should be able to enter information and sign up to the application
    When user enters the username
    When user enters first name
    When user enters last name
    When user enters email
    When user enters the password
    When user confirms password
    When user select types
    When user select Country
    When user click on register button
    Then verify that user receives a confirmation message


    Scenario: TC-2 userName is not be acceptable more than 12 characters
      When user enters invalid username with more than twelve characters
      Then Error message should be appeared in the UI
