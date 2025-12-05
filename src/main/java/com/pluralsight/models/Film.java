package com.pluralsight.models;

public class Film {

    int filmID;
    String title;
    String description;
    int releaseYear;
    int length;

    public Film(int filmID, String title, String description, int releaseYear, int length) {
        this.filmID = filmID;
        this.title = title;
        this.description = description;
        this.releaseYear = releaseYear;
        this.length = length;
    }

    @Override
    public String toString(){
        String text = "\nFilmID: " + this.filmID + "\nTitle: " + this.title + "\nDescription: " + this.description + "\nRelease Year: " + this.releaseYear + "\nLength: " + this.length;

        return text;
    }
}
