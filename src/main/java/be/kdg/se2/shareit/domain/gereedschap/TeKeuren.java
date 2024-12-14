package be.kdg.se2.shareit.domain.gereedschap;

import be.kdg.se2.shareit.domain.gebruiker.Expert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;

import java.time.LocalDate;

public class TeKeuren implements GereedschapStatus {

	@Autowired
	private ApplicationEventPublisher eventPublisher;

	@Override
	public String getStatusNaam() {
		return "Te Keuren";
	}

	@Override
	public void handleStatusChange(Gereedschap gereedschap) {
		System.out.println("Gereedschap moet opnieuw gekeurd worden.");
		gereedschap.setEindDatum(LocalDate.now().plusDays(1)); // Stel de einddatum in
		// Publiceer het evenement
		eventPublisher.publishEvent(new GereedschapTeKeurenEvent(this, gereedschap));
	}
}
