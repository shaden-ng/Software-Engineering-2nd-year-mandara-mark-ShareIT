package be.kdg.se2.shareit.domain.gereedschap;

import java.util.UUID;

/**
 * Created by jan on 3/12/2016.
 */
public class GereedschapType {
	private String naam;
	private long waarborg;
	private boolean goedgekeurd;
	private final UUID id;

	public GereedschapType() {
		this.id = UUID.randomUUID();
	}

	public GereedschapType(String naam) {
		this();
		this.naam = naam;
	}

	public GereedschapType(String naam, long waarborg) {
		this();
		this.naam = naam;
		this.waarborg = waarborg;
		this.goedgekeurd = true;
	}

	public boolean isGoedgekeurd() {
		return goedgekeurd;
	}

	public void setGoedgekeurd(boolean goedgekeurd) {
		this.goedgekeurd = goedgekeurd;
	}

	public String getNaam() {
		return naam;
	}

	public UUID getId() {
		return id;
	}

	public void setNaam(String naam) {
		this.naam = naam;
	}

	public long getWaarborg() {
		return waarborg;
	}

	public void setWaarborg(long waarborg) {
		this.waarborg = waarborg;
	}

	@Override
	public String toString() {
		return "GereedschapType{" +
			"naam='" + naam + '\'' +
			'}';
	}
}
