Feature: Gereedschap ontlenen
  Een lijst met reservaties opvragen tussen aanbieder en ontlener voor de huidige dag.

  Background: Testdata

    Given gebruikers
      | login    | sharepoints |
      | Eveline  |        1000 |
      | Diederik |        1000 |
      | Albert   |          20 |

    Given gereedschapstypes
      | naam                   | waarborg |
      | Keukengereedschap      |       60 |
      | Bouwgereedschap        |       40 |
      | Tuingereedschap        |       50 |
      | Werkkleding            |        5 |
      | Geluidsinstallatie     |      400 |
      | Lichtinstallatie       |      150 |

    Given gereedschappen
      | id | beschrijving       | type                   | dagPrijs | aankoop | huidig | eigenaar  |
      | 1  | Kettingzaag        | Tuingereedschap        |       10 |     180 |    140 | Eveline   |
      | 2  | Zaagbroek          | Werkkleding            |        2 |     200 |    150 | Eveline   |
      | 3  | Veiligheidshelm    | Werkkleding            |        1 |      50 |     10 | Eveline   |
      | 4  | Kettingzaag2       | Tuingereedschap        |       10 |     200 |    400 | Eveline   |
      | 5  | Keukenrobot        | Keukengereedschap      |       15 |    1000 |   1000 | Eveline   |
      | 6  | Klopboormachine    | Bouwgereedschap        |       15 |     480 |    200 | Eveline   |
      | 7  | PA Seismic         | Geluidsinstallatie     |      200 |    1000 |     90 | Albert    |
      | 8  | Black strobo magic | Lichtinstallatie       |      200 |    1000 |     90 | Albert    |

    Given gereedschapSets
      | id | beschrijving       | type                   | eigenaar  |
      | 9  | Zaagkit            | Tuingereedschap        | Eveline   |

    Given gereedschapSetInhoud
      | set | gereedschap  |
      |  9  |           1  |
      |  9  |           2  |
      |  9  |           3  |

    Given reservaties
      | id  | duur | vanaf      | gereedschap  | ontlener |
      | 10  |    2 | 30-12-2024 |           7  | Eveline  |
      | 1   |    3 | 15-12-2024 |           9  | Diederik |
      | 2   |    4 | 15-12-2024 |           4  | Diederik |
      | 3   |    2 | 17-12-2024 |           5  | Diederik |
      | 4   |    2 | 15-12-2024 |           7  | Diederik |
      | 20  |    2 | 20-12-2024 |           6  | Albert   |


  Scenario: Toon af te halen gereedschap
    Given today is "15-12-2024"
    When "Eveline" aangeeft dat "Diederik" zijn reservaties wil ophalen
    Then wordt een lijst met 2 reservaties getoond
    And bevat de lijst reservatie 1
    And bevat de lijst reservatie 2

  Scenario: Ontlening met annulatie door aanbieder
    Given today is "15-12-2024"
    When "Eveline" aangeeft dat "Diederik" "Res1" wil ophalen
    And "Eveline" aangeeft dat "Eveline" "Res2" wil annuleren
    And "Eveline" bevestigt de afhaling
    Then Er wordt een afhalingtransactie aangemaakt
    And Er wordt een transactielijn gemaakt voor de ontlening van "Res1" met een prijs van 39 SP
    And Er wordt een transactielijn gemaakt voor de waarborg van "Res1" met een prijs van 50 SP
    And Er wordt een transactielijn gemaakt voor annulatie van "Res2" met een prijs van -4 SP
    And heeft "Diederik" 915 SP
    And heeft "Eveline" 1085 SP

  Scenario: Ontlening met annulatie door ontlener
    Given today is "15-12-2024"
    When "Eveline" aangeeft dat "Diederik" "Res1" wil ophalen
    And "Eveline" aangeeft dat "Diederik" "Res2" wil annuleren
    And "Eveline" bevestigt de afhaling
    Then Er wordt een afhalingtransactie aangemaakt
    And Er wordt een transactielijn gemaakt voor de ontlening van "Res1" met een prijs van 39 SP
    And Er wordt een transactielijn gemaakt voor de waarborg van "Res1" met een prijs van 50 SP
    And Er wordt een transactielijn gemaakt voor annulatie van "Res2" met een prijs van -4 SP
    And heeft "Diederik" 915 SP
    And heeft "Eveline" 1085 SP

  Scenario: Ontlening met onvoldoende puntensaldo
    Given today is "21-12-2024"
    When "Eveline" aangeeft dat "Albert" "Res20" wil ophalen
    And "Eveline" bevestigt de afhaling
    Then wordt er geen afhalingtransactie aangemaakt
    And is de status van de ontlening onveranderd
    And heeft "Albert" 20 SP
    And heeft "Eveline" 1000 SP
