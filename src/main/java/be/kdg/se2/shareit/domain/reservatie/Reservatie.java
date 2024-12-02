package be.kdg.se2.shareit.domain.reservatie;





import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;
import be.kdg.se2.shareit.domain.gebruiker.Gebruiker;
import be.kdg.se2.shareit.domain.gereedschap.Gereedschap;
import be.kdg.se2.shareit.domain.transactie.Transactie;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import static be.kdg.util.Util.truncateString;

/**
 * Created by jan on 3/12/2016.
 */
public class Reservatie {
	public Long reservatieId;
	private Deelnemer ontlener;
	private Gereedschap gereedschap;
	private List<ReservatieStatus> history=new ArrayList<ReservatieStatus>();
	private LocalDate begin, einde;


	public Reservatie(long reservatieId, Deelnemer ontlener, Gereedschap gereedschap, LocalDate from, LocalDate to) {
		this.reservatieId=reservatieId;
		this.ontlener = ontlener;
		this.gereedschap = gereedschap;
		history.add(new ReservatieStatus(ReservatieStatus.Type.GERESERVEERD));
		begin =from;
		einde = to;
	}



	public long getReservatieId() {
		return reservatieId;
	}

	public void setReservatieId(long reservatieId) {
		this.reservatieId = reservatieId;
	}

	public LocalDate getBegin() {
		return begin;
	}

	public void setBegin(LocalDate begin) {
		this.begin = begin;
	}

	public LocalDate getEinde() {
		return einde;
	}

	public void setEinde(LocalDate einde) {
		this.einde = einde;
	}

	public Deelnemer getOntlener() {
		return ontlener;
	}

	public void setOntlener(Deelnemer ontlener) {
		this.ontlener = ontlener;
	}

	public Gereedschap getGereedschap() {
		return gereedschap;
	}

	public void setGereedschap(Gereedschap gereedschap) {
		this.gereedschap = gereedschap;
	}

	public ReservatieStatus getStatus(){
		return history.get(history.size()-1);
	}

	public boolean isAfhaalbaar(LocalDate dat){
		return isIn(dat) && getStatusType() == ReservatieStatus.Type.GERESERVEERD;
	}

	private boolean isIn(LocalDate dat){
		return dat.isAfter(getBegin().minusDays(1)) && dat.isBefore(getEinde().plusDays(1));
	}

	public Deelnemer getAanbieder(){
		return gereedschap.getAanbieder();
	}

	public void setAanbieder( Deelnemer aanbieder){
		 gereedschap.setAanbieder(aanbieder);
	}


	public long getWaarborg() {
		return gereedschap.getWaarborg();
	}


	public long getPrijs() {
		long gereedschapPrijs = gereedschap.getDagPrijs();
		long aantalDagenVerhuurd = ChronoUnit.DAYS.between(begin, einde);
        return gereedschapPrijs * aantalDagenVerhuurd;
	}

	public long getAnnulatieVergoeding() {
		long prijs = getPrijs();
		return Math.round(prijs * 0.10);
	}

	public boolean isAnnuleerbaarDoorAanbieder() {
		boolean juisteStatus = getStatusType() == ReservatieStatus.Type.GERESERVEERD;
		boolean voldoendeTijdVoorStart = LocalDate.now().isBefore(getBegin().minusDays(7));
		return juisteStatus && voldoendeTijdVoorStart;
	}

	public boolean isAnnuleerbaarDoorOntlener() {
		return getStatusType() == ReservatieStatus.Type.GERESERVEERD;
	}

	public void addStatus(ReservatieStatus.Type type){
		ReservatieStatus status = new ReservatieStatus(type);
		history.add(status);
	}

	public ReservatieStatus.Type getStatusType() {
		return getStatus().getType();
	}

	@Override
	public String toString() {
		return String.format("%-20s | %-20s | %-20s | %-20s | %-20s | %-20s",
				reservatieId, ontlener.getLogin(), truncateString(gereedschap.getType().getNaam()), begin.format(DateTimeFormatter.ISO_LOCAL_DATE), einde.format(DateTimeFormatter.ISO_LOCAL_DATE), getStatusType());
	}
}
