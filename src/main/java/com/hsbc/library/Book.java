package com.hsbc.library;

public abstract class Book {
    String title;
    String author;
    public Book(String title, String author) {
        this.title=title;
        this.author=author;

    }
    public abstract String getDetails();

}
