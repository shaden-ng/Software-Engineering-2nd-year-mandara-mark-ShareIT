package be.kdg.se2.shareit.domain.transactie;

import java.util.UUID;

/**
 * Created by jan on 3/12/2016.
 */
public abstract class TransactieLijn {
	private TransactieLijnId id;
	private long sharepoints;

	public TransactieLijn(TransactieLijnId id, long sharepoints) {
		this.id = id;
		this.sharepoints = sharepoints;
	}

	public TransactieLijnId getId() {
		return id;
	}

	public void setId(TransactieLijnId id) {
		this.id = id;
	}

	public long getSharepoints() {
		return sharepoints;
	}

	public void setSharepoints(long sharepoints) {
		this.sharepoints = sharepoints;
	}


	@Override
	public String toString() {
		return String.format("%-20s | %-20s\n",
				getId().lijn(), getSharepoints());
	}
}


