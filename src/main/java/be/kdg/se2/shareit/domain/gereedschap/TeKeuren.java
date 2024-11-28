package be.kdg.se2.shareit.domain.gereedschap;

import be.kdg.se2.shareit.domain.gebruiker.Expert;

import java.time.LocalDate;

public class TeKeuren extends GereedschapStatus {
	LocalDate geplandeEindDatum;
	Expert expert;
}
