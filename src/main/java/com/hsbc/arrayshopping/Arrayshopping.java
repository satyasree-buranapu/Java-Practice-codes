package com.hsbc.arrayshopping;

public class Arrayshopping {
    public void arrayshopping() {
        String productName[] = new String[]{"saree", "kurti", "jean", "short top"};
        double amount[] = new double[]{400, 200, 1000, 2000};
        double total=0;

        for (int i = 0; i < productName.length; i++) {

            //System.out.println(productName[i] + "=" + amount[i]);
            if(productName[i].equals("jean")){
                productName[i]=null;
                amount[i]=0;
            }
            total=total+amount[i];
            System.out.println(productName[i] + "=" + amount[i]);
        }
        System.out.println(total);

    }

    public static void main(String[] args) {
        Arrayshopping arrayshopping=new Arrayshopping();
        arrayshopping.arrayshopping();
    }
}