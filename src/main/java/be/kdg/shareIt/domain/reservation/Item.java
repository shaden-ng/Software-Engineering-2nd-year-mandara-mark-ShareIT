package be.kdg.shareIt.domain.reservation;

import be.kdg.shareIt.domain.util.ItemType;
import be.kdg.shareIt.domain.util.SharePoint;
import be.kdg.shareIt.domain.util.State;

public class Item {

    private ItemType type;
    private String name;
    private String description;
    private SharePoint rentPrice;
    private SharePoint guarantee;
    private State availability;

    private Reservation reservation;

    public Item(ItemType type, String name, String description, SharePoint rentPrice, SharePoint guarantee, State availability) {
        this.type = type;
        this.name = name;
        this.description = description;
        this.rentPrice = rentPrice;
        this.guarantee = guarantee;
        this.availability = availability;
    }


}
