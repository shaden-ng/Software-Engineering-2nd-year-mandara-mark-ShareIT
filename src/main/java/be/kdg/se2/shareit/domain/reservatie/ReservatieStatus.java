package be.kdg.se2.shareit.domain.reservatie;

import be.kdg.se2.shareit.domain.transactie.Transactie;
import be.kdg.se2.shareit.domain.transactie.TransactieLijnId;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;

import static java.time.format.FormatStyle.SHORT;


/**
 * Created by jan on 3/12/2016.
 */
public class ReservatieStatus {
	public final Type type;
	private final LocalDateTime tijdstip=LocalDateTime.now(); // start type
	private final List<TransactieLijnId> transactieLijnen = new ArrayList<>(); // start type

	public ReservatieStatus(Type type) {
		this.type = type;
	}

	public ReservatieStatus(Type type, TransactieLijnId tx) {
		this.type = type;
		if(tx!=null) {
			transactieLijnen.add(tx);
		}
	}

	public Type getType() {
		return type;
	}


	public enum Type {
		NIEUW,GERESERVEERD,
		AFGEHAALD, TERUGGEBRACHT,
		ANNULATIE_AANBIEDER,
		ANNULATIE_ONTLENER
	}

	@Override
	public String toString() {
		return "ReservatieStatus{" +
			"type=" + type +
			", tijdstip=" + tijdstip.format(DateTimeFormatter.ofLocalizedDateTime(SHORT)) +
			(!transactieLijnen.isEmpty() ?(", transactieLijnen=" + transactieLijnen.getLast()):"") +
			'}';
	}
}
