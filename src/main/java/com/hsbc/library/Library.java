package com.hsbc.library;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {

    Map<String, List<Book>> genre1=new HashMap<>();
    public void addBook(String genre,Book book){
        List<Book> books;
        if(genre1.containsKey(genre)){
            books=genre1.get(genre);
        }else {
            books=new ArrayList<>();

        }

        books.add(book);
        genre1.put(genre,books);

    }
    public List<Book> getBooks(String genre) throws Exception {
        if(genre1.containsKey(genre)){
            return genre1.get(genre);

        }else{
            throw new Exception("genre is not available");
        }

    }

}
