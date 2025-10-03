package com.hsbc.xml;

import java.util.UUID;

public class Modifier {
    public void modifier(){
        String id= UUID.randomUUID().toString();
        String name= "Shubham";
        int age= 30;
        String modifiedxml ="<Payload><CDATA[!<body><id> "+id +"</id><name> "+name +"</.name><age> "+age +"</age></body>]></Payload>";
        System.out.println("<Payload><CDATA[!<body><id> "+id +" </id></body>]></Payload>");
        System.out.println("<Payload><CDATA[!<body><id> "+id +"</id><name> "+name +"</.name><age> "+age +"</age></body>]></Payload>");

        modifiedxml.length();
        int lenth =modifiedxml.length();
        System.out.println(lenth);

        modifiedxml.charAt(10);
        char charAt=modifiedxml.charAt(10);
        System.out.println(charAt);

        modifiedxml.indexOf("C");
        int indexOf=modifiedxml.indexOf("C");
        System.out.println(indexOf);

        modifiedxml.substring(0,10);
        String substring=modifiedxml.substring(0,10);
        System.out.println(substring);

        //modifiedxml.indexOf("!");
        int beginindex=modifiedxml.indexOf("!");
        int endindex=modifiedxml.indexOf("]");
        modifiedxml.substring(beginindex+1 , endindex);
        String substring1=modifiedxml.substring(beginindex+1,endindex);
        System.out.println(substring1);

        modifiedxml.lastIndexOf("A");
        int lastIndexOf=modifiedxml.lastIndexOf("A");
        System.out.println(lastIndexOf);

        modifiedxml.contains("b");
        boolean contains=modifiedxml.contains("b");
        System.out.println(contains);

        modifiedxml.startsWith("<Payload>");
        boolean startsWith=modifiedxml.startsWith("<Payload>");
        System.out.println(startsWith);

        modifiedxml.endsWith("</Payload>");
        boolean endsWith=modifiedxml.endsWith("</Payload>");
        System.out.println(endsWith);

        modifiedxml.toLowerCase();
        String toLowerCase=modifiedxml.toLowerCase();
        System.out.println(toLowerCase);

        modifiedxml.toUpperCase();
        String toUpperCase=modifiedxml.toUpperCase();
        System.out.println(toUpperCase);

        modifiedxml.replace("Payload", "Satya");
        String replace=modifiedxml.replace("Payload" , "Satya");
        System.out.println(replace);

    }
}
//String xml = "<Payload><CDATA[!<body><id>value</id><name>name variable</.name><age>age varaible</age></body>]></Payload>"