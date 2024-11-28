package be.kdg.se2.shareit.domain.transactie;

/**
 * Created by jan on 3/12/2016.
 */
public abstract class TransactieLijn {
	private double sharepoints;


	public double getSharepoints() {
		return sharepoints;
	}

	public void setSharepoints(long sharepoints) {
		this.sharepoints = sharepoints;
	}

	public TransactieLijn( double sharepoints) {
		this.sharepoints = sharepoints;
	}



}


