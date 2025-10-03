package com.hsbc.myntraexception;

public class Cart {
    String[] items=new String[5];
    int a=0;

    public void addItem(String item) throws Exception {
        if(a>=items.length){
            throw new Exception("Cart is full");

        }
        items[a] =item;
        System.out.println("Iteam added to cart" + item);
        a++;

    }
    public void  checkout() throws Exception {
        if(a==0){
            throw new Exception("Cart is empty add items before checkout");
        }
        System.out.println("Checkout successful");
    }

    public static void main(String[] args) {
        Cart cart=new Cart();
        try {
            cart.checkout();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            cart.addItem("shirt");
            cart.addItem("pant");
            cart.addItem("saree");
            cart.addItem("skirt");
            cart.addItem("Kurti");
            cart.addItem("Top");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


    }


}
