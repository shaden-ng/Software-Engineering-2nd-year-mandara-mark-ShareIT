package be.kdg.se2.shareit.persistence;


import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Created by jan on 3/12/2016.
 */

public class ReservatieRepository {
    private Map<Long, Reservatie> data = new HashMap<>();

    public List<Reservatie> geefAfhaalbareReservaties(String aanbieder, String ontlener, LocalDate date) {
        return findAll().stream()
                .filter(reservatie -> reservatie.getOntlener().getLogin().equals(ontlener)
                        && reservatie.getAanbieder().getLogin().equals(aanbieder)
                        && reservatie.isAfhaalbaar(date)).collect(Collectors.toList());
    }

    public Reservatie readReservatie(Long reservatieId) {
        return data.get(reservatieId);
    }

    public void updateReservatie(Reservatie reservatie) {
        data.put(reservatie.getReservatieId(), reservatie);
    }

    public Collection<Reservatie> findAll() {
        return data.values();
    }

    public void insert(long id, Reservatie reservation) {
        data.put(id, reservation);
    }
}

