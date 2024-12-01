package be.kdg.se2.shareit.domain.gebruiker;

/**
 * Created by jan on 3/12/2016.
 */
public class Gebruiker {
    private String login;
    private byte[] credentials;

    public Gebruiker(String login) {
        this.login = login;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Gebruiker gebruiker = (Gebruiker) o;

        return login != null ? login.equals(gebruiker.login) : gebruiker.login == null;
    }

    @Override
    public int hashCode() {
        return login != null ? login.hashCode() : 0;
    }


    public String getLogin() {
        return login;
    }

    @Override
    public String toString() {
        return "Gebruiker{" +
                "login='" + login + '\'' +
                '}';
    }
}
