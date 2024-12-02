package be.kdg.se2.shareit.controller;

import be.kdg.se2.shareit.domain.transactie.Transactie;
import be.kdg.se2.shareit.service.TransactieService;

import java.util.List;

public class TransactieController {
    private final TransactieService transactieService;

    public TransactieController(TransactieService transactieService) {
        this.transactieService = transactieService;
    }

    public List<Transactie> getAllTransacties() {
        return transactieService.getAllTransacties();
    }
}
