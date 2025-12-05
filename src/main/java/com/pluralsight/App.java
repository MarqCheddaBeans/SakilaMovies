package com.pluralsight;

import java.sql.*;

public class App {
        //Begin by asking the user for a last name of an actor they like. Use that to display
        //a list of all actors with that last name.
        //Now ask the user to enter a first name and a last name of an actor they want to
        //see the movies of. Use that to display a list of the films that actor has been in

    public static void main(String[] args) {
        UserInterface ui = new UserInterface(args[0], args[1]);
        ui.display();
    }
}
