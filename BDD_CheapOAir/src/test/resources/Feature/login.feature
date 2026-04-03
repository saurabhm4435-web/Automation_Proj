Feature: Login

  Scenario Outline: Successfully Login with valid Credentials
    Given user is on the Cheapoair login page
    When user enters valid email as "<Email>" and password as "<Password>" and click on the sign in button #data table
    Then user validates home page

    Examples: 
      | Email                    | Password  |
      | Nandani9088845@gmail.com | gdfgd@123 |

  Scenario Outline: Failure of Login with invalid credentials
    Given user is on the Cheapoair login page
    When user enters valid email as "<Email>" and password as "<Password>" and click on the sign in button #data table
    Then user verifies an error message indicating invalid credentials

    Examples: 
      | Email                    | Password    |
      | Nandani9088845@gmail.com | gdfgd@12345 |
