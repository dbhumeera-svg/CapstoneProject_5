Feature: WordPress Photo Directory Validation

  Scenario: Validate WordPress navigation and photo search functionality

    Given the user launches the browser
    And the user navigates to the WordPress website
    When the user opens the responsive menu if available
    And the user expands the submenu
    Then the page title should contain "WordPress"

    When the user selects Get WordPress option
    Then the page heading should be "Get WordPress"

    When the user navigates to the Photo Directory section
    Then photos should be displayed

    When the user searches photos with keyword "doll"
    And the user clicks the first photo
    Then the alternative text should contain "doll"
