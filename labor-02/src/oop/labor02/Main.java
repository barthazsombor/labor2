package oop.labor02;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
//        BankAccount account1 = new BankAccount("BT1");
//        System.out.println(account1.getaNumber()+": "+account1.getBalance());
        Rectangle rectangle1 = new Rectangle(4, 3);
        System.out.println("area:" + rectangle1.area());
        System.out.println("perimeter:" + rectangle1.perimeter());
        Rectangle[] rectangles = new Rectangle[10];
        for (int i = 0; i < rectangles.length; i++)
        {
            // use a random generator
            Random rand = new Random();
//generate positive random numbers less than a bound
            double length = 1 + rand.nextInt(10);
            double width = 1 + rand.nextInt(10);
            rectangles[ i ] = new Rectangle(length, width);

            System.out.println("Hosszusag:" + rectangles[i].getLength() + "Szelesseg:" + rectangles[i].getWidth() + "Terulet:" + rectangles[i].area() + "Kerulet:" + rectangles[i].perimeter());

        }


    }
}

