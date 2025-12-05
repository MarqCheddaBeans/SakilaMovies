package com.pluralsight.dao;

import com.pluralsight.models.Actor;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ActorDao {

    private DataSource ds;

    public ActorDao(DataSource ds){
        this.ds = ds;
    }

    public ArrayList<Actor> getAllActors(){

        ArrayList<Actor> actors = new ArrayList<>();

        String sql = """
                SELECT
                    actor_ID
                    ,first_name
                    ,last_name 
                FROM
                    actor               
                """;

        try {
            Connection c = ds.getConnection();

            PreparedStatement ps = c.prepareStatement(sql);

            try(
                    ResultSet r = ps.executeQuery(sql);
            ){
                while(r.next()){
                    int id = r.getInt("actor_ID");
                    String fName = r.getString("first_Name");
                    String lName = r.getString("last_Name");

                    Actor actor = new Actor(id,fName,lName);
                    actors.add(actor);
                }

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return actors;
    }

    public ArrayList<Actor> getActorByName(String fName, String lName) {
        ArrayList<Actor> actors = new ArrayList<>();

        String sql = """
                SELECT
                    actor_ID
                    ,first_name
                    ,last_name 
                FROM
                    actor
                WHERE
                    first_name = ? OR last_name = ?                 
                """;

        try(
                Connection c = this.ds.getConnection();

                PreparedStatement q = c.prepareStatement(sql);
                ){
                q.setString(1,fName);
                q.setString(2, lName);

                try(ResultSet r = q.executeQuery()){

                    while(r.next()){
                        int id = r.getInt("actor_ID");
                        String firstName = r.getString("first_Name");
                        String lastName = r.getString("last_Name");

                        Actor actor = new Actor(id,firstName,lastName);
                        actors.add(actor);
                    }
                }
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return actors;
    }
}
