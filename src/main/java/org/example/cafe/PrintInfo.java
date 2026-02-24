package org.example.cafe;

public class PrintInfo {
    public static void main(String[] args) {
        MenuItem item1 = new Coffee("Espresso", 200);
        MenuItem.PriceInfo price1 = item1.new PriceInfo();

        item1.serve();
        price1.showPrice();

        MenuItem item2 = new Snack("Sandwich", 100);
        MenuItem.PriceInfo price2 = item2.new PriceInfo();
        item2.serve();
        price2.showPrice();


        double total = item1.getPrice()+ item2.getPrice();
        System.out.println("Total: " +total);
        }
    }

