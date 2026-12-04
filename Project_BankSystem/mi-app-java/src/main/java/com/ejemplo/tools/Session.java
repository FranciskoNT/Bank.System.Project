package com.ejemplo.tools;

import com.ejemplo.models.User;

//Remember who is logged in,
public final class Session {

    private static User currentUser;

    private Session() {
    }

    // Starts a new session for the selected user.
    public static void start(User user) {
        currentUser = user;
    }

    public static User user() {
        return currentUser;
    }

    //Log out the user and return to the start screen.
    public static void logOut() {
        currentUser = null;
        Navigator.goTo("Start");
    }
}
