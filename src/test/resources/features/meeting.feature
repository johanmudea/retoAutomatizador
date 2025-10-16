
Feature: Create a meeting,
  As an user's aplication, I wish to create a new bussines unit to create meeting.

  Background:
    Given i enter to demo serenity page

  @test
  Scenario: i need to login and create a bussines unit to schedule a meeting
    When i create a bussines unit
    And create a new meeting to the new bussines unit
    Then i see created meeting