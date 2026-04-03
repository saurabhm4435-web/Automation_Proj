Feature: Account Creation

  Scenario Outline: Successful account creation with valid details
    Given the user is on the account registration page
    When the user enters Email as "<UserEmail>" , FirstName as "<FirstName>", LastName as "<LastName>", Password as "<Password>" and clicks on the join for free button
    Then user verifies the account is created

    Examples: 
      | UserEmail                | FirstName | LastName | Password  |
      | Nandani9088845@gmail.com | Nandani   | Singh    | gdfgd@123 |

  Scenario Outline: Account creation fails due to missing special character in password
    Given the user is on the account registration page
    When the user enters Email as "<UserEmail>" , FirstName as "<FirstName>", LastName as "<LastName>", Password as "<Password>" and clicks on the join for free button
    Then user verifies an error message should be displayed on password field

    Examples: 
      | UserEmail                 | FirstName | LastName | Password |
      | Nandani67165343@gmail.com | Nandani   | Singh    | gdfgd123 |
