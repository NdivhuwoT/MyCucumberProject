Feature: Create Group

  Scenario Outline: as admin user i want to create a group
    Given I am on the login page
    And I enter email <email>
    And I enter password <password>
    When I click login button
    Then i should be logged in successfully
    And I click on menu
    And I click on the admin panel
    And I click on the groups tab
    And I click on the create group button
    And I enter group name <groupName>
    And I enter group description <groupDescription>
    And I enter year <year>
    And I enter max capacity <maxCapacity>
    And I enter start date <startDate>
    And I enter end date <endDate>
    When I finally click on the create group button
    Then i should see the group created successfully
    Examples:
      | email                       | password | groupName      | groupDescription   | year | maxCapacity | startDate  | endDate    |
      | ndivhuwo.tshiedza@gmail.com | P@ssword | NSquared Group | The NSquared group | 2025 | 10          | 2025-01-01 | 2026-12-31 |