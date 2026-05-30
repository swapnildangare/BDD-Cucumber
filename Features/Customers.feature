Feature: Customers

  # This keyword is used to define the steps that are comman to all tests in the feature file.
  Background: Below are common steps for every scenario
    Given User Launch Chrome browser
    When User opens URL "http://admin-demo.nopcommerce.com/login"
    And User enters Email as "admin@yourstore.com" and Password as "admin"
    And Click on Login
    Then User can view Dashboard

  @sanity
  Scenario: Add a new Customer
    When User click on customers Menu
    And click customers Menu Item
    And click on Add new button
    Then User can view Add new customer page
    When User enter customer info
    And click on save button
    Then User can view confirmation message "The new customr has been added successfully."
    And close browser

  @regression
  Scenario: Search Customer by EMailID
    When User click on customers Menu
    And click customers Menu Item
    And Enter customer EMail
    When Click on Search button
    Then User should found Email in the Search table
    And close browser

  @regression
  Scenario: Search Customer by Name
    When User click on customers Menu
    And click customers Menu Item
    And Enter customer FirstName
    And Enter customer LastName
    When Click on Search button
    Then User should found Name in the Search table
    And close browser
