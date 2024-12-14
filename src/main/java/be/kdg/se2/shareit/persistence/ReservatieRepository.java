package be.kdg.se2.shareit.persistence;


import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Created by jan on 3/12/2016.
 */

@Component
public class ReservatieRepository {
    private Map<Integer, Reservatie> data = new HashMap<>();

    public List<Reservatie> geefAfhaalbareReservaties(String aanbieder, String ontlener, LocalDate date) {
        return findAll().stream()
                .filter(reservatie -> reservatie.getOntlener().getLogin().equals(ontlener)
                        && reservatie.getAanbieder().getLogin().equals(aanbieder)
                        && reservatie.isAfhaalbaar(date)).collect(Collectors.toList());
    }

    public Reservatie readReservatie(int reservatieId) {
        return data.get(reservatieId);
    }

    public void updateReservatie(Reservatie reservatie) {
        data.put(reservatie.getReservatieId(), reservatie);
    }

    public Collection<Reservatie> findAll() {
        return data.values();
    }

    public void insert(Integer id, Reservatie reservation) {
        data.put(id, reservation);
    }

    public Map<Integer, Reservatie> readAllReservaties() {
        return new HashMap<>(data);
    }

    public List<Reservatie> geefAlleAfhaalbareReservaties(LocalDate datum) {
        return findAll().stream().filter(reservatie -> reservatie.isAfhaalbaar(datum)).collect(Collectors.toList());
    }
}

