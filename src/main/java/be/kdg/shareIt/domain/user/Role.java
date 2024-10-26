package be.kdg.shareIt.domain.user;

import java.util.ArrayList;
import java.util.List;

public class Role {

    private List<User> users = new ArrayList<>();

    public Role() {
    }

    public Role(List<User> users) {
        this.users = users;
    }

    public void setUser(User user) {
        this.users.add(user);
    }
}
