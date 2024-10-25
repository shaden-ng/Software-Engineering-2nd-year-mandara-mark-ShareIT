package be.kdg.shareIt.domain.user;

import java.util.List;

public class User {

    private String name;
    private String email;

    private List<Role> roles;

    public User() {
    }

    public User(String name, String email, List<Role> roles) {
        this.name = name;
        this.email = email;
        this.roles = roles;
    }
}
