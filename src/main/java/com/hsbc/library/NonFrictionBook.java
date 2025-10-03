package com.hsbc.library;

public class NonFrictionBook extends Book {
    public NonFrictionBook(String title, String author) {
        super(title, author);
    }

    @Override
    public String getDetails() {
        return title + author;
    }
}
