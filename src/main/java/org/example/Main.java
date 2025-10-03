package org.example;

import com.hsbc.calculator.Calculator;
import com.hsbc.car.Car;
import com.hsbc.characters.Characters;
import com.hsbc.circle.Circle;
import com.hsbc.destination.Destination;
import com.hsbc.duplicate.Duplicate;
import com.hsbc.email.Email;
import com.hsbc.even.Even;
import com.hsbc.large.Large;
import com.hsbc.marks.Marks;
import com.hsbc.name.Name;
import com.hsbc.odd.Odd;
import com.hsbc.palindrome.Palindrome;
import com.hsbc.percentage.Percentage;
import com.hsbc.person.Person;
import com.hsbc.rectangle.Rectangle;
import com.hsbc.replace.Replace;
import com.hsbc.reverse.Reverse;
import com.hsbc.satya.Satya;
import com.hsbc.space.Space;
import com.hsbc.start.Start;
import com.hsbc.stringconcatination.StringConcatination;
import com.hsbc.sum.Sum;
import com.hsbc.table.Table;
import com.hsbc.temperature.Temperature;
import com.hsbc.ticket.Ticket;
import com.hsbc.toggle.Toggle;
import com.hsbc.upper.Upper;
//import com.hsbc.vowel.Vowel;
import com.hsbc.vowel.Vowel;
import com.hsbc.vowel1.Vowel1;
import com.hsbc.xml.Modifier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Calculator cal=new Calculator();
        System.out.println(cal.calculate("Satya",10,10));

        Car car=new Car();
        car.drive("road1");

        Large large =  new Large();
        System.out.println("the largest num is " +large.largest(10,20));

        Even even=new Even();
        even.Even();

        Person person = new Person();
        person.person("Satya", 25,5);

        Rectangle rec=new Rectangle();
        rec.rectangle(3.0,3.7);

        Odd odd = new Odd();
        odd.odd();

        Sum sum= new Sum();
        sum.Sum();

        Temperature temp=new Temperature();
        temp.temperature(28);

        Marks mark=new Marks();
        mark.marks(80);

        Table table=new Table();
        table.table();

        Circle circle=new Circle();
        circle.circle();

        Percentage percentage=new Percentage();
        percentage.percentage(50,60,70,80,90);

        Destination destination=new Destination();
        destination.destination();

        Ticket ticket=new Ticket();
        ticket.ticket();

        StringConcatination str=new StringConcatination();
        str.stringconcatination();

        Modifier modifier=new Modifier();
        modifier.modifier();

        Email email=new Email();
        email.email();

       Characters char1=new Characters();
        char1.characters();

        Replace rep= new Replace();
        rep.replace();

        Upper upper1=new Upper();
        upper1.upper();

        Name name1=new Name();
        name1.name();

        Reverse reverse1=new Reverse();
        reverse1.reverse();

        Palindrome palindrome1=new Palindrome();
        palindrome1.palindrome();

        Vowel vowel=new Vowel();
         vowel.vowel();

        Start start=new Start();
        start.start();

        Toggle toggle=new Toggle();
        toggle.toggle();

        Duplicate duplicate=new Duplicate();
        duplicate.duplicate();

        Space space=new Space();
        space.space();

        Satya satya=new Satya();
        satya.satya();

//        Vowel1 vowel1=new Vowel1();
//        vowel1.vowel1();

    }

    }
