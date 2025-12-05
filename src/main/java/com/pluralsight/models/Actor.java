package com.pluralsight.models;

public class Actor {

    private int id;
    private String fName;
    private String lName;

    public Actor(int id, String fName, String lName){
        this.id = id;
        this.fName = fName;
        this.lName = lName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getlName() {
        return lName;
    }

    public void setlName(String lName) {
        this.lName = lName;
    }

    @Override
    public String toString(){

        String output = "ID: " + this.id;
        output += "\nName: " + this.fName + " " + this.lName + "\n";

        return output;
    }
}
