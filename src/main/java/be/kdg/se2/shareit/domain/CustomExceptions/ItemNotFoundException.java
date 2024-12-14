package be.kdg.se2.shareit.domain.CustomExceptions;

/**
 * Alexander Van Puyenbroeck
 * 14/12/2024
 * 21
 * 09
 */
public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(String message) {
        super(message);
    }
}
