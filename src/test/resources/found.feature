Feature: Get Popular Used Cars

  @used-cars
  Scenario: Get popular used cars in Chennai
    Given the user is on ZigWheels homepage
    When the user clicks on More option
    And the user clicks on Used Cars
    And the user selects Chennai
    Then all the popular models should be displayed

  @new-bikes
  Scenario: Display Honda bikes under 4 Lakhs
    Given user launches zigwheels application
    When user clicks on New Bikes
    And user selects Upcoming Bikes
    And user selects Honda brand
    Then user prints bikes under 4 lakh with name price and launch date

  @invalid
  Scenario: Login with invalid email
    Given user launches zigweels application
    When user is navigated to login page
    And user selects google
    And user enters invalid mail
    Then error message should be printed
