package com.hsbc.library;

import java.util.Iterator;
import java.util.List;

public class Run {
    public static void main(String[] args) throws Exception {
        Library library=new Library();
        Book book=new FrictionBook("My Book","Satya");
        Book book1=new NonFrictionBook("Your Book","Shubham");
        library.addBook("Adventure",book);
        library.addBook("Adventure",book1);
        library.getBooks("Adventure");
        List<Book> l=library.getBooks("Adventure");
        Iterator <Book> i=l.iterator();
        while (i.hasNext()){
           // i.next();
            Book j=i.next();
            System.out.println(j.getDetails());
        }


    }
}
