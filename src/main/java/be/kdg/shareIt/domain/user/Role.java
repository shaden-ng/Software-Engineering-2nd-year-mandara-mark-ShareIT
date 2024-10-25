package be.kdg.shareIt.domain.user;

import java.util.List;

public class Role {

    private List<User> users = null;

    public Role() {
    }

    public Role(List<User> users) {
        this.users = users;
    }
}
