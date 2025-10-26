package com.hsbc.balloon;

public class Balloon {

    public void balloon(){

        String collectionBalloon = "YRGBYGRR";
        String balloonCost= "Y3R6G2B1";

        int YellowBalloonCost =0;
        int RedBalloonCost=0;
        int GreenBalloonCost=0;
        int BlueBalloonCost=0;

         for(int i=0;i<balloonCost.length();i=i+1){
             char color=balloonCost.charAt(i);
             if(color=='Y'){
                // Integer.parseInt()--->takes String as argument,this method will convert the string to integer.
                 YellowBalloonCost=Integer.parseInt(Character.toString(balloonCost.charAt(i+1)));
             }else if(color=='R'){
                 RedBalloonCost=Integer.parseInt(Character.toString(balloonCost.charAt(i+1)));

             } else if (color=='G') {
                 GreenBalloonCost=Integer.parseInt(Character.toString(balloonCost.charAt(i+1)));

             } else if (color=='B') {
                 BlueBalloonCost=Integer.parseInt(Character.toString(balloonCost.charAt(i+1)));

             }

         }
        int totalCost=0;
        for(int i=0;i<collectionBalloon.length();i=i+1){
            char color=collectionBalloon.charAt(i);

            if(color=='y'){
                totalCost=totalCost+YellowBalloonCost;

            } else if (color=='R') {
                totalCost=totalCost+RedBalloonCost;

            } else if (color=='G') {
                totalCost=totalCost+GreenBalloonCost;

            } else if (color=='B') {
                totalCost=totalCost+BlueBalloonCost;

            }

        }
        System.out.println(totalCost);

    }

    public static void main(String[] args) {
        Balloon balloon= new Balloon();
        balloon.balloon();
    }
}
