package com.hsbc.library;

public class FrictionBook extends Book{
    public FrictionBook(String title, String author) {
        super(title, author);

    }
    @Override
    public String getDetails() {
        return title + author;
    }
}
