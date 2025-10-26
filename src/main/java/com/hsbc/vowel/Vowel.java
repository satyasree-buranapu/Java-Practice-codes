package com.hsbc.vowel;

public class Vowel {
    public void vowel() {
        String str1 = "SATYA";
        str1.length();
        int length = str1.length();

        for (int i = 0; i <= length - 1; i++) {
            str1.charAt(i);
            char ch = str1.charAt(i);
            //System.out.println(i);
            System.out.println(str1.charAt(i));
            if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                System.out.println("Vowel");
            } else
                System.out.println("Not Vowel");

        }
    }

    public static void main(String[] args) {
        Vowel vowel = new Vowel();
        vowel.vowel();
    }
}

