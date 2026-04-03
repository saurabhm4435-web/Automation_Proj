Feature: Flight Booking

  Scenario Outline: Booking of the flight successfully
    Given user is on the Cheapoair flight booking page
    And user login with "<Email>","<Password>" before booking flight
    When the user selects the one way mode trip option before booking flight
    And enters the "<DepartureCity>" ,"<Destination>",Select DepartureDate, NoOfAdult and click search flight button
    Then user verifies list of available flights are displayed and selects the flight
    Then user enters valid traveler details middleName as "<MiddleName>",Dateofbirth as "<DateOfBirth>",yearofbirth as "<YearOfBirth>",Passportnumber as "<PassportNumber>",IssuingDate as "<IssuingDate>",IssuingYear as "<IssuingYear>",ExpiryDate as "<ExpiryDate>",ExpiryYear as "<expiryYear>", Country as "<country>"  and click on checout button
    And user enters payment information Cardnumber as "<CardNumber>",Cardname as "<CardName>",CardExpiryDate as "<CardExpiryDate>",CVV as "<cvv>",CountryP as "<CountryP>",Address as "<address>",Zip as "<Zip>",City as "<City>",State as "<State>",Phone as "<Phone>",Email as "<Email>" and user confirms booking
    Then user clicks on logout from booking flight

    Examples: 
      | Email                    | Password  | DepartureCity | Destination | MiddleName | DateOfBirth | YearOfBirth | PassportNumber | IssuingDate | IssuingYear | ExpiryDate | expiryYear | country | CardNumber       | CardName      | CardExpiryDate | cvv | CountryP | address         | Zip    | City    | State       | Phone      | Email                    |
      | Nandani9088845@gmail.com | gdfgd@123 | delhi         | mumbai      | Kumari     |          11 |        2002 |     1234567890 |          11 |        2024 |         12 |       2025 | India   | 5555555555554444 | Nandabi Singh |           1128 | 234 | India    | Katrang Khopoli | 410203 | Khopoli | Maharashtra | 9876543210 | Nandani9088845@gmail.com |

  Scenario Outline: Booking of the flight fails due to incorrect payment details
    Given user is on the Cheapoair flight booking page
    And user login with "<Email>","<Password>" before booking flight
    When the user selects the one way mode trip option before booking flight
    And enters the "<DepartureCity>" ,"<Destination>",Select DepartureDate, NoOfAdult and click search flight button
    Then user verifies list of available flights are displayed and selects the flight
    Then user enters valid traveler details middleName as "<MiddleName>",Dateofbirth as "<DateOfBirth>",yearofbirth as "<YearOfBirth>",Passportnumber as "<PassportNumber>",IssuingDate as "<IssuingDate>",IssuingYear as "<IssuingYear>",ExpiryDate as "<ExpiryDate>",ExpiryYear as "<expiryYear>", Country as "<country>"  and click on checout button
    And user enters payment information Cardnumber as "<CardNumber>",Cardname as "<CardName>",CardExpiryDate as "<CardExpiryDate>",CVV as "<cvv>",CountryP as "<CountryP>",Address as "<address>",Zip as "<Zip>",City as "<City>",State as "<State>",Phone as "<Phone>",Email as "<Email>" and user confirms booking
    Then user verify error message indicating payment failure should be failure
    Then user clicks on logout from booking flight

    Examples: 
      | Email                    | Password  | DepartureCity | Destination | MiddleName | DateOfBirth | YearOfBirth | PassportNumber | IssuingDate | IssuingYear | ExpiryDate | expiryYear | country | CardNumber      | CardName      | CardExpiryDate | cvv | CountryP | address         | Zip    | City    | State       | Phone      | Email                    |
      | Nandani9088845@gmail.com | gdfgd@123 | delhi         | mumbai      | Kumari     |          11 |        2002 |     1234567890 |          11 |        2024 |         12 |       2025 | India   | 555555555555555 | Nandani Singh |             11 | 234 | India    | Katrang Khopoli | 410203 | Khopoli | Maharashtra | 9876543210 | Nandani9088845@gmail.com |
