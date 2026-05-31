Feature: Login Module

  @Smoke
  Scenario: Valid Login
    Given User opens naukri website
    When User clicks Login link
    Then User enters the username "gayathrivadladi22@gmail.com"
    And  User enters the password "Gayathri@2022"
    And User clicks Login button
    Then User Should login successfully