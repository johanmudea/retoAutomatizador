
Feature: Create a business unit,
  As an user's aplication, I wish to create a new bussines unit to add it.

  Background:
    Given i enter to demo serenity page

  @test2
  Scenario: i need to login and create a bussines unit
    When i navigate to business unit
    And create a new apply changes business unit
    Then i see created business unit confirmation

