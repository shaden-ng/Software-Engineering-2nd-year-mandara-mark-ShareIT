package be.kdg.se2.shareit.domain.gebruiker;

public class Deelnemer extends Gebruiker {
	private long sharepoints= 0;

	public Deelnemer(String login, long sharepoints) {
		super(login);
		this.sharepoints = sharepoints;
	}

	public long getSharepoints() {
		return sharepoints;
	}

	public void setSharepoints(long sharepoints) {
		this.sharepoints = sharepoints;
	}

		public void addSharepoints(long sharepoints) {
		this.sharepoints += sharepoints;
	}

	@Override
	public String toString() {
		return  super.toString();
	}
}
