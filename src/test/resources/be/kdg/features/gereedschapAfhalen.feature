Feature: Af te halen gereedschap

  Background:
    Given user
      | userid | username | email                                | password    | role  |
      | 1      | Eveline  | eveline.persoon@echtpersoon.be       | Eveline123  | klant |
      | 2      | Diederik | diederik.nieuwpersoon@echtpersoon.be | Diederik123 | klant |

    Given tool
      | toolid | toolName           | toolDescription         | toolType               | price | guarantee | amount | userid |
      | 1      | kettingzaag        | zaag met ketting        | Elektrisch gereedschap | 10    | 40        | 10     | 1      |
      | 2      | Klopboormachine    | boor om mee te kloppen  | Elektrisch gereecschap | 20    | 40        | 5      | 1      |
      | 3      | Keukenrobot        | robot voor in de keuken | Keukengereedschap      | 15    | 60        | 3      | 1      |
      | 4      | PA Seismic         | prachtig geluid         | geluidsinstallatie     | 200   | 400       | 2      | 2      |
      | 5      | Black Strobo Magic | helder licht            | Lichtinstallatie       | 50    | 150       | 7      | 2      |

    Given reservaties
      | reservatieid | toolid | renterid | startdate  | enddate    |
      | Res1         | 1      | 2        | 15-12-2024 | 17-12-2024 |
      | Res2         | 1      | 2        | 15-12-2024 | 18-12-2024 |
      | Res3         | 3      | 2        | 17-12-2024 | 18-12-2024 |
      | Res10        | 4      | 1        | 30-12-2024 | 31-12-2024 |


  Scenario: Toon af te halen gereedschap
    Given today is "15-12-2024"
    When “Eveline” aangeeft dat “Diederik” zijn reservaties wil ophalen
    Then wordt een lijst met 2 reservaties getoond
    And bevat de lijst "Res1"
    And bevat de lijst "Res2"