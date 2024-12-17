package be.kdg.se2.shareit.controller;

import be.kdg.se2.shareit.domain.transactie.Transactie;
import be.kdg.se2.shareit.service.TransactieService;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;


@Controller
public class TransactieController {
    private final TransactieService transactieService;

    public TransactieController(TransactieService transactieService) {
        this.transactieService = transactieService;
    }

    public List<Transactie> getAllTransacties() {
        return transactieService.getAllTransacties();
    }

    public void addTrans(Transactie transactie) {
        transactieService.addTrans(transactie);
    }
}
