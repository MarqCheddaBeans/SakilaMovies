package com.pluralsight;

import com.pluralsight.dao.ActorDao;
import com.pluralsight.dao.FilmDao;
import com.pluralsight.models.Actor;
import com.pluralsight.models.Film;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {

    String user;
    String pass;
    public static Scanner scan = new Scanner(System.in);

    public UserInterface(String user, String pass){
        this.user = user;
        this.pass = pass;
    };

    public void display(){

        try(
                BasicDataSource bds = new BasicDataSource();
                ){

            bds.setUrl("jdbc:mysql://localhost:3306/sakila");
            bds.setUsername(this.user);
            bds.setPassword(this.pass);

            Menu(bds);


        }catch(SQLException e){
            System.out.println("WHAT DID YOU DO");
        }

    }

    public void Menu(BasicDataSource bds){

        ActorDao actorDao = new ActorDao(bds);
        FilmDao filmDao = new FilmDao(bds);

        while(true){
            System.out.println("""
                What do you want to do?
                1) Search for Actor via first and last name
                2) Search for Film via ActorID
                3) Display all actors
                0) Exit
                """);

            switch(scan.nextInt()){
                case 1:
                    scan.nextLine();
                    promptActorName(actorDao);
                    break;
                case 2:
                    scan.nextLine();
                    displayFilmViaActor(filmDao);
                    break;
                case 3:
                    displayAllActors(actorDao);
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Invalid input, try again");
            }
        }


    }
    public static void displayAllActors(ActorDao dao){

        ArrayList<Actor> actors = dao.getAllActors();
        actors.forEach(System.out::println);

    }
    public static void promptActorName(ActorDao dao){

        System.out.println("Enter actor first name: ");
        String fName = scan.nextLine();

        System.out.println("Enter actor last name: ");
        String lName = scan.nextLine();

        ArrayList<Actor> actors = dao.getActorByName(fName, lName);
        actors.forEach(System.out::println);
    }
    public static void displayFilmViaActor(FilmDao dao){

        System.out.println("Enter ActorID");
        int aID = scan.nextInt();

        ArrayList<Film> films = dao.getFilmByAuthorID(aID);
        films.forEach(System.out::println);
    }

}
