package com.pluralsight.dao;

import com.pluralsight.models.Film;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class FilmDao {

    private DataSource ds;

    public FilmDao(DataSource ds){
        this.ds = ds;
    }

    public ArrayList<Film> getAllFilms(DataSource ds){
        ArrayList<Film> films = new ArrayList<>();

        try(
                Connection c = ds.getConnection();
                PreparedStatement q = c.prepareStatement("""
                        SELECT
                            film_ID
                            ,title
                            ,description
                            ,releasedYear
                            ,length
                        FROM
                            film
                        """);
                ResultSet r = q.executeQuery();
                ){
                while(r.next()){
                    int id = r.getInt("film_id");
                    String title = r.getString("title");
                    String description = r.getString("description");
                    int year = r.getInt("releasedYear");
                    int length = r.getInt("length");

                    Film film = new Film(id,title,description,year,length);

                    films.add(film);
                }

        }catch(SQLException e){
            System.out.println("YOU DONE DID IT");
        }
        return films;
    }

    public ArrayList<Film> getFilmByAuthorID(int i){
        ArrayList<Film> films = new ArrayList<>();

        try(
                Connection c = this.ds.getConnection();

                PreparedStatement p = c.prepareStatement("""
                        SELECT
                        	f.film_ID
                        	,f.title
                        	,f.description
                        	,f.release_Year
                        	,f.length
                        FROM
                        	film f
                        	JOIN film_actor fa ON (fa.film_id = f.film_id)
                        WHERE
                        	fa.actor_id = ?
                        """)
                ){
            p.setInt(1, i);

            try( ResultSet r = p.executeQuery()){
                while(r.next()){
                    int id = r.getInt("film_id");
                    String title = r.getString("title");
                    String description = r.getString("description");
                    int year = r.getInt("release_Year");
                    int length = r.getInt("length");

                    Film film = new Film(id,title,description,year,length);

                    films.add(film);
                }
            }
        }catch(SQLException e){
            System.out.println("No bueno");
        }

        return films;
    }
}
