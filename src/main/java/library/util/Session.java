package library.util;

import library.model.User;

public class Session {

    private static User user;

    private Session() {
    }

    public static User getUser() {
        return user;
    }

    public static void start(User u) {
        user = u;
    }

    public static void end() {
        user = null;
    }
}
