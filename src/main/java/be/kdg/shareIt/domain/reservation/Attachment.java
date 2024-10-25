package be.kdg.shareIt.domain.reservation;

import be.kdg.shareIt.domain.util.FileType;

public class Attachment {

    private String name;
    private FileType fileFormat;
    private double fileSize;

    public Attachment(String name, FileType fileFormat, double fileSize) {
        this.name = name;
        this.fileFormat = fileFormat;
        this.fileSize = fileSize;
    }

}
