package com.hsbc.Exceptionthree;

public class Exceptionthree {
    public void exceptionthree(String str) throws Exception {
        if(str.contains("bad")){
            throw new Exception("Word bad is identified");

        }
    }
    public static void main(String[] args) {
        String str1="Ram is a bad boy";
        try{
            Exceptionthree exceptionthree=new Exceptionthree();
            exceptionthree.exceptionthree(str1);

        }catch (Exception e){
            System.out.println("Word bad is identified");

        }
    }

}
