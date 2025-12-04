package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.*;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
        //Begin by asking the user for a last name of an actor they like. Use that to display
        //a list of all actors with that last name.
        //Now ask the user to enter a first name and a last name of an actor they want to
        //see the movies of. Use that to display a list of the films that actor has been in

    public static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        //verify user and pass added in configuration
        if(args.length != 2){
            System.out.println("Invalid Args");
            System.exit(1);
        }

        //Store user and pass
        String user = args[0];
        String pass = args[1];

        //Try with resources to connect to database using BasicDataSource
        try(
                BasicDataSource bds = new BasicDataSource();
        ){
            //Configure BasicDataSource
            bds.setUrl("jdbc:mysql://localhost:3306/sakila");
            bds.setUsername(user);
            bds.setPassword(pass);

            while(true){

                //call method to display actors via last name
                displayActors(bds);

                //prompt user for first and last name of actor
                System.out.println("\nEnter first and last name of actor to view their films");
                System.out.println("First Name: ");
                String fName = scan.nextLine();
                System.out.println("Last Name: ");
                String lName = scan.nextLine();

                //method to display films based on user input first and last name
                displayFilms(bds, fName, lName);
                break;

            }

            //handle any sql exception
        }catch(SQLException e){
            System.out.println("Error connecting to database");
        }

    }
    //method to display films
    public static void displayFilms(BasicDataSource bds, String fN, String lN){

        //try with resources to pool connection to database
        try(
                Connection c = bds.getConnection();

                //prepare statement to create our query
                PreparedStatement q = c.prepareStatement("""
                        SELECT
                              	title
                                ,first_name
                                ,last_name
                        FROM
                              actor a
                              JOIN film_actor fa ON(fa.actor_id = a.actor_id)
                              JOIN film f ON(f.film_id = fa.film_id)
                        WHERE
                              first_name = ? AND last_name = ?
                         """)
                ){
            //fill in place holder with stored user input first and last name
            q.setString(1, fN);
            q.setString(2, lN);

            //nested try with resource to execute query
            try(
                    ResultSet result = q.executeQuery()
                    ){
                //check if there is data pulled from query
                if(result.next()){
                    System.out.println("Your matches are:\n");

                    //display data until no more
                    do{
                        System.out.printf("Title: %s\nActor: %s %s", result.getString(1), result.getString(2),result.getString(3));
                        System.out.println("\n--------------------------------------------------");
                    } while (result.next());

                } else{
                    System.out.println("No matches found.");
                }
            }
        }catch(SQLException e){
            System.out.println(e);
        }
    }
    public static void displayActors(BasicDataSource bds){

        System.out.print("Enter Actor Last Name: ");

        String lName = scan.nextLine();
        try(
                Connection c = bds.getConnection();

                PreparedStatement q = c.prepareStatement("""
                        SELECT
                            First_Name
                            ,Last_Name
                        FROM
                            Actor
                        WHERE
                            Last_Name LIKE ?
                        """);
                ){

            q.setString(1,lName);

            try(
                    ResultSet result = q.executeQuery()
                    ){

                if(result.next()){
                    while(result.next()){
                        System.out.printf("%s, %s", result.getString(2), result.getString(1));
                        System.out.println();
                    }
                } else{
                    System.out.println("Cannot find actor with that last name.");
                    System.exit(1);
                }

            }

        }catch(SQLException e){
            System.out.println("WHAT DID YOU DO?!?" + e);
        }
    }
}
