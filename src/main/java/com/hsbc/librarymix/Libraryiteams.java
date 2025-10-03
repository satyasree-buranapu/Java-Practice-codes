package com.hsbc.librarymix;

public abstract class Libraryiteams {
    int id;
    String title;
    public Libraryiteams(int id,String title){
        this.id=id;
        this.title=title;
    }
    public abstract void getDetails();
    public abstract void isAvailable();
}
