package be.kdg.se2.shareit.service;

import be.kdg.se2.shareit.controller.ReservatieController;
import org.springframework.stereotype.Service;

@Service
public class ShareItService {
	ReservatieController reservatieCtrl;

	public ShareItService() {
		this.reservatieCtrl = reservatieCtrl;
	}
}
