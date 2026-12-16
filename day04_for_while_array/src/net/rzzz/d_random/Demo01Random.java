package net.rzzz.d_random;

import java.util.Random;

public class Demo01Random {
    public static void main(String[] args) {
        Random rd = new Random();
        int data = rd.nextInt();
        System.out.println(data);

        int data2 = rd.nextInt(10);
        System.out.println(data2);

        int data3 = rd.nextInt(100)+1;
        System.out.println(data3);
    }
}
