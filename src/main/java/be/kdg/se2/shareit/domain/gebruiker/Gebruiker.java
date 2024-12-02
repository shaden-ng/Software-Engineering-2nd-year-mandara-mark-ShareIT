package be.kdg.se2.shareit.domain.gebruiker;

import java.util.Objects;
import java.util.UUID;

import static be.kdg.util.Util.truncateString;

/**
 * Created by jan on 3/12/2016.
 */
public class Gebruiker {
    private final UUID id = UUID.randomUUID();
    private final String login;
    private byte[] credentials;

    public Gebruiker(String login) {
        this.login = login;
    }

    public String getLogin() {
        return login;
    }

    public UUID getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Gebruiker gebruiker = (Gebruiker) o;

        return Objects.equals(login, gebruiker.login);
    }

    @Override
    public int hashCode() {
        return login != null ? login.hashCode() : 0;
    }

    @Override
    public String toString() {
        return String.format("%-20s | %-20s", truncateString(id.toString()), login);
    }
}
