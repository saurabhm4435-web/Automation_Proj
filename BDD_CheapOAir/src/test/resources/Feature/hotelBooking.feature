Feature: Hotel Booking

  Scenario Outline: Booking of the Hotel successfully
    Given user is on the Cheapoair hotel booking page
    And user login with "<Email>","<Password>" before booking hotel
    When user enters "<Destination>", clicks on Check-in Date, Check-out Date, Rooms, and Adults, then clicks the search hotel button
    And user selects a Hotel
    And user clicks on the Reserve a Room button
    And enters payment details, billing, and contact information as "<cardNumH>", "<cardHolderNameH>", "<ExpiaryDateH>", "<CvvH>", "<addressH>", "<cityH>", "<zipH>", "<phoneH>", "<stateH>" and click on book button
    And user verifies they receive a booking confirmation with hotel details
    Then user clicks on logout from booking hotel

    Examples: 
      | Email                    | Password  | Destination | cardNumH         | cardHolderNameH | ExpiaryDateH | CvvH | addressH        | cityH | zipH | phoneH     | stateH |
      | Nandani9088845@gmail.com | gdfgd@123 | Delhi       | 5555555555555555 | Nandani Singh   |         0226 |  321 | Katrang Khopoli | Patna | 8002 | 1234567890 | Bihar  |

  Scenario Outline: Booking of the Hotel fails due to incorrect payment information
    Given user is on the Cheapoair hotel booking page
    And user login with "<Email>","<Password>" before booking hotel
    When user enters "<Destination>", clicks on Check-in Date, Check-out Date, Rooms, and Adults, then clicks the search hotel button
    And user selects a Hotel
    And user clicks on the Reserve a Room button
    And enters payment details, billing, and contact information as "<cardNumH>", "<cardHolderNameH>", "<ExpiaryDateH>", "<CvvH>", "<addressH>", "<cityH>", "<zipH>", "<phoneH>", "<stateH>" and click on book button
    Then user verifies an error message indicating payment failure

    Examples: 
      | Email                    | Password  | Destination | cardNumH         | cardHolderNameH | ExpiaryDateH | CvvH | addressH        | cityH | zipH | phoneH     | stateH |
      | Nandani9088845@gmail.com | gdfgd@123 | Delhi       | 1234567890123456 | Nandani Singh   |         0226 |  321 | Katrang Khopoli | Patna | 8002 | 1234567890 | Bihar  |
