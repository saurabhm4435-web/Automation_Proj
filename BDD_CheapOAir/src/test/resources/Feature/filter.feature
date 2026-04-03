Feature: Filtering the flights

  Scenario Outline: Filter the flights by Airlines
    Given user is on the Cheapoair flight booking page for filtering
    And user login with "<Email>","<Password>" before filtering
    When the user selects the one way mode trip option before filtering
    And enters the "<DepartureCity>" ,"<Destination>",Select DepartureDate,NoOfAdult and click search flight button
    And user select Flight Airlines from filter
    Then user verifies only flights operated by selected Airline should be displayed

    Examples: 
      | Email                    | Password  | DepartureCity | Destination |
      | Nandani9088845@gmail.com | S2dh@2304 | patna         | delhi       |

  Scenario Outline: Filter the hotels by Star Rating
    Given user is on the Cheapoair hotel booking page for filtering
    And user login with "<Email>","<Password>" before filtering
    When user enters "<Destination>", select CheckinInDate,CheckOutDate,Rooms,Adults and click search hotel button
    And user selects Star Rating
    Then user verifies only hotels with selected Star Rating should be displayed

    Examples: 
      | Email                    | Password  | Destination |
      | Nandani9088845@gmail.com | S2dh@2304 | bengaluru   |
