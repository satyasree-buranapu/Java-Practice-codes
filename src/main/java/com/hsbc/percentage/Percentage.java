package com.hsbc.percentage;

public class Percentage {
    public void percentage(int marks1,int marks2,int marks3,int marks4,int marks5) {
       int total= marks1+marks2+marks3+marks4+marks5;
        float percentage = (float) total / 500 * 100;
       // System.out.println("percentage"+percentage+"%");
        System.out.println("percentage"+"="+percentage+"%");
        //Marks of subject are Subject1 = Marks1 , Subject2 = marks2 , Subject3 = marks3 , Subject4 = marks4 , Subject5 = marks5 and percentage is 70%
         String str="Marks of subject are Subject1 = "+marks1+" , Subject2 = "+marks2+" , Subject3 = "+marks3+" , Subject4 = "+marks4+" , Subject5 = "+marks5+" and percentage is "+percentage;
        System.out.println(str);
        int len=str.length();
        System.out.println(len);
        String per=str.substring(117,121);
        System.out.println(per);

    }
}
