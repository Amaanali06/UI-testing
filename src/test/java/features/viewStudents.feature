Feature: View All Students Page Validations
  To ensure the student records are displayed correctly after login.

  Scenario: Validate student list is displayed after login
    Given user is on the login page
    When user logs in with valid credentials
    And user navigates to View All Students page
    Then registered students table should be displayed

  Scenario: Verify table headers are correct
    Given user is on the login page
    When user logs in with valid credentials
    And user navigates to View All Students page
    Then table should contain headers "Roll No", "Name", "Mobile Number", "Email Id", "CGPA", "Department Name", "Backlog Count", "Status"


  Scenario: Verify at least one student record is present
    Given user is on the login page
    When user logs in with valid credentials
    And user navigates to View All Students page
    Then at least one student record should be displayed in the table

  Scenario Outline: Validate email format for student records
  Given user is on the login page
  When user logs in with valid credentials
  And user navigates to View All Students page
  Then each "<column>" should be in valid email format

  Examples:
    | column   |
    | Email Id |

Scenario: Validate Department column is not empty
  Given user is on the login page
  When user logs in with valid credentials
  And user navigates to View All Students page
  Then each Department Name value should not be empty

Scenario Outline: Validate CGPA column values
  Given user is on the login page
  When user logs in with valid credentials
  And user navigates to View All Students page
  Then each "<column>" should be between 0.0 and 10.0 inclusive

  Examples:
    | column |
    | CGPA   |

Scenario: Validate Mobile Number format
  Given user is on the login page
  When user logs in with valid credentials
  And user navigates to View All Students page
  Then each Mobile Number should be exactly 10 digits and numeric







